package com.docmind.backend.controller;

import com.docmind.backend.config.SecurityConfig;
import com.docmind.backend.entity.KnowledgeBase;
import com.docmind.backend.mapper.KnowledgeBaseMapper;
import com.docmind.backend.mapper.UserMapper;
import com.docmind.backend.security.JwtAuthenticationFilter;
import com.docmind.backend.service.KnowledgeBaseService;
import com.docmind.backend.util.JwtUtil;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(KnowledgeBaseController.class)
@Import({
        SecurityConfig.class,
        JwtAuthenticationFilter.class,
        JwtUtil.class,
        KnowledgeBaseControllerTest.FilterRegistrationConfig.class
})
@TestPropertySource(properties = {
        "jwt.secret=MDEyMzQ1Njc4OWFiY2RlZjAxMjM0NTY3ODlhYmNkZWY=",
        "jwt.expiration=3600000"
})
class KnowledgeBaseControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JwtUtil jwtUtil;

    @MockitoBean
    private KnowledgeBaseService knowledgeBaseService;

    @MockitoBean
    private KnowledgeBaseMapper knowledgeBaseMapper;

    @MockitoBean
    private UserMapper userMapper;

    @TestConfiguration(proxyBeanMethods = false)
    static class FilterRegistrationConfig {

        @Bean
        FilterRegistrationBean<JwtAuthenticationFilter> jwtFilterRegistration(
                JwtAuthenticationFilter filter
        ) {
            FilterRegistrationBean<JwtAuthenticationFilter> registration =
                    new FilterRegistrationBean<>(filter);
            registration.setEnabled(false);
            return registration;
        }
    }

    @Test
    void listWithoutTokenShouldReturnUnauthorized() throws Exception {
        mockMvc.perform(get("/api/knowledge-bases"))
                .andExpect(status().isUnauthorized());

        verifyNoInteractions(knowledgeBaseService);
    }

    @Test
    void listWithInvalidTokenShouldReturnUnauthorized() throws Exception {
        mockMvc.perform(
                        get("/api/knowledge-bases")
                                .header(
                                        HttpHeaders.AUTHORIZATION,
                                        "Bearer invalid-token"
                                )
                )
                .andExpect(status().isUnauthorized());

        verifyNoInteractions(knowledgeBaseService);
    }

    @Test
    void listWithValidTokenShouldUseCurrentUserId() throws Exception {
        Long userId = 7L;
        String token = jwtUtil.generateToken(userId);

        KnowledgeBase knowledgeBase = new KnowledgeBase();
        knowledgeBase.setId(10L);
        knowledgeBase.setName("测试知识库");
        knowledgeBase.setDescription("用于测试 JWT 用户身份");
        knowledgeBase.setOwnerId(userId);

        when(knowledgeBaseService.list(userId))
                .thenReturn(List.of(knowledgeBase));

        mockMvc.perform(
                        get("/api/knowledge-bases")
                                .header(
                                        HttpHeaders.AUTHORIZATION,
                                        "Bearer " + token
                                )
                )
                .andExpect(status().isOk())
                .andExpect(
                        content().contentTypeCompatibleWith(
                                MediaType.APPLICATION_JSON
                        )
                )
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("查询成功"))
                .andExpect(jsonPath("$.data[0].id").value(10))
                .andExpect(jsonPath("$.data[0].ownerId").value(7));

        verify(knowledgeBaseService).list(userId);
    }

    @Test
    void createWithBlankNameShouldReturnBadRequest() throws Exception {
        Long userId = 7L;
        String token = jwtUtil.generateToken(userId);

        String requestBody = """
                {
                  "name": " ",
                  "description": "测试描述"
                }
                """;

        mockMvc.perform(
                        post("/api/knowledge-bases")
                                .header(
                                        HttpHeaders.AUTHORIZATION,
                                        "Bearer " + token
                                )
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(requestBody)
                )
                .andExpect(status().isBadRequest())
                .andExpect(
                        content().contentTypeCompatibleWith(
                                MediaType.APPLICATION_JSON
                        )
                )
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(
                        jsonPath("$.message")
                                .value("知识库不能为空")
                );

        verifyNoInteractions(knowledgeBaseService);
    }
}
