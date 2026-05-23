-- 创建数据库
SET NAMES utf8mb4;
CREATE DATABASE IF NOT EXISTS campus_share DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE campus_share;

-- 1. 用户表
DROP TABLE IF EXISTS user;
CREATE TABLE user (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(20) NOT NULL COMMENT '用户名',
    password VARCHAR(32) NOT NULL COMMENT '密码',
    phone VARCHAR(11) COMMENT '手机号',
    status INT DEFAULT 1 COMMENT '状态 1正常 0禁用',
    user_type INT DEFAULT 0 COMMENT '用户类型 0普通用户 1管理员',
    create_time DATETIME DEFAULT NOW(),
    UNIQUE KEY uk_username (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 2. 物品分类表
DROP TABLE IF EXISTS category;
CREATE TABLE category (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(20) NOT NULL COMMENT '分类名称'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='物品分类表';

-- 3. 闲置物品表
DROP TABLE IF EXISTS item;
CREATE TABLE item (
    id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL COMMENT '发布人ID',
    category_id INT NOT NULL COMMENT '分类ID',
    title VARCHAR(50) NOT NULL COMMENT '物品标题',
    content TEXT COMMENT '物品描述',
    status INT DEFAULT 0 COMMENT '0待审核 1正常 2下架',
    create_time DATETIME DEFAULT NOW(),
    KEY idx_user_id (user_id),
    KEY idx_category_id (category_id),
    KEY idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='闲置物品表';

-- 4. 物品申领表
DROP TABLE IF EXISTS apply;
CREATE TABLE apply (
    id INT PRIMARY KEY AUTO_INCREMENT,
    item_id INT NOT NULL COMMENT '物品ID',
    user_id INT NOT NULL COMMENT '申领人ID',
    status INT DEFAULT 0 COMMENT '0待处理 1已同意 2已完成',
    create_time DATETIME DEFAULT NOW(),
    KEY idx_item_id (item_id),
    KEY idx_user_id (user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='物品申领表';

-- 5. 公益捐赠表
DROP TABLE IF EXISTS donate;
CREATE TABLE donate (
    id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL COMMENT '捐赠人ID',
    title VARCHAR(50) NOT NULL COMMENT '捐赠物品',
    content TEXT COMMENT '捐赠说明',
    create_time DATETIME DEFAULT NOW(),
    KEY idx_user_id (user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='公益捐赠表';

-- 6. 自提预约表
DROP TABLE IF EXISTS appointment;
CREATE TABLE appointment (
    id INT PRIMARY KEY AUTO_INCREMENT,
    item_id INT NOT NULL,
    user_id INT NOT NULL,
    appoint_time DATETIME NOT NULL COMMENT '预约时间',
    status INT DEFAULT 0 COMMENT '0待处理 1已完成',
    KEY idx_item_id (item_id),
    KEY idx_user_id (user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='自提预约表';

-- 7. 平台公告表
DROP TABLE IF EXISTS notice;
CREATE TABLE notice (
    id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(50) NOT NULL,
    content TEXT NOT NULL,
    create_time DATETIME DEFAULT NOW()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='平台公告表';

-- 8. AI对话记录表
DROP TABLE IF EXISTS ai_chat;
CREATE TABLE ai_chat (
    id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL,
    question TEXT NOT NULL COMMENT '用户问题',
    answer TEXT COMMENT 'AI回答',
    create_time DATETIME DEFAULT NOW(),
    KEY idx_user_id (user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='AI对话记录表';

-- 插入模拟数据

-- 插入用户数据
INSERT INTO user (username, password, phone, status, user_type) VALUES
('admin', 'admin', '13800138000', 1, 1),
('zhangsan', '123456', '13800138001', 1, 0),
('lisi', '123456', '13800138002', 1, 0),
('wangwu', '123456', '13800138003', 1, 0),
('zhaoliu', '123456', '13800138004', 0, 0);

-- 插入分类数据
INSERT INTO category (name) VALUES
('书籍教材'),
('电子设备'),
('生活用品'),
('服装鞋帽'),
('运动器材'),
('学习用品');

-- 插入物品数据
INSERT INTO item (user_id, category_id, title, content, status) VALUES
(2, 1, '高等数学教材', '九成新高等数学上下册，适合大一新生使用', 1),
(2, 2, '小米台灯', '使用一年，功能完好，护眼台灯', 1),
(3, 1, '大学英语四级词汇书', '全新未使用，适合备考四级', 0),
(3, 3, '电热水壶', '九成新，1.5L容量，快速加热', 1),
(4, 4, '运动T恤', '全新，尺码L，透气舒适', 0),
(4, 5, '羽毛球拍', '使用两次，几乎全新，送羽毛球', 1),
(2, 6, '笔记本套装', '精美笔记本5本，适合记笔记', 1),
(3, 2, '蓝牙耳机', '使用半年，音质清晰，续航持久', 0);

-- 插入申领数据
INSERT INTO apply (item_id, user_id, status) VALUES
(1, 3, 1),
(2, 4, 0),
(4, 2, 2),
(6, 3, 1);

-- 插入捐赠数据
INSERT INTO donate (user_id, title, content) VALUES
(2, '旧衣物捐赠', '整理了一批旧衣物，希望能帮助到有需要的同学'),
(3, '学习用品捐赠', '多余的笔记本和文具，送给需要的同学'),
(4, '书籍捐赠', '高中教材和参考书，适合大一新生');

-- 插入预约数据
INSERT INTO appointment (item_id, user_id, appoint_time, status) VALUES
(1, 3, '2024-01-15 14:00:00', 1),
(2, 4, '2024-01-16 10:00:00', 0),
(4, 2, '2024-01-17 15:30:00', 1);

-- 插入公告数据
INSERT INTO notice (title, content) VALUES
('平台上线公告', '欢迎使用校园闲置物品公益流转平台，我们致力于打造绿色校园，促进物品循环利用。'),
('物品发布须知', '请各位同学在发布物品时，确保物品描述真实准确，禁止发布违禁品和商业广告。'),
('公益捐赠倡议', '鼓励大家将闲置物品捐赠给有需要的同学，共同营造互助友爱的校园氛围。');

-- 插入AI对话记录
INSERT INTO ai_chat (user_id, question, answer) VALUES
(2, '如何发布闲置物品？', '您可以点击首页的发布物品按钮，填写物品标题、分类和详细描述，提交后等待管理员审核即可。'),
(3, '物品申领流程是什么？', '浏览物品列表，点击感兴趣的物品查看详情，然后点击申请领取按钮，等待发布者同意后即可预约自提时间。');
