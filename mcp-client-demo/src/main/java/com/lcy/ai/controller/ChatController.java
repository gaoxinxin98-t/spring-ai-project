package com.lcy.ai.controller;

import com.alibaba.cloud.ai.dashscope.chat.DashScopeChatModel;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/mcp")
public class ChatController {
    ChatClient chatClient;

    public ChatController(DashScopeChatModel chatModel, ToolCallbackProvider callbackProvider) {
        this.chatClient = ChatClient.builder(chatModel)
                .defaultToolCallbacks(callbackProvider)
                .build();
    }

    @RequestMapping("/call")
    public String call(String msg) {
        return chatClient.prompt()
                .user(msg)
                .call()
                .content();
    }
}
