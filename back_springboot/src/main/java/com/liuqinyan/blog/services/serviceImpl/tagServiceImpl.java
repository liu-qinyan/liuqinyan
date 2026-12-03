package com.liuqinyan.blog.services.serviceImpl;

import com.liuqinyan.blog.mapper.tagMapper;
import com.liuqinyan.blog.pojo.tag;
import com.liuqinyan.blog.services.service.tagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class tagServiceImpl implements tagService
{
    @Autowired
    tagMapper mapper;

    @Override
    public List<tag> getTagByUid(int uid)
    {
        return mapper.getTagByUid(uid);
    }

    @Override
    public void deleteTagById(int id)
    {
        mapper.deleteTagById(id);
    }

    @Override
    public void addTagById(tag tag)
    {
        mapper.addTagById(tag);
    }
}
