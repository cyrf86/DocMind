package com.docmind.backend.security;

import com.docmind.backend.util.JwtUtil;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
import java.io.StringReader;
import java.util.Collections;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private static final String BEARER_PREFIX="Bearer ";
    private final JwtUtil jwtUtil;

    public JwtAuthenticationFilter(JwtUtil jwtUtil){
        this.jwtUtil=jwtUtil;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,HttpServletResponse response,
            FilterChain filterChain
    )throws ServletException,IOException{
        //1.从请求头中获取 Authorization
        String authorizationHeader=request.getHeader(HttpHeaders.AUTHORIZATION);
        //2.没有携带 Bear Token，直接交给后面的过滤器
        if(authorizationHeader==null || !authorizationHeader.startsWith(BEARER_PREFIX)){
            filterChain.doFilter(request,response);
            return;
        }
        //3.去掉前面的“Bearer ”，得到真正的 JWT
        String token=authorizationHeader.substring(BEARER_PREFIX.length()).trim();
        //4.当前请求还没有认证，并且 Token 有效时，建立认证身份
        if(SecurityContextHolder.getContext().getAuthentication()==null && jwtUtil.validateToken(token)){
            try {
                //5.从 Token 的 subject 中获得用户 ID
                Long userId=jwtUtil.getUserId(token);
                //6.创建一个“已经认证”的身份对象
                UsernamePasswordAuthenticationToken authentication=UsernamePasswordAuthenticationToken.authenticated(userId,null,Collections.emptyList());
                //7.保存本次请求的 IP、Session ID 等 Web 请求信息
                authentication.setDetails(
                        new WebAuthenticationDetailsSource()
                                .buildDetails(request)
                );

                //8.创建并设置当前请求的安全上下文
                SecurityContext context=SecurityContextHolder.createEmptyContext();
                context.setAuthentication(authentication);
                SecurityContextHolder.setContext(context);
            }catch(JwtException | IllegalArgumentException ignored){
                //Token 解析失败时不建立认证身份
                //后续访问受保护接口时，Spring Security会返回 401
            }
        }

        //9.无论是否认证成功，都继续执行后面的安全过滤器
        filterChain.doFilter(request,response);
    }
}
