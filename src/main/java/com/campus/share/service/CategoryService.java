package com.campus.share.service;

import com.campus.share.dao.CategoryDao;
import com.campus.share.entity.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    @Autowired
    private CategoryDao categoryDao;

    public List<Category> getAll() {
        return categoryDao.selectList(null);
    }

    public String add(String name) {
        Category category = new Category();
        category.setName(name);
        categoryDao.insert(category);
        return "分类添加成功";
    }

    public String update(Integer id, String name) {
        Category category = new Category();
        category.setId(id);
        category.setName(name);
        categoryDao.updateById(category);
        return "分类修改成功";
    }

    public String delete(Integer id) {
        categoryDao.deleteById(id);
        return "分类删除成功";
    }

    public String getCategoryNameById(Integer id) {
        if (id == null) {
            return "未分类";
        }
        Category category = categoryDao.selectById(id);
        return category != null ? category.getName() : "未分类";
    }
}