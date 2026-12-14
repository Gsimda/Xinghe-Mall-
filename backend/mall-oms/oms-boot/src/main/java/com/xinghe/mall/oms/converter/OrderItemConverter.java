
package com.xinghe.mall.oms.converter;

import com.xinghe.mall.oms.model.entity.OmsOrderItem;
import com.xinghe.mall.oms.model.form.OrderSubmitForm;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

import java.util.List;


/**
 * 订单商品明细对象转化器
 *
 * @since 2.0.0
 */
@Mapper(componentModel = "spring")
public interface OrderItemConverter {

    @Mappings({
            @Mapping(target = "totalAmount", expression = "java(item.getPrice() * item.getQuantity())"),
    })
    OmsOrderItem item2Entity(OrderSubmitForm.OrderItem item);

    List<OmsOrderItem> item2Entity(List<OrderSubmitForm.OrderItem> list);

}