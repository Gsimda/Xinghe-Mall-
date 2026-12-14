package com.xinghe.mall.sms.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.xinghe.mall.sms.model.entity.SmsAdvert;
import com.xinghe.mall.sms.model.query.AdvertPageQuery;
import com.xinghe.mall.sms.model.vo.BannerVO;
import com.xinghe.mall.sms.model.vo.AdvertPageVO;

import java.util.List;

public interface SmsAdvertService extends IService<SmsAdvert> {

    /**
     * 广告分页列表
     *
     * @param queryParams
     * @return
     */
    Page<AdvertPageVO> getAdvertPage(AdvertPageQuery queryParams);

    List<BannerVO> getBannerList();
}
