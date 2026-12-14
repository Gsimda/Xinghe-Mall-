package com.xinghe.mall.pms.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xinghe.common.web.model.Option;
import com.xinghe.mall.pms.model.entity.PmsCategory;
import com.xinghe.mall.pms.model.vo.CategoryVO;

import java.util.List;


/**
 * 商品分类
 *
 */
public interface CategoryService extends IService<PmsCategory> {


    /**
     * 分类列表（树形）
     *
     * @param parentId
     * @return
     */
    List<CategoryVO> getCategoryList(Long parentId);

    /**
     * 分类列表（级联）
     * @return
     */
    List<Option> getCategoryOptions();


    /**
     *
     * 保存（新增/修改）分类
     *
     *
     * @param category
     * @return
     */
    Long saveCategory(PmsCategory category);

}
