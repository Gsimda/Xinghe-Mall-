package com.xinghe.mall.oms.model.dto;

import com.xinghe.mall.oms.model.entity.OmsOrder;
import com.xinghe.mall.oms.model.entity.OmsOrderItem;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@Accessors(chain = true)
public class OrderDTO {

    private OmsOrder order;

    private List<OmsOrderItem> orderItems;

}
