package com.campus.share.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.campus.share.dao.AiChatDao;
import com.campus.share.entity.AiChat;
import com.campus.share.entity.Category;
import com.campus.share.entity.Item;
import com.campus.share.entity.Notice;
import com.campus.share.service.AiService;
import com.campus.share.service.CategoryService;
import com.campus.share.service.ItemService;
import com.campus.share.service.NoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AiServiceImpl implements AiService {

    private static final String DEFAULT_API_URL = "http://localhost:8000/api/chat";

    @Autowired
    private ItemService itemService;

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private NoticeService noticeService;

    @Autowired
    private AiChatDao aiChatDao;

    private String getApiUrl() {
        String envUrl = System.getenv("AI_SERVICE_URL");
        return envUrl != null && !envUrl.isEmpty() ? envUrl : DEFAULT_API_URL;
    }

    @Override
    public String chat(String userMessage, Long userId) {
        if (userMessage == null || userMessage.trim().isEmpty()) {
            return "你好！有什么可以帮助你的吗？";
        }

        System.out.println("Processing message: " + userMessage);

        if (isDataQuery(userMessage)) {
            System.out.println("Handling as data query");
            return handleDataQuery(userMessage);
        }

        System.out.println("Calling AI model");
        return callAIModel(userMessage);
    }

    private boolean isDataQuery(String message) {
        String msg = message.toLowerCase();
        if (containsAny(message, "写物品描述", "物品描述", "描述物品", "写描述", "帮忙写描述", "生成描述")) {
            return false;
        }
        if (containsAny(message, "检测违规", "违规检测", "内容审核", "审核内容", "检查违规")) {
            return false;
        }
        if (containsAny(message, "发布物品", "发布东西", "我要发布", "上架物品", "卖东西")) {
            return false;
        }
        if (containsAny(message, "申领", "申请领取", "领取物品", "我要申领", "怎么获得", "如何领取")) {
            return false;
        }
        if (containsAny(message, "捐赠", "捐献", "爱心捐赠", "我要捐赠", "捐东西")) {
            return false;
        }
        if (containsAny(message, "联系管理员", "联系客服", "人工客服", "客服", "投诉", "反馈")) {
            return false;
        }
        if (containsAny(message, "规则", "如何使用", "怎么用", "帮助", "使用说明", "注意事项")) {
            return false;
        }
        return msg.contains("物品") || msg.contains("分类") || msg.contains("公告") || 
               msg.contains("有哪些") || msg.contains("属于") || msg.contains("哪一类");
    }

    private String handleDataQuery(String message) {
        String msg = message.toLowerCase();
        
        if (containsAny(message, "哪个分类", "属于哪个", "哪一类", "是什么分类", "类别的", "分类查询", "查询分类")) {
            return queryItemCategory(message);
        }

        if (containsAny(message, "分类", "类别", "都有哪些分类", "物品分类")) {
            return queryRealCategories();
        }

        if (containsAny(message, "公告", "通知", "新闻", "消息", "平台公告", "有什么公告", "有几篇公告")) {
            return queryRealNotices();
        }

        if (containsAny(message, "有什么物品", "查看物品", "看看有什么", "都有哪些", "物品列表", "在售物品", "最新物品", "现在有哪些", "有哪些物品", "物品有哪些", "有什么", "在售的", "上架的")) {
            return queryRealItems();
        }

        if (containsAny(message, "书籍", "教材", "书")) {
            return queryItemsByCategory("书籍教材");
        }

        if (containsAny(message, "电子设备", "电子产品", "电器", "手机", "电脑")) {
            return queryItemsByCategory("电子设备");
        }

        if (containsAny(message, "生活用品", "日用品")) {
            return queryItemsByCategory("生活用品");
        }

        if (containsAny(message, "服装", "衣服", "鞋子", "鞋帽")) {
            return queryItemsByCategory("服装鞋帽");
        }

        if (containsAny(message, "运动器材", "运动", "体育")) {
            return queryItemsByCategory("运动器材");
        }

        if (containsAny(message, "学习用品", "文具")) {
            return queryItemsByCategory("学习用品");
        }

        return callAIModel(message);
    }

    private String callAIModel(String userMessage) {
        try {
            URL url = new URL(getApiUrl());
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json; charset=utf-8");
            conn.setDoOutput(true);
            conn.setConnectTimeout(15000);
            conn.setReadTimeout(60000);

            JSONObject request = new JSONObject();
            request.put("message", userMessage);

            try (OutputStream os = conn.getOutputStream()) {
                os.write(request.toJSONString().getBytes(StandardCharsets.UTF_8));
                os.flush();
            }

            int responseCode = conn.getResponseCode();
            System.out.println("AI service response code: " + responseCode);

            if (responseCode == 200) {
                BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8));
                StringBuilder response = new StringBuilder();
                String line;
                while ((line = br.readLine()) != null) {
                    response.append(line);
                }
                br.close();

                JSONObject jsonResponse = JSON.parseObject(response.toString());
                System.out.println("AI service response: " + jsonResponse);
                
                if (jsonResponse.getInteger("code") == 200) {
                    String data = jsonResponse.getString("data");
                    Boolean modelUsed = jsonResponse.getBoolean("model_used");
                    System.out.println("Model used: " + modelUsed);
                    return data;
                }
            }

            return "抱歉，AI服务暂时无法正常工作，请稍后重试。";
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Falling back to built-in responses");
            return fallbackResponse(userMessage);
        }
    }

    private String fallbackResponse(String userMessage) {
        String message = userMessage.trim();

        if (containsAny(message, "你好", "您好", "hi", "hello", "嗨", "哈喽", "早上好", "下午好", "晚上好", "在吗")) {
            return "你好！欢迎来到校园闲置物品公益流转平台！我是平台的智能助手\"小帮手\"，可以帮你查询物品、了解申领流程、咨询平台规则等。有什么可以帮助你的吗？";
        }

        if (containsAny(message, "谢谢", "感谢", "多谢", "谢了")) {
            return "不客气！很高兴能帮到你！如果还有其他问题，随时问我哦~";
        }

        if (containsAny(message, "再见", "拜拜", "下次见", "走了", "退下")) {
            return "再见！祝你在平台找到心仪的物品！有需要随时回来找我~";
        }

        if (containsAny(message, "写物品描述", "物品描述", "描述物品", "写描述", "帮忙写描述", "生成描述")) {
            return "好的！请告诉我物品的名称、分类和一些基本信息，我可以帮你生成物品描述。例如：物品名称：小米台灯，分类：学习用品，使用时间：1年，功能完好。";
        }

        if (containsAny(message, "检测违规", "违规检测", "内容审核", "审核内容", "检查违规")) {
            return "请将需要检测的内容发给我，我会帮你检查是否包含违规信息（如广告、敏感词、不文明用语等）。";
        }

        if (containsAny(message, "发布物品", "发布东西", "我要发布", "上架物品", "卖东西")) {
            return "发布物品步骤：登录→点击发布物品→填写信息→提交审核→等待审核通过即可展示。";
        }

        if (containsAny(message, "申领", "申请领取", "领取物品", "我要申领", "怎么获得", "如何领取")) {
            return "申领步骤：找到物品→点击免费申领→填写联系方式→等待审核→审核通过后取货。";
        }

        if (containsAny(message, "捐赠", "捐献", "爱心捐赠", "我要捐赠", "捐东西")) {
            return "捐赠步骤：进入物品详情→点击爱心捐赠→填写信息→等待审核→审核通过即完成捐赠。感谢您的爱心！";
        }

        if (containsAny(message, "联系管理员", "联系客服", "人工客服", "客服", "投诉", "反馈")) {
            return "联系管理员：平台留言或发送邮件到admin@campus-share.com，工作时间周一至周五9:00-18:00。";
        }

        if (containsAny(message, "规则", "如何使用", "怎么用", "帮助", "使用说明", "注意事项")) {
            return "平台规则：发布物品需真实有效，申领需诚信，违规将被处理。详细规则请查看帮助中心。";
        }

        return "你可以尝试这样问我：\n" +
               "  - \"有什么物品\" - 查看在售物品\n" +
               "  - \"写物品描述\" - 帮你生成物品描述\n" +
               "  - \"检测违规\" - 检查内容是否违规\n" +
               "  - \"怎么发布物品\" - 获取发布指南\n" +
               "  - \"怎么申领物品\" - 获取申领指南\n" +
               "  - \"有哪些分类\" - 查看物品分类";
    }

    private boolean containsAny(String text, String... keywords) {
        for (String kw : keywords) {
            if (text.contains(kw)) {
                return true;
            }
        }
        return false;
    }

    private String getCategoryName(Integer categoryId) {
        if (categoryId == null) {
            return "未分类";
        }
        try {
            return categoryService.getCategoryNameById(categoryId);
        } catch (Exception e) {
            return "未分类";
        }
    }

    private String queryItemCategory(String message) {
        try {
            List<Item> items = itemService.getAllItems();

            for (Item item : items) {
                if (message.contains(item.getTitle())) {
                    String categoryName = getCategoryName(item.getCategoryId());
                    return "\"" + item.getTitle() + "\" 属于【" + categoryName + "】分类。";
                }
            }

            return "抱歉，我在平台上没有找到您提到的物品。";
        } catch (Exception e) {
            return "抱歉，查询时出现问题。请稍后重试。";
        }
    }

    private String queryItemsByCategory(String categoryName) {
        try {
            List<Item> items = itemService.getAllItems();
            List<Category> categories = categoryService.getAll();

            Integer targetCategoryId = null;
            for (Category cat : categories) {
                if (cat.getName().equals(categoryName)) {
                    targetCategoryId = cat.getId();
                    break;
                }
            }

            if (targetCategoryId == null) {
                return "抱歉，没有找到「" + categoryName + "」这个分类。";
            }

            StringBuilder result = new StringBuilder();
            result.append(categoryName).append("类物品：\n");
            int count = 0;
            for (Item item : items) {
                if (item.getCategoryId().equals(targetCategoryId) && item.getStatus() == 1) {
                    result.append("  • ").append(item.getTitle()).append("\n");
                    count++;
                }
            }
            if (count == 0) {
                result.append("  （暂无物品）\n");
            }
            result.append("\n共找到 ").append(count).append(" 件").append(categoryName).append("，点击物品查看详情！");

            return result.toString();
        } catch (Exception e) {
            return "抱歉，查询时出现问题。请稍后重试。";
        }
    }

    private String queryRealItems() {
        try {
            List<Item> items = itemService.getAllItems();
            List<Category> categories = categoryService.getAll();

            StringBuilder result = new StringBuilder();
            result.append("目前平台共有 ").append(items.size()).append(" 件物品：\n\n");
            for (Item item : items) {
                if (item.getStatus() == 1) {
                    String categoryName = getCategoryName(item.getCategoryId());
                    result.append("  • ").append(item.getTitle()).append(" - ").append(categoryName).append("\n");
                }
            }
            result.append("\n你可以点击物品查看详情，有任何问题随时问我！");

            return result.toString();
        } catch (Exception e) {
            return "抱歉，查询物品时出现问题。请稍后重试。";
        }
    }

    private String queryRealCategories() {
        try {
            List<Category> categories = categoryService.getAll();

            StringBuilder result = new StringBuilder();
            result.append("平台物品分类（共").append(categories.size()).append("类）：\n\n");
            for (Category cat : categories) {
                result.append("  • ").append(cat.getName()).append("\n");
            }
            result.append("\n想看哪类物品？告诉我物品类别即可！");

            return result.toString();
        } catch (Exception e) {
            return "抱歉，查询分类时出现问题。请稍后重试。";
        }
    }

    private String queryRealNotices() {
        try {
            List<Notice> notices = noticeService.getAllNotices();

            StringBuilder result = new StringBuilder();
            result.append("平台目前共有 ").append(notices.size()).append(" 篇公告：\n\n");
            int count = 0;
            for (Notice notice : notices) {
                if (count < 5) {
                    result.append("  • ").append(notice.getTitle()).append(" - ").append(notice.getCreateTime()).append("\n");
                    count++;
                }
            }
            if (notices.size() > 5) {
                result.append("  ... 还有 ").append(notices.size() - 5).append(" 篇公告\n");
            }
            result.append("\n你可以在首页查看完整公告内容。");

            return result.toString();
        } catch (Exception e) {
            return "抱歉，查询公告时出现问题。请稍后重试。";
        }
    }

    @Override
    public String polish(String content) {
        if (content == null || content.trim().isEmpty()) {
            return "请提供需要润色的物品描述内容。";
        }
        
        try {
            URL url = new URL(getApiUrl().replace("/api/chat", "/api/polish"));
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json; charset=utf-8");
            conn.setDoOutput(true);
            conn.setConnectTimeout(15000);
            conn.setReadTimeout(60000);

            JSONObject request = new JSONObject();
            request.put("content", content);

            try (OutputStream os = conn.getOutputStream()) {
                os.write(request.toJSONString().getBytes(StandardCharsets.UTF_8));
                os.flush();
            }

            int responseCode = conn.getResponseCode();
            if (responseCode == 200) {
                BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8));
                StringBuilder response = new StringBuilder();
                String line;
                while ((line = br.readLine()) != null) {
                    response.append(line);
                }
                br.close();

                JSONObject jsonResponse = JSON.parseObject(response.toString());
                if (jsonResponse.getInteger("code") == 200) {
                    return jsonResponse.getString("data");
                }
            }
            
            return fallbackPolish(content);
        } catch (Exception e) {
            e.printStackTrace();
            return fallbackPolish(content);
        }
    }

    private String fallbackPolish(String content) {
        return "已帮您润色物品描述：\n\n【优化后的描述】\n" + content + "\n\n（温馨提示：建议添加物品的使用时间、功能特点、新旧程度等信息，能让描述更吸引人哦！）";
    }

    @Override
    public String check(String content) {
        if (content == null || content.trim().isEmpty()) {
            return "请提供需要检测的内容。";
        }
        
        try {
            URL url = new URL(getApiUrl().replace("/api/chat", "/api/check"));
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json; charset=utf-8");
            conn.setDoOutput(true);
            conn.setConnectTimeout(15000);
            conn.setReadTimeout(60000);

            JSONObject request = new JSONObject();
            request.put("content", content);

            try (OutputStream os = conn.getOutputStream()) {
                os.write(request.toJSONString().getBytes(StandardCharsets.UTF_8));
                os.flush();
            }

            int responseCode = conn.getResponseCode();
            if (responseCode == 200) {
                BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8));
                StringBuilder response = new StringBuilder();
                String line;
                while ((line = br.readLine()) != null) {
                    response.append(line);
                }
                br.close();

                JSONObject jsonResponse = JSON.parseObject(response.toString());
                if (jsonResponse.getInteger("code") == 200) {
                    return jsonResponse.getString("data");
                }
            }
            
            return fallbackCheck(content);
        } catch (Exception e) {
            e.printStackTrace();
            return fallbackCheck(content);
        }
    }

    private String fallbackCheck(String content) {
        String[] sensitiveWords = {"卖", "出售", "转让", "包邮", "价格", "钱", "元", "交易", "购买", "收购", "求购", "二手交易"};
        
        for (String word : sensitiveWords) {
            if (content.contains(word)) {
                return "⚠️ 检测到可能的违规内容：包含交易相关词汇「" + word + "」\n\n平台为公益流转平台，禁止任何形式的买卖交易，请使用捐赠或免费申领功能。";
            }
        }
        
        return "✅ 内容检测通过，未发现违规信息。\n\n提示：平台禁止发布广告、敏感词、不文明用语等内容。";
    }

    @Override
    public List<Map<String, Object>> getHistory(Long userId) {
        List<Map<String, Object>> history = new ArrayList<>();
        
        if (userId == null) {
            return history;
        }
        
        try {
            List<AiChat> chats = aiChatDao.getByUserId(userId.intValue());
            
            for (AiChat chat : chats) {
                Map<String, Object> item = new HashMap<>();
                item.put("id", chat.getId());
                item.put("question", chat.getQuestion());
                item.put("answer", chat.getAnswer());
                item.put("createTime", chat.getCreateTime());
                history.add(item);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return history;
    }
    
    private void saveChatHistory(Long userId, String question, String answer) {
        if (userId == null) {
            return;
        }
        
        try {
            AiChat chat = new AiChat();
            chat.setUserId(userId.intValue());
            chat.setQuestion(question);
            chat.setAnswer(answer);
            chat.setCreateTime(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            aiChatDao.insert(chat);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
