package com.lcy.ai;

import org.junit.jupiter.api.Test;
import org.springframework.ai.document.Document;
import org.springframework.ai.document.MetadataMode;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.reader.TextReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.ai.writer.FileDocumentWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.Resource;

import java.util.List;

@SpringBootTest
public class WriterTest {


    SimpleVectorStore simpleVectorStore;


    @Autowired
    public WriterTest(EmbeddingModel embeddingModel) {
        this.simpleVectorStore = SimpleVectorStore.builder(embeddingModel).build();
    }

    @Test
    public void fileDocumentWriterTest() {
        TextReader reader = new TextReader("classpath:file/rule.txt");
        List<Document> documents = reader.get();
        System.out.println("size: " + documents.size());

        TokenTextSplitter splitter = new TokenTextSplitter(500, 300, 5, 5000, true);

        List<Document> splitterDocs = splitter.apply(documents);
        System.out.println("size: " + splitterDocs.size());

        FileDocumentWriter fileDocumentWriter = new FileDocumentWriter("output.txt",true, MetadataMode.ALL,true);
        fileDocumentWriter.accept(splitterDocs);
        System.out.println("success!");

    }

    @Test
    void testSimpleVectorStore(@Value("classpath:/file/rule.txt") Resource resource){
        //读取文档
        TextReader reader = new TextReader(resource);
        List<Document> documents = reader.get();
        //文档分割
        TokenTextSplitter splitter = new TokenTextSplitter();
        List<Document> splitterDoc = splitter.apply(documents);

        //文档写入
        simpleVectorStore.add(splitterDoc);
        System.out.println("向量存储写入完成");
    }

}
