package com.ai.gxx.controller;


import com.ai.gxx.tools.DateTimeTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.model.tool.ToolCallingChatOptions;
import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ai.gxx.tools.DateTimeTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/chatByModel")
public class ChatModelController {

    private final ChatModel chatModel;

    @Autowired
    private ToolCallback weatherTool;

    public ChatModelController(ChatModel chatModel) {
        this.chatModel = chatModel;
    }


    @RequestMapping("/call")
    public String call(String prompt){
        return chatModel.call(prompt);
    }


    @RequestMapping("/callByTool")
    public String callByTool(String message){

//        ToolCallback[] dataTimesTools = ToolCallbacks.from(new DateTimeTools());
//        ChatOptions chatOptions = ToolCallingChatOptions
//                .builder()
//                .toolCallbacks(dataTimesTools)
//                .build();

        ChatOptions chatOptions = ToolCallingChatOptions
        .builder()
        .toolCallbacks(weatherTool)
        .build();

        Prompt prompt = new Prompt(message, chatOptions);

        return chatModel.call(prompt).getResult().getOutput().getText();
    }

}