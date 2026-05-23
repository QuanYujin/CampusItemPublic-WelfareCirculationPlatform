package com.campus.share.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.campus.share.dao.ApplyDao;
import com.campus.share.dao.DonateDao;
import com.campus.share.dao.ItemDao;
import com.campus.share.dao.UserDao;
import com.campus.share.entity.Apply;
import com.campus.share.entity.Donate;
import com.campus.share.entity.Item;
import com.campus.share.entity.User;
import com.campus.share.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserDao userDao;

    @Autowired
    private ItemDao itemDao;

    @Autowired
    private ApplyDao applyDao;

    @Autowired
    private DonateDao donateDao;

    @Override
    public boolean register(User user) {
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("username", user.getUsername());
        User existing = userDao.selectOne(wrapper);
        if (existing != null) {
            return false;
        }
        user.setStatus(1);
        return userDao.insert(user) > 0;
    }

    @Override
    public User login(String username, String password) {
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("username", username);
        User user = userDao.selectOne(wrapper);
        if (user == null) {
            return null;
        }
        if (user.getPassword().equals(password)) {
            if (user.getStatus() != null && user.getStatus() == 0) {
                return null;
            }
            return user;
        }
        return null;
    }

    @Override
    public User getUserById(Integer userId) {
        return userDao.selectById(userId);
    }

    @Override
    public boolean updateUser(User user) {
        return userDao.updateById(user) > 0;
    }

    @Override
    public boolean updatePassword(Integer userId, String newPassword) {
        User user = userDao.selectById(userId);
        if (user != null) {
            user.setPassword(newPassword);
            return userDao.updateById(user) > 0;
        }
        return false;
    }

    @Override
    public List<Item> getItemsByUserId(Integer userId) {
        QueryWrapper<Item> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", userId);
        return itemDao.selectList(wrapper);
    }

    @Override
    public List<Object> getAppliesByUserId(Integer userId) {
        QueryWrapper<Apply> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", userId);
        List<Apply> applies = applyDao.selectList(wrapper);
        List<Object> result = new ArrayList<>();
        
        for (Apply apply : applies) {
            Item item = itemDao.selectById(apply.getItemId());
            Map<String, Object> applyInfo = new HashMap<>();
            applyInfo.put("id", apply.getId());
            applyInfo.put("itemId", apply.getItemId());
            applyInfo.put("itemTitle", item != null ? item.getTitle() : "未知物品");
            applyInfo.put("status", apply.getStatus());
            applyInfo.put("createTime", apply.getCreateTime());
            applyInfo.put("appointTime", apply.getAppointTime());
            result.add(applyInfo);
        }
        
        return result;
    }

    @Override
    public List<Object> getDonatesByUserId(Integer userId) {
        QueryWrapper<Donate> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", userId);
        List<Donate> donates = donateDao.selectList(wrapper);
        List<Object> result = new ArrayList<>();
        
        for (Donate donate : donates) {
            Map<String, Object> donateInfo = new HashMap<>();
            donateInfo.put("id", donate.getId());
            donateInfo.put("userId", donate.getUserId());
            donateInfo.put("title", donate.getTitle());
            donateInfo.put("content", donate.getContent());
            donateInfo.put("createTime", donate.getCreateTime());
            result.add(donateInfo);
        }
        
        return result;
    }
}