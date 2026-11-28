package com.docmind.backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import com.docmind.backend.security.JwtAuthenticationFilter;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {
    private final JwtAuthenticationFilter jwtAuthenticationFilter;
    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter){
        this.jwtAuthenticationFilter=jwtAuthenticationFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception{
        http
                //Docmind使用 Authorization 请求头传递 JWT
                //不依赖浏览器 Cookie 维持登录状态
                .csrf(AbstractHttpConfigurer::disable)
                //这是 REST API，不使用 Spring Security 默认登录页
                .formLogin(AbstractHttpConfigurer::disable)
                //不使用浏览器弹窗式的 HTTP Basic 认证
                .httpBasic(AbstractHttpConfigurer::disable)
                //每次请求都通过 JWT 重新确认身份，不创建登录 Session
                .sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                //未认证时明确返回 HTTP 401
                .exceptionHandling(exception->exception.authenticationEntryPoint(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)))
                //定义接口访问规则
                .authorizeHttpRequests(authonrize->authonrize.requestMatchers("/api/auth/register","/api/auth/login").permitAll().anyRequest().authenticated())
                //JWT 过滤器必须在用户名密码认真过滤器之前执行
                .addFilterBefore(jwtAuthenticationFilter,UsernamePasswordAuthenticationFilter.class);;
        return http.build();
    }
}
