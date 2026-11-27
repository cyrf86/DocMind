package com.docmind.backend.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.docmind.backend.dto.LoginRequestDTO;
import com.docmind.backend.dto.RegisterRequestDTO;
import com.docmind.backend.entity.User;
import com.docmind.backend.mapper.UserMapper;
import com.docmind.backend.service.AuthService;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.docmind.backend.util.JwtUtil;



@Service
public class AuthServiceImpl implements AuthService{
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthServiceImpl(
            UserMapper userMapper,
            PasswordEncoder passwordEncoder,
            JwtUtil jwtUtil
    ){
        this.userMapper=userMapper;
        this.passwordEncoder=passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @Override
    public void register(RegisterRequestDTO request){
        //1.检查用户名是否已经存在
        Long usernameCount=userMapper.selectCount(
                new LambdaQueryWrapper<User>().eq(User::getUsername,request.getUsername())
        );

        if(usernameCount>0){
            throw new ResponseStatusException(HttpStatus.CONFLICT,"用户名已存在");
        }

        //2.检查邮箱是否已经存在
        Long emailCount=userMapper.selectCount(
                new LambdaQueryWrapper<User>().eq(User::getEmail,request.getEmail())
        );

        if(emailCount>0){
            throw new ResponseStatusException(HttpStatus.CONFLICT,"邮箱已被注册");
        }

        //3.创建用户对象
        User user=new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());

        //4.BCrypt哈希密码
        user.setPassword(
                passwordEncoder.encode(request.getPassword())
        );

        //5.保存用户到数据库
        try{
            userMapper.insert(user);
        }catch(DuplicateKeyException e){
            //防止两个相同用户名/邮箱的请求同时注册
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,"用户名或邮箱已存在"
            );
        }
    }

    @Override
    public String login(LoginRequestDTO request){
        //1.根据用户名查询用户
        User user=userMapper.selectOne(new LambdaQueryWrapper<User>().eq(User::getUsername,request.getUsername()).last("LIMIT 1"));

        //2.用户不存在，返回登录失败
        if (user==null){
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"用户名或密码错误");
        }

        //3.使用 BCrypt 验证密码
        boolean passwordMatches=passwordEncoder.matches(request.getPassword(),user.getPassword());

        //4.密码错误，返回登录失败
        if (!passwordMatches){
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"用户名或密码错误");
        }

        //5.登录成功，生成 JWT Token
        return jwtUtil.generateToken(user.getId());
    }
}
