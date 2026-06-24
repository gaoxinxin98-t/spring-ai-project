package com.lcy.ai;

import com.alibaba.cloud.ai.dashscope.embedding.DashScopeEmbeddingModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest
public class VectorStoreTest {
    private SimpleVectorStore simpleVectorStore;

    @Autowired
    DashScopeEmbeddingModel dashScopeEmbeddingModel;

    @BeforeEach
    public void setUp() throws Exception {
        simpleVectorStore = SimpleVectorStore.builder(dashScopeEmbeddingModel).build();
    }

    @Test
    public void save() {
        Document doc = Document.builder()
                .text("test")
                .build();
        Document doc2 = Document.builder()
                .text("test")
                .build();
        Document doc3 = Document.builder()
                .text("test")
                .build();

        List<Document> docs = List.of(doc, doc2, doc3);

        simpleVectorStore.add(docs);
        System.out.println("ok");

    }

}
