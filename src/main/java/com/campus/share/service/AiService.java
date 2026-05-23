package com.campus.share.service;

import java.util.List;
import java.util.Map;

public interface AiService {
    String chat(String userMessage, Long userId);
    
    String polish(String content);
    
    String check(String content);
    
    List<Map<String, Object>> getHistory(Long userId);
}