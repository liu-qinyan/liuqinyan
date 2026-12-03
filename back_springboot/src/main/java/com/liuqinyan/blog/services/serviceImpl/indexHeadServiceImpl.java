package com.liuqinyan.blog.services.serviceImpl;

import com.liuqinyan.blog.mapper.indexHeadMapper;
import com.liuqinyan.blog.pojo.languageText;
import com.liuqinyan.blog.services.service.indexHeadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class indexHeadServiceImpl implements indexHeadService
{
    @Autowired
    indexHeadMapper mapper;

    @Override
    public List<languageText> getAllIndexHead()
    {
        List<languageText> list = mapper.getAllIndexHead();
        for(int i = 0;i < list.size();i++)
        {
            list.get(i).setText(list.get(i).getText().replace("\\n","\n"));
        }
        return list;
    }

    @Override
    public List<languageText> getAllIndexHeadTitle()
    {
        return mapper.getAllIndexHeadTitle();
    }

    @Override
    public void setIndexHead(List<languageText> list)
    {
        for(int i = 0;i < list.size();i++)
        {
            mapper.setIndexHeadById(list.get(i).getText(),i + 1);
        }
    }

    @Override
    public void setIndexHeadTitle(List<languageText> list)
    {
        for(int i = 0;i < list.size();i++)
        {
            mapper.setIndexHeadTitleById(list.get(i).getText(),i + 1);
        }
    }
}
