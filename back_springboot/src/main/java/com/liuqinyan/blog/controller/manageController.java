package com.liuqinyan.blog.controller;

import com.liuqinyan.blog.pojo.manageIndexData;
import com.liuqinyan.blog.pojo.manageMenuList;
import com.liuqinyan.blog.pojo.pageVisitedChart;
import com.liuqinyan.blog.services.service.indexTimeService;
import com.liuqinyan.blog.services.service.manageMenuService;
import com.liuqinyan.blog.services.service.pageVisitedService;
import com.liuqinyan.blog.services.service.userService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/api/manage")//此Controller中所有api前缀路径为/api
public class manageController
{
    @Autowired
    pageVisitedService pageVisitedService;
    @Autowired
    userService userService;
    @Autowired
    indexTimeService indexTimeService;
    @Autowired
    manageMenuService manageMenuService;

    @GetMapping("/getManageIndexData")
    public manageIndexData getManageIndexData()
    {
        List<pageVisitedChart> pvc = pageVisitedService.getAllPageVisitedChart();
        int visits = pvc.get(0).getValue();
        pvc.remove(0);
        int pages = 0;
        for(int i = 0;i < pvc.size();i++)
        {
            pages += pvc.get(i).getValue();
        }
        int users = userService.getUserCount();
        int days = 0;
        try
        {
            DateFormat dft = new SimpleDateFormat("yyyy-MM-dd");
            Date start = dft.parse("2023-06-12");
            Long startTime = start.getTime();
            Long endTime = System.currentTimeMillis();
            Long num = endTime - startTime;
            days = (int)(num/24/60/60/1000);
        }catch(ParseException e) {e.printStackTrace();}
        return new manageIndexData(visits,users,days,pages,pvc);
    }

    @GetMapping("/getAllManageMenu")
    public List<manageMenuList> getAllManageMenu()
    {
        return manageMenuService.getAllManageMenu();
    }
}
