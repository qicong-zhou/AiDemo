package org.example.aidemo.service.impl;

import org.example.aidemo.common.MemoNotFoundException;
import org.example.aidemo.entity.Memo;
import org.example.aidemo.entity.TagCount;
import org.example.aidemo.mapper.MemoMapper;
import org.example.aidemo.service.MemoService;
import org.example.aidemo.utils.AiUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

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
        if (keyword == null || keyword.isBlank()) {
            return List.of();
        }

        String k = keyword.trim()
                .replace("\\", "\\\\")
                .replace("%", "\\%")
                .replace("_", "\\_");

        return memoMapper.findByTag(k);
    }

    @Override
    public List<TagCount> getCount() {
        Map<String,Integer> counter = new HashMap<>();
        for(String raw:memoMapper.countTags())
        {
            for(String s:raw.split(","))
            {
                String tag=s.trim();
                if(!tag.isEmpty())
                {
                    counter.merge(tag,1,Integer::sum);
                }
            }
        }
        List<TagCount>result = new ArrayList<>();
        for(Map.Entry<String,Integer>e:counter.entrySet())
        {
            result.add(new TagCount(e.getKey(),e.getValue()));
        }
        result.sort(new Comparator<TagCount>() {
            @Override
            public int compare(TagCount a,TagCount b)
            {
                return Integer.compare(b.getCount(), a.getCount());
            }

        });
        return result;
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

        long offset = (long) (page - 1) * size;
        if (offset > Integer.MAX_VALUE) {
            return List.of();
        }
        return memoMapper.findByPage((int) offset, size);
    }
}
