-- MySQL dump 10.13  Distrib 8.0.46, for Linux (x86_64)
--
-- Host: localhost    Database: campus_share
-- ------------------------------------------------------
-- Server version	8.0.46

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `ai_chat`
--

DROP TABLE IF EXISTS `ai_chat`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `ai_chat` (
  `id` int NOT NULL AUTO_INCREMENT,
  `user_id` int NOT NULL,
  `question` text NOT NULL COMMENT '用户问题',
  `answer` text COMMENT 'AI回答',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='AI对话记录表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `ai_chat`
--

LOCK TABLES `ai_chat` WRITE;
/*!40000 ALTER TABLE `ai_chat` DISABLE KEYS */;
INSERT INTO `ai_chat` VALUES (1,2,'如何发布闲置物品？','您可以点击首页的发布物品按钮，填写物品标题、分类和详细描述，提交后等待管理员审核即可。','2026-05-09 09:28:37'),(2,3,'物品申领流程是什么？','浏览物品列表，点击感兴趣的物品查看详情，然后点击申请领取按钮，等待发布者同意后即可预约自提时间。','2026-05-09 09:28:37');
/*!40000 ALTER TABLE `ai_chat` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `apply`
--

DROP TABLE IF EXISTS `apply`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `apply` (
  `id` int NOT NULL AUTO_INCREMENT,
  `item_id` int NOT NULL COMMENT '物品ID',
  `user_id` int NOT NULL COMMENT '申领人ID',
  `status` int DEFAULT '0' COMMENT '0待处理 1已同意 2已完成',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `appoint_time` datetime DEFAULT NULL COMMENT '预约时间',
  PRIMARY KEY (`id`),
  KEY `idx_item_id` (`item_id`),
  KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='物品申领表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `apply`
--

LOCK TABLES `apply` WRITE;
/*!40000 ALTER TABLE `apply` DISABLE KEYS */;
INSERT INTO `apply` VALUES (1,1,3,1,'2026-05-09 09:28:37',NULL),(2,2,4,0,'2026-05-09 09:28:37',NULL),(3,4,2,2,'2026-05-09 09:28:37',NULL),(4,6,3,1,'2026-05-09 09:28:37',NULL),(6,4,1,1,'2026-05-10 13:45:41',NULL),(7,16,1,2,'2026-05-10 15:22:25',NULL),(9,17,1,3,'2026-05-10 16:24:55','2027-05-10 10:00:00');
/*!40000 ALTER TABLE `apply` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `appointment`
--

DROP TABLE IF EXISTS `appointment`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `appointment` (
  `id` int NOT NULL AUTO_INCREMENT,
  `item_id` int NOT NULL,
  `user_id` int NOT NULL,
  `appoint_time` datetime NOT NULL COMMENT '预约时间',
  `status` int DEFAULT '0' COMMENT '0待处理 1已完成',
  PRIMARY KEY (`id`),
  KEY `idx_item_id` (`item_id`),
  KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='自提预约表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `appointment`
--

LOCK TABLES `appointment` WRITE;
/*!40000 ALTER TABLE `appointment` DISABLE KEYS */;
INSERT INTO `appointment` VALUES (1,1,3,'2024-01-15 14:00:00',1),(2,2,4,'2024-01-16 10:00:00',0),(3,4,2,'2024-01-17 15:30:00',1),(4,17,1,'2027-05-10 10:00:00',0);
/*!40000 ALTER TABLE `appointment` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `category`
--

DROP TABLE IF EXISTS `category`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `category` (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(20) NOT NULL COMMENT '分类名称',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='物品分类表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `category`
--

LOCK TABLES `category` WRITE;
/*!40000 ALTER TABLE `category` DISABLE KEYS */;
INSERT INTO `category` VALUES (1,'书籍教材'),(2,'电子设备'),(3,'生活用品'),(4,'服装鞋帽'),(5,'运动器材'),(6,'学习用品'),(7,'其他物品');
/*!40000 ALTER TABLE `category` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `donate`
--

DROP TABLE IF EXISTS `donate`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `donate` (
  `id` int NOT NULL AUTO_INCREMENT,
  `user_id` int NOT NULL COMMENT '捐赠人ID',
  `title` varchar(50) NOT NULL COMMENT '捐赠物品',
  `content` text COMMENT '捐赠说明',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='公益捐赠表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `donate`
--

LOCK TABLES `donate` WRITE;
/*!40000 ALTER TABLE `donate` DISABLE KEYS */;
INSERT INTO `donate` VALUES (1,2,'旧衣物捐赠','整理了一批旧衣物，希望能帮助到有需要的同学','2026-05-09 09:28:37'),(2,3,'学习用品捐赠','多余的笔记本和文具，送给需要的同学','2026-05-09 09:28:37'),(3,4,'书籍捐赠','高中教材和参考书，适合大一新生','2026-05-09 09:28:37'),(4,1,'开水','开水','2026-05-10 17:46:32');
/*!40000 ALTER TABLE `donate` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `item`
--

DROP TABLE IF EXISTS `item`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `item` (
  `id` int NOT NULL AUTO_INCREMENT,
  `user_id` int NOT NULL COMMENT '发布人ID',
  `category_id` int NOT NULL COMMENT '分类ID',
  `title` varchar(50) NOT NULL COMMENT '物品标题',
  `content` text COMMENT '物品描述',
  `status` int DEFAULT '0' COMMENT '0待审核 1正常 2下架',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_category_id` (`category_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB AUTO_INCREMENT=18 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='闲置物品表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `item`
--

LOCK TABLES `item` WRITE;
/*!40000 ALTER TABLE `item` DISABLE KEYS */;
INSERT INTO `item` VALUES (1,2,1,'高等数学教材','九成新高等数学上下册，适合大一新生使用',1,'2026-05-09 09:28:37'),(2,2,2,'小米台灯','使用一年，功能完好，护眼台灯',1,'2026-05-09 09:28:37'),(3,3,1,'大学英语四级词汇书','全新未使用，适合备考四级',0,'2026-05-09 09:28:37'),(4,3,3,'电热水壶','九成新，1.5L容量，快速加热',1,'2026-05-09 09:28:37'),(5,4,4,'运动T恤','全新，尺码L，透气舒适',0,'2026-05-09 09:28:37'),(6,4,5,'羽毛球拍','使用两次，几乎全新，送羽毛球',1,'2026-05-09 09:28:37'),(7,2,6,'笔记本套装','精美笔记本5本，适合记笔记',1,'2026-05-09 09:28:37'),(8,3,2,'蓝牙耳机','使用半年，音质清晰，续航持久',0,'2026-05-09 09:28:37'),(9,6,6,'笔记本','上面记载了丰富的笔记',0,'2026-05-09 10:15:21'),(10,2,1,'????','??????????',2,'2026-05-09 10:18:50'),(12,6,6,'奇怪的日记','里面似乎记载了奇怪的符号',1,'2026-05-09 13:26:10'),(14,7,1,'离散数学','离散数学',2,'2026-05-10 10:43:28'),(15,6,1,'高数教材2','高数教材2',1,'2026-05-10 11:06:02'),(16,1,1,'百科全书','百科全书',2,'2026-05-10 15:21:57'),(17,1,7,'开水','开水',2,'2026-05-10 15:24:10');
/*!40000 ALTER TABLE `item` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `notice`
--

DROP TABLE IF EXISTS `notice`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `notice` (
  `id` int NOT NULL AUTO_INCREMENT,
  `title` varchar(50) NOT NULL,
  `content` text NOT NULL,
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='平台公告表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `notice`
--

LOCK TABLES `notice` WRITE;
/*!40000 ALTER TABLE `notice` DISABLE KEYS */;
INSERT INTO `notice` VALUES (1,'平台上线公告','欢迎使用校园闲置物品公益流转平台，我们致力于打造绿色校园，促进物品循环利用。平台面向全校师生，提供闲置物品互换、公益捐赠、低价流转服务，涵盖书籍教材、生活好物、数码配件、文体器材等品类。秉持环保公益初心，减少资源浪费，搭建便捷、安全、暖心的校内闲置共享桥梁，共建节约友好的文明校园。','2026-05-09 09:28:37'),(2,'物品发布须知','请各位同学在发布物品时，确保物品描述真实准确，禁止发布违禁品和商业广告。','2026-05-09 09:28:37'),(3,'公益捐赠倡议','鼓励大家将闲置物品捐赠给有需要的同学，共同营造互助友爱的校园氛围。','2026-05-09 09:28:37'),(4,'校园闲置物品公益流转平台合规使用须知','# 【重要公告】校园闲置物品公益流转平台合规使用须知\n为规范平台运营，保障全体用户合法权益，维护校园公益流转秩序，本平台严格遵循《中华人民共和国民法典》《网络安全法》《个人信息保护法》等相关法律法规，结合平台公益属性，现将核心使用规定公告如下，请全体用户严格遵守：\n1.  平台定位：本平台为非营利性校园公益服务平台，专注于校园闲置物品免费流转与公益捐赠，**严禁任何金钱交易、倒买倒卖等商业行为**，不提供支付功能、不收取任何服务费用。\n2.  用户注册：仅限本校在籍学生注册，需提供真实学号、姓名等信息完成实名认证，严禁使用虚假信息注册，禁止转让、出租、出借账号，自觉维护账号安全。\n3.  物品发布：需如实描述物品状态、来源，上传真实图片，仅可发布书籍教材、电子设备等合规闲置物品；严禁发布管制物品、侵权假冒商品、盗版制品等法律法规禁止及平台限制的物品，严禁虚假描述、批量发布违规内容。\n4.  流转规则：物品实行免费申领、线下自提模式，申领需遵循诚信原则，避免资源浪费；捐赠物品需保证来源合法，捐赠后所有权转移至平台，平台有权合理分配。\n5.  合规责任：用户需严格遵守法律法规及平台各项规定，不得发布违规、违法内容，不得泄露他人个人信息；若违反规定，平台将根据违规程度采取提醒、下架物品、冻结账号、永久封禁等措施，情节严重的，将上报学校相关部门，依法追究法律责任。\n6.  个人信息保护：平台将严格保护用户个人信息，遵循合法、正当、必要原则收集和使用信息，不泄露、不滥用、不向第三方非法共享用户信息，切实保障用户信息安全。\n请全体用户自觉遵守以上规定，共同维护安全、合规、有序的公益流转环境，携手减少校园资源浪费，践行绿色环保理念。如有疑问或违规举报，可通过平台反馈渠道联系管理员。\n\n特此公告。\n\n校园闲置物品公益流转平台运营团队\n2026年5月10日','2026-05-10 10:50:32'),(5,'校园闲置物品公益流转平台 使用须知','# 校园闲置物品公益流转平台 使用须知\n欢迎使用校园闲置物品公益流转平台！本平台为**校园非营利免费公益流转平台**，无任何金钱交易、倒卖买卖行为，为保障大家正常使用、有序流转，请认真阅读并遵守以下平台须知：\n1. **物品审核时效**\n用户发布闲置物品、公益捐赠物品后，平台将进行AI初审+管理员人工复核，**审核周期为1-3个工作日**，审核通过后方可在平台公开展示；审核驳回会标注原因，可修改后重新提交。\n2. **物品发布规范**\n发布物品需如实填写标题、详情描述、真实实拍图片，不得隐瞒物品破损、故障等问题；禁止发布违禁品、危险品、食品、贴身衣物、盗版资源及一切违反法律法规的物品。\n3. **物品申领与自提规则**\n平台所有物品**完全免费申领**，不允许私下议价、交易转账；申领成功后请按时预约线下自提，无故恶意申领、多次弃领，平台将限制申领权限。\n4. **平台公益规则**\n本平台仅做校园闲置资源信息撮合，不参与物品线下交接与质量担保；物品流转均为同学间公益互助，请文明沟通、诚信履约。\n5. **账号使用须知**\n仅限本校在籍学生实名注册使用，一人一号，禁止转借、共用账号；请妥善保管账号密码，若账号异常请及时联系管理员处理。\n6. **内容与言论规范**\n平台聊天、物品描述、留言内容均会进行违规检测，禁止发布广告、辱骂、敏感言论、交易导流等违规内容，一经发现立即下架内容并做账号限制处理。\n7. **AI功能使用说明**\n平台提供AI文案润色、违规内容检测、智能咨询问答功能，仅作辅助参考；最终发布内容、物品信息仍由用户本人承担合规责任。\n8. **违规处理说明**\n凡违反平台规则、法律法规的行为，平台有权做**物品下架、限制发布、冻结账号、永久封禁**等处理，情节严重者上报学校相关部门。','2026-05-10 10:50:57');
/*!40000 ALTER TABLE `notice` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user`
--

DROP TABLE IF EXISTS `user`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user` (
  `id` int NOT NULL AUTO_INCREMENT,
  `username` varchar(20) NOT NULL COMMENT '用户名',
  `password` varchar(32) NOT NULL COMMENT '密码',
  `phone` varchar(11) DEFAULT NULL COMMENT '手机号',
  `status` int DEFAULT '1' COMMENT '状态 1正常 0禁用',
  `user_type` int DEFAULT '0' COMMENT '用户类型 0普通用户 1管理员',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='用户表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user`
--

LOCK TABLES `user` WRITE;
/*!40000 ALTER TABLE `user` DISABLE KEYS */;
INSERT INTO `user` VALUES (1,'admin','admin','13800138000',1,1,'2026-05-09 09:28:37'),(2,'zhangsan','123456','13800138001',1,0,'2026-05-09 09:28:37'),(3,'lisi','123456','13800138002',1,0,'2026-05-09 09:28:37'),(4,'wangwu','123456','13800138003',1,0,'2026-05-09 09:28:37'),(5,'zhaoliu','123456','13800138004',1,0,'2026-05-09 09:28:37'),(6,'tee','te','',1,0,'2026-05-09 09:59:05'),(7,'teee','te','',1,0,'2026-05-10 10:34:27');
/*!40000 ALTER TABLE `user` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-05-10 18:12:04
