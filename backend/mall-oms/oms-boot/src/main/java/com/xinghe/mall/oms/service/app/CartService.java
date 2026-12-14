package com.xinghe.mall.oms.service.app;

import com.xinghe.mall.oms.model.dto.CartItemDto;

import java.util.List;

/**
 * 购物车业务接口
 *
 * @date 2022/11/13
 */
public interface CartService {

    List<CartItemDto> listCartItems(Long memberId);

    boolean deleteCart();

    boolean addCartItem(Long skuId);

    boolean updateCartItem(CartItemDto cartItem);

    boolean removeCartItem(Long skuId);

    boolean removeCheckedItem();

    boolean checkAll(boolean checked);

}
