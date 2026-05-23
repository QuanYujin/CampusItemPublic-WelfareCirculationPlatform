package com.campus.share.service;

import com.campus.share.entity.Category;
import com.campus.share.entity.Item;
import com.campus.share.entity.User;

import java.util.List;
import java.util.Map;

public interface AdminService {
    List<User> getAllUsers();

    boolean checkItem(Integer itemId, Integer status);

    boolean forbidItem(Integer itemId);

    Map<String, Object> getPlatformData();

    boolean addCategory(String name);

    boolean updateCategory(Integer categoryId, String name);

    boolean deleteCategory(Integer categoryId);

    List<Category> getAllCategories();

    boolean toggleUserStatus(Integer userId);
}
