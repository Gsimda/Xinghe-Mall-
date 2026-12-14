package com.xinghe.system.api;

import com.xinghe.common.web.config.FeignDecoderConfig;
import com.xinghe.system.api.fallback.UserFeignFallbackClient;
import com.xinghe.system.dto.UserAuthInfo;
import com.xinghe.common.result.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(value = "xinghe-system", fallback = UserFeignFallbackClient.class, configuration = {FeignDecoderConfig.class})
public interface UserFeignClient {

    @GetMapping("/api/v1/users/{username}/authInfo")
    UserAuthInfo getUserAuthInfo(@PathVariable String username);
}
