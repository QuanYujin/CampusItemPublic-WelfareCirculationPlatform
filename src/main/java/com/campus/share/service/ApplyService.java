package com.campus.share.service;

import com.campus.share.entity.Apply;
import com.campus.share.entity.Appointment;

import java.util.List;

public interface ApplyService {

    boolean addApply(Apply apply);

    Apply getApplyById(Integer applyId);

    boolean addAppointment(Appointment appointment);

    List<Apply> getPendingApplies();

    List<Apply> getAllApplies();

    boolean approveApply(Integer applyId);

    boolean rejectApply(Integer applyId);
    
    boolean updateAppointTime(Integer itemId, Integer userId, String appointTime);
    
    Apply getApplyByItemAndUser(Integer itemId, Integer userId);
    
    boolean confirmReceive(Integer itemId, Integer userId);
}
