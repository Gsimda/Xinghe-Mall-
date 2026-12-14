package com.xinghe.mall.oms.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xinghe.mall.oms.model.entity.OmsOrderPay;
import org.apache.ibatis.annotations.Mapper;

/**
 * 支付信息表
 *
 * @date 2020-12-30 22:31:10
 */
@Mapper
public interface OrderPayMapper extends BaseMapper<OmsOrderPay> {

}
