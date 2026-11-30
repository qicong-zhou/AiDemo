package org.example.aidemo.service;

import org.example.aidemo.entity.Memo;
import org.example.aidemo.entity.TagCount;

import java.util.List;

public interface MemoService {

    List<Memo> getAll();
    Memo getOne(Integer id);
    void add(Memo memo);
    void update(Integer id,Memo memo);
    void delete(Integer id);
    List<Memo>searchByTag(String keyword);
    List<TagCount>getCount();
    List<Memo>findByPage(Integer page,Integer size);
}
