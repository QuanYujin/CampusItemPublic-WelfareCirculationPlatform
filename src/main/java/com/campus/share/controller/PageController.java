package com.campus.share.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/admin.html")
    public String adminPage() {
        return "admin";
    }

    @GetMapping("/index.html")
    public String indexPage() {
        return "index";
    }

    @GetMapping("/login.html")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/register.html")
    public String registerPage() {
        return "register";
    }

    @GetMapping("/item-detail.html")
    public String itemDetailPage() {
        return "item-detail";
    }

    @GetMapping("/publish-item.html")
    public String publishItemPage() {
        return "publish-item";
    }

    @GetMapping("/user-center.html")
    public String userCenterPage() {
        return "user-center";
    }

    @GetMapping("/ai-chat.html")
    public String aiChatPage() {
        return "ai-chat";
    }
}