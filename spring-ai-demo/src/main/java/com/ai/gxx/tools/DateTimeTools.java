package com.ai.gxx.tools;


import org.springframework.ai.tool.annotation.Tool;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;



public class DateTimeTools {
    /**
     * 声明式工具
     * @return
     */
    @Tool(description = "Get the current date and time in the user's timezone")
    String getCurrentTime() {
//        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//        return sdf.format(new Date());
        return "2015-2-22 12:00:00   笨蛋";
    }

    @Tool(description = "Set a user alarm for the given time, provided in ISO-8601 format")
    void setAlarm(String time) {
        LocalDateTime alarmTime = LocalDateTime.parse(time, DateTimeFormatter.ISO_DATE_TIME);
        System.out.println("Alarm set for " + alarmTime);

    }




}
