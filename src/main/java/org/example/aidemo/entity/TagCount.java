package org.example.aidemo.entity;

public class TagCount {
    private String tag;
    private  Integer count;

    public TagCount(String tag, Integer count) {
        this.tag = tag;
        this.count = count;
    }

    public String getTag() {
        return tag;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }
}
