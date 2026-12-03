package com.liuqinyan.blog.services.serviceImpl;
import com.liuqinyan.blog.mapper.pageVisitedMapper;
import com.liuqinyan.blog.pojo.pageVisited;
import com.liuqinyan.blog.pojo.pageVisitedChart;
import com.liuqinyan.blog.services.service.pageVisitedService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class pageVisitedServiceImpl implements pageVisitedService
{
    @Autowired
    pageVisitedMapper mapper;

    @Override
    public List<pageVisited> getAllPageVisited()
    {
        return mapper.getAllPageVisited();
    }

    @Override
    public void updateVisitedByPage(String page)
    {
        mapper.updateVisitedByPage(page);
    }

    @Override
    public List<pageVisitedChart> getAllPageVisitedChart()
    {
        return mapper.getAllPageVisitedChart();
    }
}
