package com.ai.gxx.controller;

import com.ai.gxx.tools.DateTimeTools;
import com.ai.gxx.tools.WeatherTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.ai.tool.definition.ToolDefinition;
import org.springframework.ai.tool.method.MethodToolCallback;
import org.springframework.ai.tool.support.ToolDefinitions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.ReflectionUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.lang.reflect.Method;

@RestController
@RequestMapping("/chat")
public class ChatClientController {

    public ChatClient chatClient;


    public ChatClientController(ChatClient.Builder builder) {
        this.chatClient = builder
                .defaultTools(new DateTimeTools())
                .build();
    }

    @Autowired
    public ChatClientController(ChatClient.Builder builder, ToolCallback weatherTool) {
        this.chatClient = builder
                .defaultTools(weatherTool)
                .build();
    }



    @RequestMapping("/call")
    public String call(String prompt){

        return chatClient.prompt()
                .user(prompt)
//                .tools(new DateTimeTools())
//                .toolCallbacks(toolCallback)
                .call()
                .content();
    }


    @RequestMapping("/call2")
    public String call2(String prompt){
        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }

}