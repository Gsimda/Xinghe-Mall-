package com.xinghe.mall.oms.service.app.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xinghe.mall.oms.mapper.OrderSettingMapper;
import com.xinghe.mall.oms.model.entity.OmsOrderSetting;
import com.xinghe.mall.oms.service.app.OrderSettingService;
import org.springframework.stereotype.Service;


@Service
public class OrderSettingServiceImpl extends ServiceImpl<OrderSettingMapper, OmsOrderSetting> implements OrderSettingService {

}
