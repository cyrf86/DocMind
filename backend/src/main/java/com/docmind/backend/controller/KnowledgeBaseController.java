package com.docmind.backend.controller;

import com.docmind.backend.common.ApiResponse;
import com.docmind.backend.dto.KnowledgeBaseDTO;
import com.docmind.backend.entity.KnowledgeBase;
import com.docmind.backend.service.KnowledgeBaseService;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/knowledge-bases")
public class KnowledgeBaseController {
    private final KnowledgeBaseService knowledgeBaseService;
    public KnowledgeBaseController(KnowledgeBaseService knowledgeBaseService){
        this.knowledgeBaseService=knowledgeBaseService;
    }

    //创建知识库
    @PostMapping
    public ApiResponse<Long> create(@AuthenticationPrincipal Long userId, @Valid @RequestBody KnowledgeBaseDTO dto){
        KnowledgeBase knowledgeBase=knowledgeBaseService.create(dto,userId);
        return ApiResponse.success("知识库创建成功",knowledgeBase.getId());
    }

    //查询所有知识库
    @GetMapping
    public ApiResponse<List<KnowledgeBase>> list(@AuthenticationPrincipal Long userId) {
        List<KnowledgeBase> knowledgeBases= knowledgeBaseService.list(userId);
        return ApiResponse.success("查询成功",knowledgeBases);
    }

    //根据 ID 查询
    @GetMapping("/{id}")
    public  ApiResponse<KnowledgeBase> getById(@PathVariable Long id, @AuthenticationPrincipal Long userId){
        KnowledgeBase knowledgeBase= knowledgeBaseService.getById(id,userId);
        return ApiResponse.success("查询成功",knowledgeBase);
    }

    //修改知识库
    @PutMapping("/{id}")
    public ApiResponse<Void> update(
            @PathVariable Long id,
            @AuthenticationPrincipal Long userId,
            @Valid @RequestBody KnowledgeBaseDTO dto

    ){
       knowledgeBaseService.update(id,dto,userId);
        return ApiResponse.success("修改成功",null);
    }

    //删除知识库
    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id,@AuthenticationPrincipal Long userId){
        knowledgeBaseService.delete(id,userId);
        return   ApiResponse.success("删除成功",null);
    }

}
