package com.campus.share.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.campus.share.entity.Donate;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface DonateDao extends BaseMapper<Donate> {
}