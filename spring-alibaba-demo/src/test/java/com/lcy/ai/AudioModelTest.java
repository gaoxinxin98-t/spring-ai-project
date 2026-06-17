package com.lcy.ai;

import com.alibaba.cloud.ai.dashscope.audio.DashScopeAudioSpeechModel;
import com.alibaba.cloud.ai.dashscope.audio.DashScopeAudioSpeechOptions;

import com.alibaba.cloud.ai.dashscope.audio.synthesis.SpeechSynthesisPrompt;
import com.alibaba.cloud.ai.dashscope.audio.synthesis.SpeechSynthesisResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

@SpringBootTest
public class AudioModelTest {
    @Autowired
    DashScopeAudioSpeechModel speechModel;
    @Test
    public void tts() {
        SpeechSynthesisPrompt synthesisPrompt = new SpeechSynthesisPrompt("需要我帮你把完整可运行的异步工具类封装好吗？直接复制就能用。");
        SpeechSynthesisResponse response = speechModel.call(synthesisPrompt);
        File file = new File(System.getProperty("user.dir") + "/out.mp3");
        try(FileOutputStream outs = new FileOutputStream(file)){
            ByteBuffer audio = response.getResult().getOutput().getAudio();
            outs.write(audio.array());
        } catch (IOException e) {
            System.out.println("写入文件失败！");
        }
    }

    @Test
    public void tts2() {
        // 1.0.0.2
//        DashScopeSpeechSynthesisOptions options = DashScopeSpeechSynthesisOptions.builder()
        DashScopeAudioSpeechOptions options = DashScopeAudioSpeechOptions.builder()
                .model("cosyvoice-v3-flash")
                .voice("longhuhu_v3")
                .speed(0.5f)
                .pitch(1.5D)
                .volume(10)
                .build();
        SpeechSynthesisPrompt synthesisPrompt = new SpeechSynthesisPrompt("需要我帮你把完整可运行的异步工具类封装好吗？直接复制就能用。");
        SpeechSynthesisResponse response = speechModel.call(synthesisPrompt);
        File file = new File(System.getProperty("user.dir") + "/out.mp3");
        try(FileOutputStream outs = new FileOutputStream(file)){
            ByteBuffer audio = response.getResult().getOutput().getAudio();
            outs.write(audio.array());
        } catch (IOException e) {
            System.out.println("写入文件失败！");
        }
    }
}
