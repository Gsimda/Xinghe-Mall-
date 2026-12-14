package com.xinghe.mall.sms.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xinghe.mall.sms.model.entity.SmsCoupon;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xinghe.mall.sms.model.query.CouponPageQuery;
import com.xinghe.mall.sms.model.vo.CouponPageVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


@Mapper
public interface SmsCouponMapper extends BaseMapper<SmsCoupon> {

    List<SmsCoupon> getCouponPage(Page<CouponPageVO> page, CouponPageQuery queryParams);
}




