package com.lcy.ai;

import com.alibaba.cloud.ai.dashscope.embedding.DashScopeEmbeddingModel;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;
import java.util.List;

@SpringBootTest
public class TestEmbeddingTest {

    @Autowired
    private DashScopeEmbeddingModel model;

    @Test
    public void testEmbed() {
        float[] embed = model.embed("广西民族大学");
        System.out.println(embed.length);
        System.out.println(Arrays.toString(embed));
    }
    @Test
    public void batchTestEmbed() {
        List<float[]> embed = model.embed(List.of(
                "广西民族大学","广西民族大学","广西民族大学","广西民族大学","广西民族大学"
                ,"广西民族大学","广西民族大学","广西民族大学","广西民族大学","广西民族大学"
                ,"广西民族大学","广西民族大学","广西民族大学","广西民族大学","广西民族大学"
                ,"广西民族大学","广西民族大学","广西民族大学","广西民族大学","广西民族大学"
                ,"广西民族大学","广西民族大学","广西民族大学","广西民族大学","广西民族大学",""));
        System.out.println(embed.size());
    }


    @Test
    public void batchTestEmbed2() {
        List<float[]> embed = model.embed(List.of(
                "广西民族大学","广西民族大学","广西民族大学","广西民族大学","广西民族大学"
                ,"广西民族大学","广西民族大学","广西民族大学","广西民族大学","广西民族大学"
                ,"广西民族大学","广西民族大学","广西民族大学","广西民族大学","广西民族大学"
                ,"广西民族大学","广西民族大学","广西民族大学","广西民族大学","广西民族大学"
                ,"广西民族大学","广西民族大学","广西民族大学","广西民族大学","广西民族大学",""));
        System.out.println(embed.size());
    }
}
