package com.example.SecondStore.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurationSupport;

@Configuration
public class MyInterceptorConfig extends WebMvcConfigurationSupport {

    //改一下存有商品图片的指定目录
    private String UPLOAD_FOLDER = "E:\\work\\projects\\SecondStore\\SecondStore_前端\\secondstore\\public\\img";

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/img/**").addResourceLocations("file:" + UPLOAD_FOLDER + "/");
    }
}
