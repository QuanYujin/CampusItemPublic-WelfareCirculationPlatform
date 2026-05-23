package com.campus.share.config;

import com.campus.share.interceptor.LoginInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Autowired
    private LoginInterceptor loginInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(loginInterceptor)
                .addPathPatterns("/**")
                .excludePathPatterns(
                        "/login.html",
                        "/register.html",
                        "/index.html",
                        "/api/user/login",
                        "/api/user/register",
                        "/api/category/**",
                        "/api/item/list",
                        "/api/item/get",
                        "/api/item/search",
                        "/api/item/admin/**",
                        "/api/item/pending",
                        "/api/apply/admin/**",
                        "/api/admin/**",
                        "/api/notice/**",
                        "/api/ai/**",
                        "/css/**",
                        "/js/**",
                        "/images/**",
                        "/**.png",
                        "/**.jpg"
                );
    }
}