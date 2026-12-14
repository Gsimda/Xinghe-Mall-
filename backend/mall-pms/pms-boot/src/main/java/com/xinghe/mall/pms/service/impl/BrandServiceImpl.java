package com.xinghe.mall.pms.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xinghe.mall.pms.mapper.PmsBrandMapper;
import com.xinghe.mall.pms.model.entity.PmsBrand;
import com.xinghe.mall.pms.service.BrandService;
import org.springframework.stereotype.Service;

@Service
public class BrandServiceImpl extends ServiceImpl<PmsBrandMapper, PmsBrand> implements BrandService {
}
