package com.xinghe.system.converter;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xinghe.system.model.bo.UserBO;
import com.xinghe.system.model.bo.UserFormBO;
import com.xinghe.system.model.bo.UserProfileBO;
import com.xinghe.system.model.entity.SysUser;
import com.xinghe.system.model.form.UserForm;
import com.xinghe.system.model.vo.UserImportVO;
import com.xinghe.system.model.vo.UserInfoVO;
import com.xinghe.system.model.vo.UserPageVO;
import com.xinghe.system.model.vo.UserProfileVO;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

/**
 * 用户对象转换器
 *
 * @since 2022/6/8
 */
@Mapper(componentModel = "spring")
public interface UserConverter {

    @Mappings({
            @Mapping(target = "genderLabel", expression = "java(com.xinghe.common.base.IBaseEnum.getLabelByValue(bo.getGender(), com.xinghe.common.enums.GenderEnum.class))")
    })
    UserPageVO bo2Vo(UserBO bo);

    Page<UserPageVO> bo2Vo(Page<UserBO> bo);

    UserForm bo2Form(UserFormBO bo);

    UserForm entity2Form(SysUser entity);

    @InheritInverseConfiguration(name = "entity2Form")
    SysUser form2Entity(UserForm entity);

    @Mappings({
            @Mapping(target = "userId", source = "id")
    })
    UserInfoVO entity2UserInfoVo(SysUser entity);

    SysUser importVo2Entity(UserImportVO vo);

    @Mappings({
            @Mapping(target = "genderLabel", expression = "java(com.xinghe.common.base.IBaseEnum.getLabelByValue(bo.getGender(), com.xinghe.common.enums.GenderEnum.class))")
    })
    UserProfileVO userProfileBo2Vo(UserProfileBO bo);
}
