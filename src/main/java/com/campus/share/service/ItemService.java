package com.campus.share.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.campus.share.dao.ApplyDao;
import com.campus.share.dao.CategoryDao;
import com.campus.share.dao.ItemDao;
import com.campus.share.dao.UserDao;
import com.campus.share.dto.ItemDetailDto;
import com.campus.share.dto.ItemDto;
import com.campus.share.dto.ItemWithApplyDto;
import com.campus.share.entity.Apply;
import com.campus.share.entity.Category;
import com.campus.share.entity.Item;
import com.campus.share.entity.User;
import com.campus.share.vo.ItemVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ItemService {

    @Autowired
    private ItemDao itemDao;

    @Autowired
    private UserDao userDao;

    @Autowired
    private CategoryDao categoryDao;
    
    @Autowired
    private ApplyDao applyDao;

    public String publish(ItemDto dto) {
        if (dto.getTitle() == null || dto.getTitle().length() < 2) {
            return "标题太短，发布失败";
        }

        Item item = new Item();
        item.setUserId(dto.getUserId() != null ? dto.getUserId() : 1);
        item.setTitle(dto.getTitle());
        item.setContent(dto.getContent());
        item.setCategoryId(dto.getCategoryId());
        item.setStatus(0);

        itemDao.insert(item);
        return "发布成功，等待审核";
    }

    public Item getItemDetail(Integer id) {
        return itemDao.selectById(id);
    }

    public List<Item> getAllItems() {
        QueryWrapper<Item> wrapper = new QueryWrapper<>();
        wrapper.eq("status", 1);
        wrapper.orderByDesc("create_time");
        return itemDao.selectList(wrapper);
    }
    // 修改原有的 getAllItems 或 search 方法
    public List<ItemVO> getAllItemsWithCategory() {
        // 调用新的 Dao 方法，传入 null 表示不筛选特定分类
        return itemDao.searchItemsWithCategory(null, null);
    }

    public List<ItemVO> searchItemsWithCategory(Integer categoryId, String keyword) {
        return itemDao.searchItemsWithCategory(categoryId, keyword);
    }

    public List<Item> getAllItemsForAdmin() {
        QueryWrapper<Item> wrapper = new QueryWrapper<>();
        wrapper.orderByDesc("create_time");
        return itemDao.selectList(wrapper);
    }

    public List<Item> getPendingItems() {
        QueryWrapper<Item> wrapper = new QueryWrapper<>();
        wrapper.eq("status", 0);
        wrapper.orderByDesc("create_time");
        return itemDao.selectList(wrapper);
    }

    public List<Item> search(Integer categoryId, String keyword) {
        QueryWrapper<Item> wrapper = new QueryWrapper<>();
        wrapper.eq("status", 1);
        if (categoryId != null) {
            wrapper.eq("category_id", categoryId);
        }
        if (keyword != null && !keyword.isEmpty()) {
            wrapper.and(w -> w.like("title", keyword).or().like("content", keyword));
        }
        wrapper.orderByDesc("create_time");
        return itemDao.selectList(wrapper);
    }

    public String updateItem(Integer id, ItemDto dto) {
        Item item = itemDao.selectById(id);
        if (item == null) {
            return "物品不存在";
        }
        if (dto.getTitle() != null) {
            item.setTitle(dto.getTitle());
        }
        if (dto.getContent() != null) {
            item.setContent(dto.getContent());
        }
        if (dto.getCategoryId() != null) {
            item.setCategoryId(dto.getCategoryId());
        }
        if (dto.getStatus() != null) {
            item.setStatus(dto.getStatus());
        }
        itemDao.updateById(item);
        return "修改成功";
    }

    public String deleteItem(Integer id) {
        Item item = itemDao.selectById(id);
        if (item == null) {
            return "物品不存在";
        }
        item.setStatus(2);
        itemDao.updateById(item);
        return "删除成功";
    }

    public List<ItemDetailDto> getAllItemDetailsForAdmin() {
        List<Item> items = getAllItemsForAdmin();
        List<ItemDetailDto> details = new ArrayList<>();
        for (Item item : items) {
            ItemDetailDto dto = new ItemDetailDto();
            dto.setId(item.getId());
            dto.setTitle(item.getTitle());
            dto.setDescription(item.getContent());
            dto.setCategoryId(item.getCategoryId());
            dto.setUserId(item.getUserId());
            dto.setStatus(item.getStatus());
            dto.setCreateTime(item.getCreateTime());
            
            Category category = categoryDao.selectById(item.getCategoryId());
            if (category != null) {
                dto.setCategoryName(category.getName());
            }
            
            User user = userDao.selectById(item.getUserId());
            if (user != null) {
                dto.setUsername(user.getUsername());
                dto.setPhone(user.getPhone());
            }
            
            if (item.getStatus() == 0) {
                dto.setStatusText("待审核");
            } else if (item.getStatus() == 1) {
                dto.setStatusText("已上架");
            } else {
                dto.setStatusText("已下架");
            }
            
            details.add(dto);
        }
        return details;
    }
    
    public ItemWithApplyDto getItemDetailWithApply(Integer itemId, Integer userId) {
        Item item = itemDao.selectById(itemId);
        if (item == null) {
            return null;
        }
        
        ItemWithApplyDto dto = new ItemWithApplyDto();
        dto.setId(item.getId());
        dto.setUserId(item.getUserId());
        dto.setCategoryId(item.getCategoryId());
        dto.setTitle(item.getTitle());
        dto.setContent(item.getContent());
        dto.setStatus(item.getStatus());
        dto.setCreateTime(item.getCreateTime());
        
        Category category = categoryDao.selectById(item.getCategoryId());
        if (category != null) {
            dto.setCategoryName(category.getName());
        }
        
        User user = userDao.selectById(item.getUserId());
        if (user != null) {
            dto.setUsername(user.getUsername());
        }
        
        if (item.getStatus() == 0) {
            dto.setStatusText("审核中");
        } else if (item.getStatus() == 1) {
            dto.setStatusText("在售");
        } else {
            dto.setStatusText("已下架");
        }
        
        if (userId != null) {
            QueryWrapper<Apply> wrapper = new QueryWrapper<>();
            wrapper.eq("item_id", itemId);
            wrapper.eq("user_id", userId);
            Apply apply = applyDao.selectOne(wrapper);
            
            if (apply != null) {
                dto.setApplied(1);
                dto.setApplyStatus(apply.getStatus());
                dto.setAppointTime(apply.getAppointTime());
                
                if (apply.getStatus() == 0) {
                    dto.setApplyStatusText("待审核");
                } else if (apply.getStatus() == 1) {
                    dto.setApplyStatusText("已通过");
                } else if (apply.getStatus() == 2) {
                    dto.setApplyStatusText("已拒绝");
                } else if (apply.getStatus() == 3) {
                    dto.setApplyStatusText("已领取");
                }
            } else {
                dto.setApplied(0);
            }
        }
        
        return dto;
    }
}
