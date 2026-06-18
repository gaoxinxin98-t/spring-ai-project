package com.ai.gxx.config;

import com.ai.gxx.tools.WeatherTools;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.ai.tool.method.MethodToolCallback;
import org.springframework.ai.tool.support.ToolDefinitions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Method;
@Configuration
public class ToolConfig {

    @Bean
    public ToolCallback weatherTool(){
        Method method = ReflectionUtils.findMethod(WeatherTools.class
                , "getCurrentWeatherByCityName", String.class);

        ToolCallback toolCallback = MethodToolCallback.builder()
                .toolDefinition(ToolDefinitions.builder(method)
                        .description("根据给定的城市名称, 获取当前城市的天⽓")
                        .build())
                .toolMethod(method)
                .toolObject(new WeatherTools())
                .build();

        return toolCallback;
    }
}
