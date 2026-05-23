package com.campus.share.service;

import com.campus.share.entity.Item;
import com.campus.share.entity.User;

import java.util.List;

public interface UserService {

    boolean register(User user);

    User login(String username, String password);

    User getUserById(Integer userId);

    boolean updateUser(User user);

    boolean updatePassword(Integer userId, String newPassword);

    List<Item> getItemsByUserId(Integer userId);

    List<Object> getAppliesByUserId(Integer userId);

    List<Object> getDonatesByUserId(Integer userId);
}