package com.lcy.ai;

import com.alibaba.cloud.ai.dashscope.video.VideoModel;
import com.alibaba.cloud.ai.dashscope.video.VideoPrompt;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class VideoModelTest {
    @Autowired
    private VideoModel videoModel;

    @Test
    void testVideoTest(){
        String url = this.videoModel.call(new VideoPrompt("一个高中女生在练习游泳"))
                .getResult()
                .getOutput()
                .getVideoUrl();
        System.out.println(url);
    }
}
