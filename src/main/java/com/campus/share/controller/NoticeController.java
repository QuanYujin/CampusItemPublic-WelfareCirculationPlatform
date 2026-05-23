package com.campus.share.controller;

import com.campus.share.common.Result;
import com.campus.share.entity.Notice;
import com.campus.share.service.NoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notice")
public class NoticeController {

    @Autowired
    private NoticeService noticeService;

    @PostMapping("/add")
    public Result<String> addNotice(@RequestBody Notice notice) {
        boolean success = noticeService.addNotice(notice);
        if (success) {
            return Result.success("发布成功");
        }
        return Result.error("发布失败");
    }

    @PostMapping("/update")
    public Result<String> updateNotice(@RequestBody Notice notice) {
        boolean success = noticeService.updateNotice(notice);
        if (success) {
            return Result.success("修改成功");
        }
        return Result.error("修改失败");
    }

    @PostMapping("/delete")
    public Result<String> deleteNotice(@RequestParam Integer noticeId) {
        boolean success = noticeService.deleteNotice(noticeId);
        if (success) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }

    @GetMapping("/list")
    public Result<List<Notice>> getAllNotices() {
        List<Notice> notices = noticeService.getAllNotices();
        return Result.success(notices);
    }

    @GetMapping("/detail")
    public Result<Notice> getNoticeById(@RequestParam Integer noticeId) {
        Notice notice = noticeService.getNoticeById(noticeId);
        if (notice != null) {
            return Result.success(notice);
        }
        return Result.error("公告不存在");
    }
}
