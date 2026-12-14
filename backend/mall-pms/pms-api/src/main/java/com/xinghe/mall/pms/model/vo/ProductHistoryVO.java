package com.xinghe.mall.pms.model.vo;

import lombok.Data;

import java.io.Serializable;

/**
 * @since 2021-08-10 15:44
 */
@Data
public class ProductHistoryVO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;

    private String name;

    private String picUrl;
}
