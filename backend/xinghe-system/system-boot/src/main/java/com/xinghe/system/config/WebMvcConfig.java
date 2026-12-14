package com.xinghe.system.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Paths;

/**
 * 本地存储静态资源映射配置
 *
 * <p>将 /uploads/** 映射到本地磁盘目录，用于本地文件上传后的访问。</p>
 */
@Configuration
@ConditionalOnProperty(value = "oss.type", havingValue = "local")
public class WebMvcConfig implements WebMvcConfigurer {

    @Value("${oss.local.path}")
    private String localPath;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String location = Paths.get(localPath).toUri().toString();
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations(location);
    }
}
