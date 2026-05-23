package com.campus.share.controller;

import com.campus.share.common.Result;
import com.campus.share.dto.ItemDetailDto;
import com.campus.share.dto.ItemDto;
import com.campus.share.dto.ItemWithApplyDto;
import com.campus.share.entity.Item;
import com.campus.share.service.ItemService;
import com.campus.share.vo.ItemVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/item")
public class ItemController {

    @Autowired
    private ItemService itemService;

    @PostMapping("/add")
    public Result<String> add(@RequestBody ItemDto dto) {
        String result = itemService.publish(dto);
        if (result.contains("成功")) {
            return Result.success(result);
        }
        return Result.error(result);
    }

    @GetMapping("/get")
    public Result<Item> getDetail(Integer id) {
        Item item = itemService.getItemDetail(id);
        if (item != null) {
            return Result.success(item);
        }
        return Result.error("物品不存在");
    }
    
    @GetMapping("/get-with-apply")
    public Result<ItemWithApplyDto> getDetailWithApply(@RequestParam Integer id, @RequestParam(required = false) String userId) {
        Integer userIdInt = null;
        if (userId != null && !userId.isEmpty()) {
            try {
                userIdInt = Integer.parseInt(userId);
            } catch (NumberFormatException e) {
                userIdInt = null;
            }
        }
        ItemWithApplyDto item = itemService.getItemDetailWithApply(id, userIdInt);
        if (item != null) {
            return Result.success(item);
        }
        return Result.error("物品不存在");
    }

    @GetMapping("/list")
    public Result<List<ItemVO>> list() { // 返回类型改为 ItemVO
        List<ItemVO> items = itemService.getAllItemsWithCategory();
        return Result.success(items);
    }

    @GetMapping("/admin/list")
    public Result<List<ItemDetailDto>> adminList() {
        List<ItemDetailDto> items = itemService.getAllItemDetailsForAdmin();
        return Result.success(items);
    }

    @GetMapping("/pending")
    public Result<List<Item>> pending() {
        List<Item> items = itemService.getPendingItems();
        return Result.success(items);
    }


    @GetMapping("/search")
    public Result<List<ItemVO>> search(Integer categoryId, String keyword) {
        List<ItemVO> items = itemService.searchItemsWithCategory(categoryId, keyword);
        return Result.success(items);
    }
    @PostMapping("/update")
    public Result<String> update(@RequestParam Integer id, @RequestBody ItemDto dto) {
        String result = itemService.updateItem(id, dto);
        if ("修改成功".equals(result)) {
            return Result.success(result);
        }
        return Result.error(result);
    }

    @PostMapping("/delete")
    public Result<String> delete(@RequestParam Integer id) {
        String result = itemService.deleteItem(id);
        if ("删除成功".equals(result)) {
            return Result.success(result);
        }
        return Result.error(result);
    }
}
