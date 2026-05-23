package com.campus.share.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.campus.share.entity.Appointment;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface AppointmentDao extends BaseMapper<Appointment> {
}