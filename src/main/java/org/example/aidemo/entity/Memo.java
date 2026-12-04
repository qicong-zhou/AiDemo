package org.example.aidemo.entity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public class Memo {
    private Integer id;

    @NotBlank(message = "标题不能为空")
    @Size(max = 100, message = "标题不能超过 100 字")
    private String title;

    @Size(max = 2000, message = "内容不能超过 2000 字")
    private String content;
    private String tag;
    private LocalDateTime create_time;
    private  LocalDateTime update_time;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getTag() {
        return tag;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }

    public LocalDateTime getCreateTime() {
        return create_time;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.create_time = createTime;
    }

    public LocalDateTime getUpdateTime() {
        return update_time;
    }

    public void setUpdateTime(LocalDateTime updateTime) {
        this.update_time = updateTime;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
