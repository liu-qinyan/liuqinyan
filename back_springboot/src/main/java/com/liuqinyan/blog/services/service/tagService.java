package com.liuqinyan.blog.services.service;

import com.liuqinyan.blog.pojo.tag;

import java.util.List;

public interface tagService
{
    List<tag> getTagByUid(int uid);
    void deleteTagById(int id);
    void addTagById(tag tag);
}
