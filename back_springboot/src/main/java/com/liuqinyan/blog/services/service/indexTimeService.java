package com.liuqinyan.blog.services.service;
import com.liuqinyan.blog.pojo.indexTime;

import java.util.List;

public interface indexTimeService
{
    List<indexTime> getAllIndexTime();
    void updateTimeById(indexTime time);
    void deleteTimeById(int id);
    List<indexTime> getTimeByText(String text);
    List<indexTime> getTimeByTime(String time);
    List<indexTime> getTimeByYear(String year);
    int addIndexTime(indexTime time);
}
