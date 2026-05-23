package com.campus.share.controller;

import com.campus.share.common.Result;
import com.campus.share.dto.CategoryDto;
import com.campus.share.entity.Category;
import com.campus.share.entity.User;
import com.campus.share.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @GetMapping("/userList")
    public Result<List<User>> getAllUsers() {
        List<User> users = adminService.getAllUsers();
        return Result.success(users);
    }

    @PostMapping("/checkItem")
    public Result<String> checkItem(@RequestParam Integer itemId, @RequestParam Integer status) {
        boolean success = adminService.checkItem(itemId, status);
        if (success) {
            return Result.success("审核成功");
        }
        return Result.error("审核失败");
    }

    @PostMapping("/forbidItem")
    public Result<String> forbidItem(@RequestParam Integer itemId) {
        boolean success = adminService.forbidItem(itemId);
        if (success) {
            return Result.success("下架成功");
        }
        return Result.error("下架失败");
    }

    @GetMapping("/data")
    public Result<Map<String, Object>> getPlatformData() {
        Map<String, Object> data = adminService.getPlatformData();
        return Result.success(data);
    }

    @PostMapping("/addCategory")
    public Result<String> addCategory(@RequestParam String name) {
        boolean success = adminService.addCategory(name);
        if (success) {
            return Result.success("添加成功");
        }
        return Result.error("添加失败");
    }

    @PostMapping("/updateCategory")
    public Result<String> updateCategory(@RequestBody CategoryDto categoryDto) {
        boolean success = adminService.updateCategory(categoryDto.getCategoryId(), categoryDto.getName());
        if (success) {
            return Result.success("修改成功");
        }
        return Result.error("修改失败");
    }

    @PostMapping("/deleteCategory")
    public Result<String> deleteCategory(@RequestParam Integer categoryId) {
        boolean success = adminService.deleteCategory(categoryId);
        if (success) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }

    @GetMapping("/categoryList")
    public Result<List<Category>> getAllCategories() {
        List<Category> categories = adminService.getAllCategories();
        return Result.success(categories);
    }

    @PostMapping("/toggleUserStatus")
    public Result<String> toggleUserStatus(@RequestParam Integer userId) {
        boolean success = adminService.toggleUserStatus(userId);
        if (success) {
            return Result.success("操作成功");
        }
        return Result.error("操作失败");
    }
}
