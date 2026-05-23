package com.campus.share.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.campus.share.dao.*;
import com.campus.share.entity.Category;
import com.campus.share.entity.Item;
import com.campus.share.entity.User;
import com.campus.share.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    private UserDao userDao;

    @Autowired
    private ItemDao itemDao;

    @Autowired
    private CategoryDao categoryDao;

    @Autowired
    private ApplyDao applyDao;

    @Autowired
    private DonateDao donateDao;

    @Override
    public List<User> getAllUsers() {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.orderByDesc("create_time");
        return userDao.selectList(queryWrapper);
    }

    @Override
    public boolean checkItem(Integer itemId, Integer status) {
        Item item = itemDao.selectById(itemId);
        if (item == null) {
            return false;
        }
        item.setStatus(status);
        return itemDao.updateById(item) > 0;
    }

    @Override
    public boolean forbidItem(Integer itemId) {
        Item item = itemDao.selectById(itemId);
        if (item == null) {
            return false;
        }
        item.setStatus(2);
        return itemDao.updateById(item) > 0;
    }

    @Override
    public Map<String, Object> getPlatformData() {
        Map<String, Object> data = new HashMap<>();
        
        data.put("userCount", userDao.selectCount(null));
        data.put("itemCount", itemDao.selectCount(null));
        data.put("applyCount", applyDao.selectCount(null));
        data.put("donateCount", donateDao.selectCount(null));
        
        QueryWrapper<Item> pendingWrapper = new QueryWrapper<>();
        pendingWrapper.eq("status", 0);
        data.put("pendingItemCount", itemDao.selectCount(pendingWrapper));
        
        QueryWrapper<Item> approvedWrapper = new QueryWrapper<>();
        approvedWrapper.eq("status", 1);
        data.put("approvedItemCount", itemDao.selectCount(approvedWrapper));
        
        return data;
    }

    @Override
    public boolean addCategory(String name) {
        Category category = new Category();
        category.setName(name);
        return categoryDao.insert(category) > 0;
    }

    @Override
    public boolean updateCategory(Integer categoryId, String name) {
        Category category = categoryDao.selectById(categoryId);
        if (category == null) {
            return false;
        }
        category.setName(name);
        return categoryDao.updateById(category) > 0;
    }

    @Override
    public boolean deleteCategory(Integer categoryId) {
        return categoryDao.deleteById(categoryId) > 0;
    }

    @Override
    public List<Category> getAllCategories() {
        return categoryDao.selectList(null);
    }

    @Override
    public boolean toggleUserStatus(Integer userId) {
        User user = userDao.selectById(userId);
        if (user == null) {
            return false;
        }
        user.setStatus(user.getStatus() == 1 ? 0 : 1);
        return userDao.updateById(user) > 0;
    }
}
