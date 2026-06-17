package com.lcy.ai.controller;

import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.image.ImageResponse;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.openai.OpenAiImageModel;
import org.springframework.ai.openai.OpenAiImageOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("qianfan")
public class QianFanController {
    @Autowired
    private OpenAiChatModel openAiChatModel;

    @Autowired
    private OpenAiImageModel openaiImageModel;

    @GetMapping("/chat")
    public String generate(String message) {
        return openAiChatModel.call(message);
    }

    @GetMapping("/image")
    public String image(@RequestParam(defaultValue = "A light cream colored mini golden doodle") String message) {
        ImageResponse imageResponse = openaiImageModel.call(
                new ImagePrompt(message,
                        OpenAiImageOptions.builder()
                                .N(1)
                                .responseFormat("url")
                                .height(1024)
                                .width(1024)
                                .build())
        );
        return imageResponse.getResult().getOutput().getUrl();
    }
}
