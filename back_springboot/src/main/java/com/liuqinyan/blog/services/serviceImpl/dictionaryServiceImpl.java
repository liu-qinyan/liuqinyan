package com.liuqinyan.blog.services.serviceImpl;

import com.liuqinyan.blog.mapper.dictionaryMapper;
import com.liuqinyan.blog.pojo.dictionary;
import com.liuqinyan.blog.services.service.dictionaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class dictionaryServiceImpl implements dictionaryService
{
    @Autowired
    dictionaryMapper mapper;

    @Override
    public List<dictionary> getDictElColorType()
    {
        return mapper.getDictElColorType();
    }
}
