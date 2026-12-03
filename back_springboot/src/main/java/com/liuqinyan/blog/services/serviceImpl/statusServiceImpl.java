package com.liuqinyan.blog.services.serviceImpl;

import com.liuqinyan.blog.mapper.statusMapper;
import com.liuqinyan.blog.pojo.status;
import com.liuqinyan.blog.services.service.statusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class statusServiceImpl implements statusService
{
    @Autowired
    statusMapper mapper;

    @Override
    public List<status> getAllStatus()
    {
        return mapper.getAllStatus();
    }
}
