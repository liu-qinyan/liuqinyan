package com.liuqinyan.blog.services.serviceImpl;

import com.liuqinyan.blog.mapper.manageMenuMapper;
import com.liuqinyan.blog.pojo.manageMenuList;
import com.liuqinyan.blog.services.service.manageMenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class manageMenuServiceImpl implements manageMenuService
{
    @Autowired
    manageMenuMapper mapper;

    @Override
    public List<manageMenuList> getAllManageMenu()
    {
        return mapper.getAllManageMenu();
    }
}
