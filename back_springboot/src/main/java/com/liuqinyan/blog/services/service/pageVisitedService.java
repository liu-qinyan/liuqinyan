package com.liuqinyan.blog.services.service;

import com.liuqinyan.blog.pojo.pageVisited;
import com.liuqinyan.blog.pojo.pageVisitedChart;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface pageVisitedService
{
    List<pageVisited> getAllPageVisited();
    void updateVisitedByPage(String page);
    List<pageVisitedChart> getAllPageVisitedChart();
}
