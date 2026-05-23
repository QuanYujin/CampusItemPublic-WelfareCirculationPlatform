
> 创作不易，顺手点个 Star 支持下吧～

###### 平台预览

![输入图片说明](src/main/resources/static/images/%E9%A2%84%E8%A7%881.png)
![输入图片说明](src/main/resources/static/images/%E9%A2%84%E8%A7%882.png)
![输入图片说明](src/main/resources/static/images/%E9%A2%84%E8%A7%883.png)

# 校园闲置物品公益流转平台

## 项目结构

```
campus-share/
├── pom.xml                                 # Maven配置文件
├── sql/
│   └── campus_share.sql                    # 数据库建表和模拟数据
└── src/main/
    ├── java/com/campus/share/
    │   ├── CampusShareApplication.java     # Spring Boot启动类
    │   ├── common/
    │   │   └── Result.java                 # 统一返回结果类
    │   ├── controller/
    │   │   ├── AdminController.java        # 管理员控制器
    │   │   ├── NoticeController.java       # 公告控制器
    │   │   ├── ItemController.java         # 物品控制器
    │   │   └── PageController.java         # 页面控制器
    │   ├── dao/                            # 数据访问层
    │   │   ├── UserDao.java
    │   │   ├── ItemDao.java
    │   │   ├── CategoryDao.java
    │   │   ├── ApplyDao.java
    │   │   ├── DonateDao.java
    │   │   ├── AppointmentDao.java
    │   │   ├── NoticeDao.java
    │   │   └── AiChatDao.java
    │   ├── dto/                            # 数据传输对象
    │   │   ├── UserDto.java
    │   │   ├── ItemDto.java
    │   │   ├── ApplyDto.java
    │   │   ├── AiChatDto.java
    │   │   ├── DonateDto.java
    │   │   └── CategoryDto.java
    │   ├── entity/                         # 实体类
    │   │   ├── User.java
    │   │   ├── Item.java
    │   │   ├── Category.java
    │   │   ├── Apply.java
    │   │   ├── Donate.java
    │   │   ├── Appointment.java
    │   │   ├── Notice.java
    │   │   └── AiChat.java
    │   └── service/                        # 业务逻辑层
    │       ├── AdminService.java
    │       ├── NoticeService.java
    │       ├── ItemService.java
    │       └── impl/
    │           ├── AdminServiceImpl.java
    │           ├── NoticeServiceImpl.java
    │           └── ItemServiceImpl.java
    └── resources/
        ├── application.yml                 # 应用配置
        └── templates/
            └── admin.html                  # 管理员后台页面
```

## 技术栈

- **后端框架**: Spring Boot 2.7.14
- **ORM框架**: MyBatis-Plus 3.5.3.1
- **数据库**: MySQL 8.0
- **前端**: HTML + CSS + JavaScript (原生)
- **模板引擎**: Thymeleaf

###### 平台架构
![输入图片说明](src/main/resources/static/images/%E6%9E%B6%E6%9E%841.png)
![输入图片说明](src/main/resources/static/images/%E6%9E%B6%E6%9E%842.png)
## 快速开始

> 使用时请自行在CACG\src\main\resources\models\ai_service.py填写AI的API_key等信息
>
> 在项目根目录下docker-compose up --build启动即可

### 1. 数据库配置

1. 创建数据库：
```sql
CREATE DATABASE campus_share DEFAULT CHARACTER SET utf8mb4;
```

2. 执行SQL文件：
```bash
mysql -u root -p campus_share < sql/campus_share.sql
```

### 2. 修改配置文件

编辑 `src/main/resources/application.yml`，修改数据库连接信息：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/campus_share?useUnicode=true&characterEncoding=utf-8&useSSL=false&serverTimezone=Asia/Shanghai
    username: root
    password: 你的数据库密码
```

### 3. 运行项目

```bash
mvn spring-boot:run
```

### 4. 访问系统

- 管理员后台: http://localhost:8080/admin.html

## 管理员功能模块

### 1. 用户管理
- 查看所有学生账号
- 搜索用户（用户名/手机号）
- 启用/禁用用户账号

### 2. 物品审核
- 查看所有物品列表
- 按状态筛选物品（待审核/已通过/已下架）
- 审核物品（通过/驳回）
- 下架违规物品

### 3. 分类管理
- 查看所有物品分类
- 新增物品分类
- 修改物品分类
- 删除物品分类

### 4. 公告管理
- 查看所有平台公告
- 发布新公告
- 修改公告内容
- 删除公告

### 5. 数据统计
- 注册用户数统计
- 物品总数统计
- 待审核物品数量
- 申领记录统计
- 捐赠记录统计

## API接口文档

### 管理员接口

| 接口 | 方法 | 说明 |
|------|------|------|
| /api/admin/userList | GET | 获取所有用户列表 |
| /api/admin/checkItem | POST | 审核物品 |
| /api/admin/forbidItem | POST | 下架物品 |
| /api/admin/data | GET | 获取平台数据统计 |
| /api/admin/addCategory | POST | 新增分类 |
| /api/admin/updateCategory | POST | 修改分类 |
| /api/admin/deleteCategory | POST | 删除分类 |
| /api/admin/categoryList | GET | 获取所有分类 |

### 公告接口

| 接口 | 方法 | 说明 |
|------|------|------|
| /api/notice/add | POST | 发布公告 |
| /api/notice/update | POST | 修改公告 |
| /api/notice/delete | POST | 删除公告 |
| /api/notice/list | GET | 获取所有公告 |
| /api/notice/detail | GET | 获取公告详情 |

### 物品接口

| 接口 | 方法 | 说明 |
|------|------|------|
| /api/item/list | GET | 获取所有物品 |
| /api/item/detail | GET | 获取物品详情 |
| /api/item/add | POST | 发布物品 |
| /api/item/update | POST | 修改物品 |
| /api/item/delete | POST | 删除物品 |

## 默认账号

- **管理员账号**: admin
- **密码**: admin (MD5加密)

## 数据库表说明

1. **user** - 用户表
2. **category** - 物品分类表
3. **item** - 闲置物品表
4. **apply** - 物品申领表
5. **donate** - 公益捐赠表
6. **appointment** - 自提预约表
7. **notice** - 平台公告表
8. **ai_chat** - AI对话记录表

## 开发说明

### 状态码说明

**用户状态 (status)**:
- 1: 正常
- 0: 禁用

**物品状态 (status)**:
- 0: 待审核
- 1: 已通过
- 2: 已下架

**申领状态 (status)**:
- 0: 待处理
- 1: 已同意
- 2: 已完成

**预约状态 (status)**:
- 0: 待处理
- 1: 已完成

## 注意事项

1. 项目使用MyBatis-Plus简化数据库操作，无需编写XML映射文件
2. 所有接口返回统一格式：`{code: 200, message: "成功", data: {}}`
3. 前端页面使用原生JavaScript实现，无需额外框架
4. 建议使用JDK 1.8或以上版本
