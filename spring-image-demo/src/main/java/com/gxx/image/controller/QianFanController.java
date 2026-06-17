package com.gxx.image.controller;

import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.image.ImageResponse;
import org.springframework.ai.zhipuai.ZhiPuAiImageModel;
import org.springframework.ai.zhipuai.ZhiPuAiImageOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/qianfan")
public class QianFanController {

    @Autowired
    private ZhiPuAiImageModel zhiPuAiImageModel;

    @RequestMapping("image")
    public ImageResponse image() {
        ImageResponse response = zhiPuAiImageModel.call(
                new ImagePrompt("A light cream colored mini golden doodle",
                        ZhiPuAiImageOptions.builder()
                                .model("cogview-3-plus")
                                .build())

        );
        System.out.println(response.getResult().getOutput().getUrl());
        return response;
    }
}
