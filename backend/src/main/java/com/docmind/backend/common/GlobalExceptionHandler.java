package com.docmind.backend.common;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Void>> handleValidation(MethodArgumentNotValidException e){
        String message="参数错误";

        if(!e.getBindingResult().getFieldErrors().isEmpty()){
            FieldError error=e.getBindingResult().getFieldErrors().get(0);
            message=error.getDefaultMessage();
        }

        return ResponseEntity.badRequest().body(
                ApiResponse.error(400,message)
        );
    }

    //业务异常，例如用户名重复
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ApiResponse<Void>> handleBusiness(ResponseStatusException e ){
        int code=e.getStatusCode().value();
        return ResponseEntity.status(e.getStatusCode()).body(
                ApiResponse.error(code,e.getReason()==null?"请求失败":e.getReason())
        );
    }

    //数据库唯一索引冲突
    @ExceptionHandler(DuplicateKeyException.class)
    public ResponseEntity<ApiResponse<Void>> handleDuplicate(DuplicateKeyException e){
        return ResponseEntity.status(HttpStatus.CONFLICT).body(ApiResponse.error(409,"用户名或邮箱已存在"));
    }

    //JSON 格式错误
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiResponse<Void>> handleJson(HttpMessageNotReadableException e){
        return ResponseEntity.badRequest().body(ApiResponse.error(400,"请求 JSON 格式错误"));
    }

    //其他未知异常
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> HandleOther(Exception e){
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                ApiResponse.error(500,"服务器内部错误")
        );
    }
}
