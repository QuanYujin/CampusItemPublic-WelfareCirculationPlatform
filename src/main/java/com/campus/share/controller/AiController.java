package com.campus.share.controller;

import com.campus.share.common.Result;
import com.campus.share.service.AiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/ai")
public class AiController {

    @Autowired
    private AiService aiService;

    @PostMapping("/chat")
    public Map<String, Object> chat(@RequestBody Map<String, Object> request, HttpSession session) {
        Map<String, Object> result = new HashMap<>();

        try {
            String userMessage = (String) request.get("message");
            if (userMessage == null || userMessage.trim().isEmpty()) {
                userMessage = (String) request.get("question");
            }

            if (userMessage == null || userMessage.trim().isEmpty()) {
                result.put("success", false);
                result.put("answer", "消息不能为空");
                return result;
            }

            Long userId = getUserIdFromSession(session);
            Object userIdFromRequest = request.get("userId");
            if (userIdFromRequest != null) {
                try {
                    userId = Long.parseLong(userIdFromRequest.toString());
                } catch (Exception e) {
                }
            }

            String response = aiService.chat(userMessage, userId);

            result.put("success", true);
            result.put("answer", response);

        } catch (Exception e) {
            e.printStackTrace();
            result.put("success", false);
            result.put("answer", "抱歉，AI服务暂时出现问题，请稍后重试。");
        }

        return result;
    }

    @PostMapping("/polish")
    public Result<String> polish(@RequestBody Map<String, Object> request) {
        String content = (String) request.get("content");
        String result = aiService.polish(content);
        return Result.success(result);
    }

    @PostMapping("/check")
    public Result<String> check(@RequestBody Map<String, Object> request) {
        String content = (String) request.get("content");
        String result = aiService.check(content);
        return Result.success(result);
    }

    @GetMapping("/history")
    public Result<List<Map<String, Object>>> getHistory(HttpSession session, @RequestParam(required = false) Long userId) {
        Long uid = userId;
        if (uid == null) {
            uid = getUserIdFromSession(session);
        }
        List<Map<String, Object>> history = aiService.getHistory(uid);
        return Result.success(history);
    }

    private Long getUserIdFromSession(HttpSession session) {
        try {
            Object userIdObj = session.getAttribute("userId");
            if (userIdObj != null) {
                if (userIdObj instanceof Long) {
                    return (Long) userIdObj;
                } else if (userIdObj instanceof Integer) {
                    return ((Integer) userIdObj).longValue();
                } else if (userIdObj instanceof String) {
                    return Long.parseLong((String) userIdObj);
                }
            }

            Object userIdFromStorage = session.getAttribute("userIdStr");
            if (userIdFromStorage != null) {
                return Long.parseLong(userIdFromStorage.toString());
            }
        } catch (Exception e) {
        }
        return null;
    }
}