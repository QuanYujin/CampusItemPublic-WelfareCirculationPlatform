package com.campus.share.service;

import com.campus.share.entity.Notice;

import java.util.List;

public interface NoticeService {
    boolean addNotice(Notice notice);

    boolean updateNotice(Notice notice);

    boolean deleteNotice(Integer noticeId);

    List<Notice> getAllNotices();

    Notice getNoticeById(Integer noticeId);
}
