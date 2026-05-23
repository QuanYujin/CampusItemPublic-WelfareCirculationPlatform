package com.campus.share.controller;

import com.campus.share.common.Result;
import com.campus.share.entity.Category;
import com.campus.share.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/category")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @GetMapping("/list")
    public Result<List<Category>> list() {
        List<Category> categories = categoryService.getAll();
        return Result.success(categories);
    }

    @PostMapping("/add")
    public Result<String> add(@RequestParam String name) {
        String result = categoryService.add(name);
        if ("添加成功".equals(result)) {
            return Result.success(result);
        }
        return Result.error(result);
    }

    @PostMapping("/update")
    public Result<String> update(@RequestParam Integer id, @RequestParam String name) {
        String result = categoryService.update(id, name);
        if ("修改成功".equals(result)) {
            return Result.success(result);
        }
        return Result.error(result);
    }

    @PostMapping("/delete")
    public Result<String> delete(@RequestParam Integer id) {
        String result = categoryService.delete(id);
        if ("删除成功".equals(result)) {
            return Result.success(result);
        }
        return Result.error(result);
    }
}