package com.campus.share.controller;

import com.campus.share.common.Result;
import com.campus.share.entity.Item;
import com.campus.share.entity.User;
import com.campus.share.service.ItemService;
import com.campus.share.service.UserService;
import javax.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private ItemService itemService;

    @PostMapping("/register")
    public Result<String> register(@RequestBody User user) {
        boolean success = userService.register(user);
        if (success) {
            return Result.success("注册成功");
        }
        return Result.error("注册失败，用户名已存在");
    }

    @PostMapping("/login")
    public Result<User> login(@RequestBody User user, HttpSession session) {
        User loginUser = userService.login(user.getUsername(), user.getPassword());
        if (loginUser != null) {
            session.setAttribute("userId", loginUser.getId());
            session.setAttribute("username", loginUser.getUsername());
            session.setAttribute("userStatus", loginUser.getStatus());
            session.setAttribute("userType", loginUser.getUserType());
            return Result.success(loginUser);
        }
        return Result.error("用户名或密码错误");
    }

    @PostMapping("/logout")
    public Result<String> logout(HttpSession session) {
        session.invalidate();
        return Result.success("退出成功");
    }

    @GetMapping("/info")
    public Result<User> getUserInfo(@RequestParam Integer userId) {
        User user = userService.getUserById(userId);
        if (user != null) {
            return Result.success(user);
        }
        return Result.error("用户不存在");
    }

    @PostMapping("/updateInfo")
    public Result<String> updateUserInfo(@RequestBody User user) {
        boolean success = userService.updateUser(user);
        if (success) {
            return Result.success("修改成功");
        }
        return Result.error("修改失败");
    }

    @PostMapping("/updatePwd")
    public Result<String> updatePassword(@RequestParam Integer userId, @RequestParam String newPassword) {
        boolean success = userService.updatePassword(userId, newPassword);
        if (success) {
            return Result.success("密码修改成功");
        }
        return Result.error("密码修改失败");
    }

    @GetMapping("/myItems")
    public Result<List<Item>> getMyItems(@RequestParam Integer userId) {
        List<Item> items = userService.getItemsByUserId(userId);
        return Result.success(items);
    }

    @GetMapping("/myApplies")
    public Result<List<Object>> getMyApplies(@RequestParam Integer userId) {
        List<Object> applies = userService.getAppliesByUserId(userId);
        return Result.success(applies);
    }

    @GetMapping("/myDonates")
    public Result<List<Object>> getMyDonates(@RequestParam Integer userId) {
        List<Object> donates = userService.getDonatesByUserId(userId);
        return Result.success(donates);
    }
}