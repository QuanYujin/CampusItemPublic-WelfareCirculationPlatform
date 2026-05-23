package com.campus.share.vo;

import com.campus.share.entity.Item;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class ItemVO extends Item {
    private String categoryName;
}
