package com.campus.share.dto;

public class ItemWithApplyDto {
    private Integer id;
    private Integer userId;
    private String username;
    private Integer categoryId;
    private String categoryName;
    private String title;
    private String content;
    private Integer status;
    private String statusText;
    private String createTime;
    
    private Integer applied;
    private Integer applyStatus;
    private String applyStatusText;
    private String appointTime;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public Integer getCategoryId() { return categoryId; }
    public void setCategoryId(Integer categoryId) { this.categoryId = categoryId; }
    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }
    public String getStatusText() { return statusText; }
    public void setStatusText(String statusText) { this.statusText = statusText; }
    public String getCreateTime() { return createTime; }
    public void setCreateTime(String createTime) { this.createTime = createTime; }
    public Integer getApplied() { return applied; }
    public void setApplied(Integer applied) { this.applied = applied; }
    public Integer getApplyStatus() { return applyStatus; }
    public void setApplyStatus(Integer applyStatus) { this.applyStatus = applyStatus; }
    public String getApplyStatusText() { return applyStatusText; }
    public void setApplyStatusText(String applyStatusText) { this.applyStatusText = applyStatusText; }
    public String getAppointTime() { return appointTime; }
    public void setAppointTime(String appointTime) { this.appointTime = appointTime; }
}
