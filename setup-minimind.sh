#!/bin/bash

echo "========================================"
echo "  MiniMind AI 模型部署脚本"
echo "========================================"
echo ""

echo "[1/3] 检查 Ollama 是否已安装..."
if ! command -v ollama &> /dev/null; then
    echo "  Ollama 未安装！"
    echo "  请先下载安装：https://ollama.com/download"
    echo "  下载完成后，运行此脚本重试"
    read -p "按 Enter 键退出..."
    exit 1
fi
echo "  ✓ Ollama 已安装 ($(ollama --version))"

echo ""
echo "[2/3] 检查 MiniMind 模型是否已下载..."
if ! ollama list | grep -q "minimind"; then
    echo "  正在下载 MiniMind 模型（约25MB）..."
    echo "  这可能需要几分钟时间，请耐心等待..."
    echo ""
    ollama pull minimind
    if [ $? -ne 0 ]; then
        echo "  ✗ 模型下载失败"
        read -p "按 Enter 键退出..."
        exit 1
    fi
    echo "  ✓ 模型下载完成"
else
    echo "  ✓ MiniMind 模型已存在"
fi

echo ""
echo "[3/3] 测试 Ollama 服务..."
if ! curl -s http://localhost:11434/api/tags > /dev/null 2>&1; then
    echo "  正在启动 Ollama 服务..."
    nohup ollama serve > /dev/null 2>&1 &
    sleep 3
fi

echo ""
echo "========================================"
echo "  部署完成！"
echo "========================================"
echo ""
echo "下一步："
echo "  1. 启动 MySQL：docker start campus-mysql"
echo "  2. 启动项目：mvn spring-boot:run"
echo "  3. 访问：http://localhost:8080/ai-chat.html"
echo ""
echo "测试AI对话："
echo '  curl http://localhost:11434/api/chat -d "{\"model\":\"minimind\",\"messages\":[{\"role\":\"user\",\"content\":\"你好\"}]}"'
echo ""
read -p "按 Enter 键退出..."