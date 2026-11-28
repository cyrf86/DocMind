package com.docmind.backend.service;

import com.docmind.backend.dto.KnowledgeBaseDTO;
import com.docmind.backend.entity.KnowledgeBase;
import java.util.List;

public interface KnowledgeBaseService {
    //创建知识库
   KnowledgeBase create(KnowledgeBaseDTO dto, Long userId);

    //查询所有知识库
    List<KnowledgeBase> list(Long userId);

    //根据 iD 查询
    KnowledgeBase getById(Long id,Long userId);

    //修改知识库
    void update(Long id,KnowledgeBaseDTO dto,Long userId);

    //删除知识库
    void delete(Long id,Long userId);
}
