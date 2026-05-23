package com.campus.share.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.campus.share.common.Result;
import com.campus.share.dao.ApplyDao;
import com.campus.share.dto.ApplyDetailDTO;
import com.campus.share.entity.Apply;
import com.campus.share.entity.Donate;
import com.campus.share.entity.Appointment;
import com.campus.share.service.ApplyService;
import com.campus.share.service.DonateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/apply")
public class ApplyController {

    @Autowired
    private ApplyService applyService;

    @Autowired
    private DonateService donateService;

    @Autowired
    private ApplyDao applyDao;

    @PostMapping("/add")
    public Result<String> addApply(@RequestBody Apply apply) {
        boolean success = applyService.addApply(apply);
        if (success) {
            return Result.success("申领成功，等待管理员审核");
        }
        return Result.error("申领失败");
    }

    @GetMapping("/check")
    public Result<Apply> checkApply(@RequestParam Integer itemId, @RequestParam Integer userId) {
        QueryWrapper<Apply> wrapper = new QueryWrapper<>();
        wrapper.eq("item_id", itemId);
        wrapper.eq("user_id", userId);
        wrapper.last("LIMIT 1");
        Apply apply = applyDao.selectOne(wrapper);
        if (apply != null) {
            return Result.success(apply);
        }
        return Result.error("未找到申领记录");
    }

    @PostMapping("/cancel")
    public Result<String> cancelApply(@RequestParam Integer itemId, @RequestParam Integer userId) {
        QueryWrapper<Apply> wrapper = new QueryWrapper<>();
        wrapper.eq("item_id", itemId);
        wrapper.eq("user_id", userId);
        wrapper.eq("status", 0);
        Long count = applyDao.selectCount(wrapper);
        if (count > 0) {
            applyDao.delete(wrapper);
            return Result.success("已取消申领");
        }
        return Result.error("取消失败或状态不允许取消");
    }

    @GetMapping("/progress")
    public Result<String> getApplyProgress(@RequestParam Integer applyId) {
        Apply apply = applyService.getApplyById(applyId);
        if (apply != null) {
            String statusText = getStatusText(apply.getStatus());
            return Result.success(statusText);
        }
        return Result.error("申领记录不存在");
    }

    @PostMapping("/appoint")
    public Result<String> addAppointment(@RequestBody Appointment appointment) {
        boolean success = applyService.addAppointment(appointment);
        if (success) {
            return Result.success("预约成功");
        }
        return Result.error("预约失败");
    }

    @PostMapping("/donate")
    public Result<String> addDonate(@RequestBody Donate donate) {
        boolean success = donateService.addDonate(donate);
        if (success) {
            return Result.success("捐赠成功");
        }
        return Result.error("捐赠失败");
    }

    @GetMapping("/admin/pending")
    public Result<List<Apply>> getPendingApplies() {
        List<Apply> applies = applyService.getPendingApplies();
        return Result.success(applies);
    }

    @GetMapping("/admin/list")
    public Result<List<ApplyDetailDTO>> getAllApplies() {
        List<ApplyDetailDTO> applies = ((com.campus.share.service.impl.ApplyServiceImpl) applyService).getAllApplyDetails();
        return Result.success(applies);
    }

    @PostMapping("/admin/approve")
    public Result<String> approveApply(@RequestParam Integer applyId) {
        boolean success = applyService.approveApply(applyId);
        if (success) {
            return Result.success("审核通过");
        }
        return Result.error("审核失败或状态不允许");
    }

    @PostMapping("/admin/reject")
    public Result<String> rejectApply(@RequestParam Integer applyId) {
        boolean success = applyService.rejectApply(applyId);
        if (success) {
            return Result.success("已拒绝申领");
        }
        return Result.error("操作失败或状态不允许");
    }
    
    @GetMapping("/get-apply-info")
    public Result<Apply> getApplyInfo(@RequestParam Integer itemId, @RequestParam Integer userId) {
        Apply apply = applyService.getApplyByItemAndUser(itemId, userId);
        if (apply != null) {
            return Result.success(apply);
        }
        return Result.error("未找到申领记录");
    }
    
    @PostMapping("/confirm-receive")
    public Result<String> confirmReceive(@RequestParam Integer itemId, @RequestParam Integer userId) {
        boolean success = applyService.confirmReceive(itemId, userId);
        if (success) {
            return Result.success("确认领取成功");
        }
        return Result.error("领取失败或状态不允许");
    }

    private String getStatusText(Integer status) {
        switch (status) {
            case 0: return "待审核";
            case 1: return "审核通过";
            case 2: return "已拒绝";
            case 3: return "已领取";
            default: return "未知";
        }
    }
}
