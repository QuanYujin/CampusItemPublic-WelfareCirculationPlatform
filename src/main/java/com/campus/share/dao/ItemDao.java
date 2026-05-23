package com.campus.share.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.campus.share.entity.Item;
import com.campus.share.vo.ItemVO; // 引入新VO
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ItemDao extends BaseMapper<Item> {

    // 原有的搜索方法保持不变，或者也可以改为返回 ItemVO

    /**
     * 新增：查询物品列表并关联分类名称
     */
    @Select("<script>" +
            "SELECT i.*, c.name as category_name " + // 关键：联表查名称
            "FROM item i " +
            "LEFT JOIN category c ON i.category_id = c.id " +
            "WHERE i.status = 1 " +
            "<if test='categoryId != null'> AND i.category_id = #{categoryId} </if>" +
            "<if test='keyword != null'> AND (i.title LIKE CONCAT('%',#{keyword},'%') OR i.content LIKE CONCAT('%',#{keyword},'%')) </if>" +
            "ORDER BY i.create_time DESC" +
            "</script>")
    List<ItemVO> searchItemsWithCategory(@Param("categoryId") Integer categoryId, @Param("keyword") String keyword);
}
