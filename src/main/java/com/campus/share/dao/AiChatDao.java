package com.campus.share.dao;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.campus.share.entity.AiChat;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AiChatDao extends BaseMapper<AiChat> {
    default List<AiChat> getByUserId(Integer userId) {
        QueryWrapper<AiChat> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", userId);
        wrapper.orderByDesc("create_time");
        return selectList(wrapper);
    }
}