package com.campus.share.interceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class LoginInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String requestURI = request.getRequestURI();

        if (isPublicPage(requestURI)) {
            return true;
        }

        Object userId = request.getSession().getAttribute("userId");
        
        if (userId == null) {
            response.sendRedirect("/login.html");
            return false;
        }
        
        if (isAdminPage(requestURI)) {
            Object userType = request.getSession().getAttribute("userType");
            // 只有 userType 明确为 1 才能访问管理员页面
            if (userType == null || !"1".equals(String.valueOf(userType))) {
                response.sendRedirect("/index.html");
                return false;
            }
        }
        
        return true;
    }

    private boolean isPublicPage(String uri) {
        return uri.equals("/login.html") ||
               uri.equals("/register.html") ||
               uri.equals("/index.html") ||
               uri.equals("/") ||
               uri.startsWith("/api/user/login") ||
               uri.startsWith("/api/user/register") ||
               uri.startsWith("/api/category") ||
               uri.startsWith("/api/item/list") ||
               uri.startsWith("/api/item/get") ||
               uri.startsWith("/api/item/get-with-apply") ||
               uri.startsWith("/api/item/search") ||
               uri.startsWith("/api/notice") ||
               uri.startsWith("/css/") ||
               uri.startsWith("/js/") ||
               uri.startsWith("/images/") ||
               uri.endsWith(".css") ||
               uri.endsWith(".js") ||
               uri.endsWith(".png") ||
               uri.endsWith(".jpg") ||
               uri.endsWith(".jpeg") ||
               uri.endsWith(".gif");
    }

    private boolean isAdminPage(String uri) {
        return uri.equals("/admin.html") ||
               uri.startsWith("/api/admin/");
    }
}