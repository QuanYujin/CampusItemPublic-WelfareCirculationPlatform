package com.campus.share.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.campus.share.dao.ApplyDao;
import com.campus.share.dao.AppointmentDao;
import com.campus.share.dao.ItemDao;
import com.campus.share.dao.UserDao;
import com.campus.share.dto.ApplyDetailDTO;
import com.campus.share.entity.Apply;
import com.campus.share.entity.Appointment;
import com.campus.share.entity.Item;
import com.campus.share.entity.User;
import com.campus.share.service.ApplyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ApplyServiceImpl implements ApplyService {

    @Autowired
    private ApplyDao applyDao;

    @Autowired
    private AppointmentDao appointmentDao;

    @Autowired
    private ItemDao itemDao;

    @Autowired
    private UserDao userDao;

    @Override
    public boolean addApply(Apply apply) {
        apply.setStatus(0);
        return applyDao.insert(apply) > 0;
    }

    @Override
    public Apply getApplyById(Integer applyId) {
        return applyDao.selectById(applyId);
    }

    @Override
    public boolean addAppointment(Appointment appointment) {
        appointment.setStatus(0);
        boolean success = appointmentDao.insert(appointment) > 0;
        if (success) {
            UpdateWrapper<Apply> wrapper = new UpdateWrapper<>();
            wrapper.eq("item_id", appointment.getItemId());
            wrapper.eq("user_id", appointment.getUserId());
            wrapper.set("appoint_time", appointment.getAppointTime());
            applyDao.update(null, wrapper);
        }
        return success;
    }
    
    @Override
    public boolean updateAppointTime(Integer itemId, Integer userId, String appointTime) {
        UpdateWrapper<Apply> wrapper = new UpdateWrapper<>();
        wrapper.eq("item_id", itemId);
        wrapper.eq("user_id", userId);
        wrapper.set("appoint_time", appointTime);
        return applyDao.update(null, wrapper) > 0;
    }
    
    @Override
    public Apply getApplyByItemAndUser(Integer itemId, Integer userId) {
        QueryWrapper<Apply> wrapper = new QueryWrapper<>();
        wrapper.eq("item_id", itemId);
        wrapper.eq("user_id", userId);
        return applyDao.selectOne(wrapper);
    }
    
    @Override
    public boolean confirmReceive(Integer itemId, Integer userId) {
        UpdateWrapper<Apply> wrapper = new UpdateWrapper<>();
        wrapper.eq("item_id", itemId);
        wrapper.eq("user_id", userId);
        wrapper.eq("status", 1);
        wrapper.set("status", 3);
        boolean success = applyDao.update(null, wrapper) > 0;
        
        if (success) {
            UpdateWrapper<Item> itemWrapper = new UpdateWrapper<>();
            itemWrapper.eq("id", itemId);
            itemWrapper.set("status", 2);
            itemDao.update(null, itemWrapper);
        }
        
        return success;
    }

    @Override
    public List<Apply> getPendingApplies() {
        QueryWrapper<Apply> wrapper = new QueryWrapper<>();
        wrapper.eq("status", 0);
        wrapper.orderByDesc("create_time");
        return applyDao.selectList(wrapper);
    }

    @Override
    public List<Apply> getAllApplies() {
        QueryWrapper<Apply> wrapper = new QueryWrapper<>();
        wrapper.orderByDesc("create_time");
        return applyDao.selectList(wrapper);
    }

    @Override
    public boolean approveApply(Integer applyId) {
        UpdateWrapper<Apply> wrapper = new UpdateWrapper<>();
        wrapper.eq("id", applyId);
        wrapper.eq("status", 0);
        wrapper.set("status", 1);
        return applyDao.update(null, wrapper) > 0;
    }

    @Override
    public boolean rejectApply(Integer applyId) {
        // 先获取记录信息，以便后续可能需要通知用户等（可选）
        Apply apply = applyDao.selectById(applyId);
        if (apply == null || apply.getStatus() != 0) {
            return false;
        }

        // 直接删除记录，这样用户再次申领时就相当于第一次申请
        return applyDao.deleteById(applyId) > 0;
    }

    public List<ApplyDetailDTO> getAllApplyDetails() {
        List<Apply> applies = getAllApplies();
        List<ApplyDetailDTO> details = new ArrayList<>();
        for (Apply apply : applies) {
            ApplyDetailDTO dto = new ApplyDetailDTO();
            dto.setId(apply.getId());
            dto.setItemId(apply.getItemId());
            dto.setUserId(apply.getUserId());
            dto.setStatus(apply.getStatus());
            dto.setAppointTime(apply.getAppointTime());
            dto.setCreateTime(apply.getCreateTime());
            
            Item item = itemDao.selectById(apply.getItemId());
            if (item != null) {
                dto.setItemTitle(item.getTitle());
            }
            
            User user = userDao.selectById(apply.getUserId());
            if (user != null) {
                dto.setUsername(user.getUsername());
                dto.setPhone(user.getPhone());
            }
            
            if (apply.getStatus() == 0) {
                dto.setStatusText("待审核");
            } else if (apply.getStatus() == 1) {
                dto.setStatusText("已通过");
            } else if (apply.getStatus() == 2) {
                dto.setStatusText("已拒绝");
            } else if (apply.getStatus() == 3) {
                dto.setStatusText("已领取");
            } else {
                dto.setStatusText("未知");
            }
            
            details.add(dto);
        }
        return details;
    }
}
