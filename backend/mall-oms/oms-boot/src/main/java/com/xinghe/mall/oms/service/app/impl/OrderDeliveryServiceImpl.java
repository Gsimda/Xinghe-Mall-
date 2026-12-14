package com.xinghe.mall.oms.service.app.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xinghe.mall.oms.mapper.OrderDeliveryMapper;
import com.xinghe.mall.oms.model.entity.OmsOrderDelivery;
import com.xinghe.mall.oms.service.app.OrderDeliveryService;
import org.springframework.stereotype.Service;

@Service("orderDeliveryService")
public class OrderDeliveryServiceImpl extends ServiceImpl<OrderDeliveryMapper, OmsOrderDelivery> implements OrderDeliveryService {

}
