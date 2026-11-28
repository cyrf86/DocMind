package com.docmind.backend.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.docmind.backend.dto.KnowledgeBaseDTO;
import com.docmind.backend.entity.KnowledgeBase;
import com.docmind.backend.mapper.KnowledgeBaseMapper;
import com.docmind.backend.service.KnowledgeBaseService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class KnowledgeBaseServiceImpl
        implements KnowledgeBaseService {

    private final KnowledgeBaseMapper knowledgeBaseMapper;

    public KnowledgeBaseServiceImpl(
            KnowledgeBaseMapper knowledgeBaseMapper) {
        this.knowledgeBaseMapper = knowledgeBaseMapper;
    }

    @Override
    public KnowledgeBase create(KnowledgeBaseDTO dto, Long userId) {
        KnowledgeBase knowledgeBase = new KnowledgeBase();
        knowledgeBase.setName(dto.getName());
        knowledgeBase.setDescription(dto.getDescription());
        //ownerId来自验证过的 JWT 身份，不接受客户端指定
        knowledgeBase.setOwnerId(userId);
        int affectedRows = knowledgeBaseMapper.insert(knowledgeBase);
        if (affectedRows != 1) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR, "知识库创建失败"
            );


        }
        return knowledgeBase;
    }

    @Override
    public List<KnowledgeBase> list(Long userId) {
        return knowledgeBaseMapper.selectList(
                new LambdaQueryWrapper<KnowledgeBase>()
                        .eq(KnowledgeBase::getOwnerId, userId)
                        .orderByDesc(KnowledgeBase::getId)
        );
    }

    @Override
    public KnowledgeBase getById(Long id, Long userId) {
        KnowledgeBase knowledgeBase = knowledgeBaseMapper.selectOne(
                new LambdaQueryWrapper<KnowledgeBase>()
                        .eq(KnowledgeBase::getId, id)
                        .eq(KnowledgeBase::getOwnerId, userId)
        );
        if (knowledgeBase == null) {
            throw knowledgeBaseNotFound();
        }
        return knowledgeBase;
    }

    @Override
    public void update(Long id,KnowledgeBaseDTO dto,Long userId) {
        int affectedRows=knowledgeBaseMapper.update(null,
                new LambdaUpdateWrapper<KnowledgeBase>()
                        .eq(KnowledgeBase::getId,id)
                        .eq(KnowledgeBase::getOwnerId,userId)
                        .set(KnowledgeBase::getName,dto.getName())
                        .set(KnowledgeBase::getDescription,dto.getDescription())
                );
        if (affectedRows==0){
            throw knowledgeBaseNotFound();
        }

    }

    @Override
    public void delete(Long id,Long userId) {
        int affectedRows=knowledgeBaseMapper.delete(
                new LambdaQueryWrapper<KnowledgeBase>()
                        .eq(KnowledgeBase::getId,id)
                        .eq(KnowledgeBase::getOwnerId,userId)
        );
        if (affectedRows==0){
            throw knowledgeBaseNotFound();
        }
    }

    private ResponseStatusException knowledgeBaseNotFound(){
        return new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "知识库不存在"
        );
    }
}
