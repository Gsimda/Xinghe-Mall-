package com.xinghe.mall.oms.service.admin;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.xinghe.mall.oms.model.entity.OmsOrder;
import com.xinghe.mall.oms.model.query.OrderPageQuery;
import com.xinghe.mall.oms.model.vo.OmsOrderPageVO;

/**
 * Admin-订单业务接口
 *
 * @since 2.3.0
 */
public interface OmsOrderService extends IService<OmsOrder> {
    /**
     * 订单分页列表
     *
     * @param queryParams {@link OrderPageQuery}
     * @return
     */
    IPage<OmsOrderPageVO> getOrderPage(OrderPageQuery queryParams);


}

