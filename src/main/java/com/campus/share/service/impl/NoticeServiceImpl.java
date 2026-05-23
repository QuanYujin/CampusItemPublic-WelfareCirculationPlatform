package com.campus.share.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.campus.share.dao.NoticeDao;
import com.campus.share.entity.Notice;
import com.campus.share.service.NoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoticeServiceImpl implements NoticeService {

    @Autowired
    private NoticeDao noticeDao;

    @Override
    public boolean addNotice(Notice notice) {
        return noticeDao.insert(notice) > 0;
    }

    @Override
    public boolean updateNotice(Notice notice) {
        return noticeDao.updateById(notice) > 0;
    }

    @Override
    public boolean deleteNotice(Integer noticeId) {
        return noticeDao.deleteById(noticeId) > 0;
    }

    @Override
    public List<Notice> getAllNotices() {
        QueryWrapper<Notice> queryWrapper = new QueryWrapper<>();
        queryWrapper.orderByDesc("create_time");
        return noticeDao.selectList(queryWrapper);
    }

    @Override
    public Notice getNoticeById(Integer noticeId) {
        return noticeDao.selectById(noticeId);
    }
}
