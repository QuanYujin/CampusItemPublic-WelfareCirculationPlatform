from fastapi import FastAPI, HTTPException, Request
from pydantic import BaseModel
import torch
import os
import json
import requests

app = FastAPI(title="Campus Share AI Service", version="1.0")

# 智谱AI配置
API_KEY = "3b27b287dc7b47f19a29eacb8475644a.2kbbctn5cEV2t3Q1"
API_URL = "https://open.bigmodel.cn/api/paas/v4/chat/completions"
MODEL_NAME = "glm-4.7-flash"

SYSTEM_PROMPT = """你是校园闲置物品公益流转平台的智能助手"小帮手"。请根据用户的问题，结合提供的信息，用友好的语言回复。

平台物品分类：书籍教材、电子设备、生活用品、服装鞋帽、运动器材、学习用品
物品状态：待审核、在售、已下架

常见问题：
1. 如何发布物品：登录后点击发布物品，填写信息提交审核
2. 如何申领物品：找到物品点击免费申领，等待审核
3. 物品审核需要多久：一般24小时内审核完成
4. 如何联系管理员：平台留言或邮件联系

请保持回答简洁，不超过100字，使用友好的语气。
"""

def call_glm_api(user_message):
    headers = {
        "Content-Type": "application/json",
        "Authorization": f"Bearer {API_KEY}"
    }
    
    data = {
        "model": MODEL_NAME,
        "messages": [
            {
                "role": "system",
                "content": SYSTEM_PROMPT
            },
            {
                "role": "user",
                "content": user_message
            }
        ],
        "temperature": 0.6,
        "stream": False
    }
    
    try:
        response = requests.post(API_URL, headers=headers, json=data, timeout=30)
        response.raise_for_status()
        
        result = response.json()
        if "choices" in result and len(result["choices"]) > 0:
            return result["choices"][0]["message"]["content"]
        
        return None
    except Exception as e:
        print(f"GLM API error: {e}")
        return None

def generate_fallback_response(intent, user_message):
    INTENT_KEYWORDS = {
        "greeting": ["你好", "您好", "hi", "hello", "嗨", "哈喽", "早上好", "下午好", "晚上好", "在吗"],
        "thanks": ["谢谢", "感谢", "多谢", "谢了"],
        "goodbye": ["再见", "拜拜", "下次见", "走了", "退下"],
        "write_description": ["写物品描述", "物品描述", "描述物品", "写描述", "帮忙写"],
        "detect_violation": ["检测违规", "违规检测", "内容审核", "审核内容", "检查违规"],
        "publish_item": ["发布物品", "发布东西", "我要发布", "上架物品"],
        "apply_item": ["申领", "申请领取", "领取物品", "我要申领"],
        "donate_item": ["捐赠", "捐献", "爱心捐赠", "我要捐赠"],
        "contact_admin": ["联系管理员", "联系客服", "人工客服", "客服"],
        "platform_rules": ["规则", "如何使用", "怎么用", "帮助", "使用说明"],
    }
    
    message = user_message.lower().strip()
    intent = "other"
    
    for intent_name, keywords in INTENT_KEYWORDS.items():
        if any(kw in message for kw in keywords):
            intent = intent_name
            break
    
    if intent == "greeting":
        return "你好！欢迎来到校园闲置物品公益流转平台！我是小帮手，可以帮你查询物品、了解申领流程等。有什么需要帮助的吗？"
    
    if intent == "thanks":
        return "不客气！很高兴能帮到你！有问题随时问我哦~"
    
    if intent == "goodbye":
        return "再见！祝你在平台找到心仪的物品！有需要随时回来~"
    
    if intent == "write_description":
        return "好的！请告诉我物品的名称、分类和一些基本信息，我可以帮你生成物品描述。例如：物品名称：小米台灯，分类：学习用品，使用时间：1年，功能完好。"
    
    if intent == "detect_violation":
        return "请将需要检测的内容发给我，我会帮你检查是否包含违规信息（如广告、敏感词、不文明用语等）。"
    
    if intent == "publish_item":
        return "发布物品步骤：登录→点击发布物品→填写信息→提交审核→等待审核通过即可展示。"
    
    if intent == "apply_item":
        return "申领步骤：找到物品→点击免费申领→填写联系方式→等待审核→审核通过后取货。"
    
    if intent == "donate_item":
        return "捐赠步骤：进入物品详情→点击爱心捐赠→填写信息→等待审核→审核通过即完成捐赠。感谢您的爱心！"
    
    if intent == "contact_admin":
        return "联系管理员：平台留言或发送邮件到admin@campus-share.com，工作时间周一至周五9:00-18:00。"
    
    if intent == "platform_rules":
        return "平台规则：发布物品需真实有效，申领需诚信，违规将被处理。详细规则请查看帮助中心。"
    
    return "你可以尝试这样问我：\n" + \
           "  - \"有什么物品\" - 查看在售物品\n" + \
           "  - \"写物品描述\" - 帮你生成物品描述\n" + \
           "  - \"检测违规\" - 检查内容是否违规\n" + \
           "  - \"怎么发布物品\" - 获取发布指南\n" + \
           "  - \"怎么申领物品\" - 获取申领指南\n" + \
           "  - \"有哪些分类\" - 查看物品分类"

from fastapi.responses import JSONResponse

@app.post("/api/chat")
async def chat(request: Request):
    try:
        body = await request.body()
        print(f"Raw body bytes: {body}")
        body_str = body.decode('utf-8')
        print(f"Decoded body: {body_str}")
        data = json.loads(body_str)
        message = data.get('message', '')
        print(f"Extracted message: {message}")
        
        # 先尝试调用GLM API
        model_response = call_glm_api(message)
        
        if model_response and len(model_response.strip()) > 5:
            print(f"Generated response with GLM API: {model_response}")
            return JSONResponse(
                content={"code": 200, "message": "success", "data": model_response, "intent": "api_call", "model_used": True},
                media_type="application/json; charset=utf-8"
            )
        else:
            # Fallback到硬编码响应
            response = generate_fallback_response("other", message)
            print(f"Used fallback response: {response}")
            return JSONResponse(
                content={"code": 200, "message": "success", "data": response, "intent": "fallback", "model_used": False},
                media_type="application/json; charset=utf-8"
            )
    except Exception as e:
        print(f"Error: {e}")
        # 出错时使用fallback响应
        data = await request.body()
        try:
            body_str = data.decode('utf-8')
            data_json = json.loads(body_str)
            message = data_json.get('message', '')
        except:
            message = ''
        
        response = generate_fallback_response("other", message)
        return JSONResponse(
            content={"code": 200, "message": "success", "data": response, "intent": "fallback", "model_used": False},
            media_type="application/json; charset=utf-8"
        )

@app.get("/api/health")
async def health():
    return {"status": "running", "api_key_configured": API_KEY is not None}

if __name__ == "__main__":
    import uvicorn
    uvicorn.run(app, host="0.0.0.0", port=8000)
