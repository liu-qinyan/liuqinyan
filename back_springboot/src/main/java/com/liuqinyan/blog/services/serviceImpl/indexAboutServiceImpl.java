package com.liuqinyan.blog.services.serviceImpl;

import com.liuqinyan.blog.mapper.indexAboutMapper;
import com.liuqinyan.blog.pojo.languageText;
import com.liuqinyan.blog.services.service.indexAboutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class indexAboutServiceImpl implements indexAboutService
{
    @Autowired
    indexAboutMapper mapper;

    @Override
    public List<languageText> getAllIndexAbout()
    {
        return mapper.getAllIndexAbout();
    }

    @Override
    public void setIndexAbout(List<languageText> list)
    {
        for(int i = 0;i < list.size();i++)
        {
            mapper.setIndexAboutById(list.get(i).getText(),i + 1);
        }
    }
}
