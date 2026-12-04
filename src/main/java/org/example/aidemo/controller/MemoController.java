package org.example.aidemo.controller;

import org.example.aidemo.common.ApiResponse;
import org.example.aidemo.entity.Memo;
import org.example.aidemo.entity.TagCount;
import org.example.aidemo.service.MemoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/memos")
public class MemoController {

    @Autowired
    MemoService memoService;

    @GetMapping
    public ApiResponse<List<Memo>> getAll() {
        return ApiResponse.ok(memoService.getAll());
    }

    @GetMapping("/{id}")
    public ApiResponse<Memo> getOne(@PathVariable Integer id) {
        return ApiResponse.ok(memoService.getOne(id));
    }

    @PostMapping
    public ApiResponse<Void> add(@Valid @RequestBody Memo memo) {
        memoService.add(memo);
        return ApiResponse.ok();
    }

    @PutMapping("/{id}")
    public ApiResponse<Void> update(@PathVariable Integer id, @Valid @RequestBody Memo memo) {
        memoService.update(id, memo);
        return ApiResponse.ok();
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Integer id) {
        memoService.delete(id);
        return ApiResponse.ok();
    }

    @GetMapping("/search")
    public ApiResponse<List<Memo>> searchByTag(@RequestParam("keyword") String keyword) {
        return ApiResponse.ok(memoService.searchByTag(keyword));
    }

    @GetMapping("/tags")
    public ApiResponse<List<TagCount>> getCount() {
        return ApiResponse.ok(memoService.getCount());
    }

    @GetMapping("/page")
    public ApiResponse<List<Memo>> getByPage(@RequestParam(value = "page", defaultValue = "1") Integer page,
                                             @RequestParam(value = "size", defaultValue = "20") Integer size) {
        return ApiResponse.ok(memoService.findByPage(page, size));
    }
}
