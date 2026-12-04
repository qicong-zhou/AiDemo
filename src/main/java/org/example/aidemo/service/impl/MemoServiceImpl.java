package org.example.aidemo.service.impl;

import org.example.aidemo.common.MemoNotFoundException;
import org.example.aidemo.entity.Memo;
import org.example.aidemo.entity.TagCount;
import org.example.aidemo.mapper.MemoMapper;
import org.example.aidemo.service.MemoService;
import org.example.aidemo.utils.AiUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemoServiceImpl implements MemoService {
    @Autowired
    private MemoMapper memoMapper;
    @Autowired
    private AiUtils aiUtils;

    @Override
    public List<Memo> getAll() {
        return memoMapper.findAll();
    }

    @Override
    public Memo getOne(Integer id) {
        Memo memo = memoMapper.findOne(id);
        if (memo == null) {
            throw new MemoNotFoundException("备忘录不存在：" + id);
        }
        return memo;
    }

    @Override
    public void add(Memo memo) {
        String autoTag = aiUtils.aiGetTag(memo.getTitle(),memo.getContent());
        memo.setTag(autoTag);
        memoMapper.insertOne(memo);
    }

    @Override
    public void update(Integer id,Memo memo){
        Memo old = memoMapper.findOne(id);
        if (old == null) {
            throw new MemoNotFoundException("备忘录不存在：" + id);
        }

        memo.setId(id);
        String autoTag = aiUtils.aiGetTag(memo.getTitle(),memo.getContent());
        if (autoTag == null || autoTag.isBlank()) {
            memo.setTag(old.getTag());
        } else {
            memo.setTag(autoTag);
        }

        int rows = memoMapper.updateOne(memo);
        if (rows == 0) {
            throw new MemoNotFoundException("备忘录不存在：" + id);
        }
    }

    @Override
    public void delete(Integer id) {
        int rows = memoMapper.deleteOne(id);
        if (rows == 0) {
            throw new MemoNotFoundException("备忘录不存在：" + id);
        }
    }

    @Override
    public List<Memo> searchByTag(String keyword) {
        return memoMapper.findByTag(keyword);
    }

    @Override
    public List<TagCount> getCount() {
        return memoMapper.countTags();
    }

    @Override
    public List<Memo> findByPage(Integer page, Integer size) {
        if (page == null || page < 1) {
            page = 1;
        }
        if (size == null || size < 1) {
            size = 20;
        }
        if (size > 100) {
            size = 100;
        }

        int offset = (page - 1) * size;
        return memoMapper.findByPage(offset, size);
    }
}
