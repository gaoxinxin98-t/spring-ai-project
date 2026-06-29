package com.lcy.ai;

import com.alibaba.cloud.ai.dashscope.embedding.DashScopeEmbeddingModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest
public class VectorStoreTest {
//    private SimpleVectorStore simpleVectorStore;

    @Autowired 
    DashScopeEmbeddingModel dashScopeEmbeddingModel;

    @Autowired
    ChatModel chatModel;

    @TestConfiguration
    public static class VectorStoreConfig {
        @Bean
        public SimpleVectorStore simpleVectorStore(DashScopeEmbeddingModel embeddingModel) {
            return SimpleVectorStore.builder(embeddingModel).build();
        }
    }
    @Autowired
    SimpleVectorStore simpleVectorStore;

    @BeforeEach
    public void setUp() throws Exception {

//        simpleVectorStore = SimpleVectorStore.builder(dashScopeEmbeddingModel).build();


        Document doc = Document.builder()
                .text("2025年夏季奥运会将于巴黎举行, 预计吸引全球数百万观众")
                .build();
        Document doc2 = Document.builder()
                .text("对比学习框架下多语言BERT模型的语义表示分析")
                .build();
        Document doc3 = Document.builder()
                .text("暮色中的老槐树在风中摇曳, 枯枝划破绯红的晚霞")
                .build();
        Document doc4 = Document.builder()
                .text("基于Transformer的预训练模型在机器翻译中的迁移学习研究")
                .build();
        List<Document> documentList= List.of(doc, doc2, doc3, doc4);
        simpleVectorStore.add(documentList);
        System.out.println("向量数据库存储成功");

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


    @Test
    public void testRag() {
        ChatClient chatClient = ChatClient.builder(chatModel).build();

        QuestionAnswerAdvisor advisor = QuestionAnswerAdvisor.builder(simpleVectorStore).build();
        String message = "奥运会什么时候举行";
        String content = chatClient.prompt()
                .user(message)
                .advisors(advisor)
                .call()
                .content();
        System.out.println(content);
    }

    @Test
    public void testRag2() {
        ChatClient chatClient = ChatClient.builder(chatModel).build();
        String message = "奥运会什么时候举行";

        QuestionAnswerAdvisor advisor = QuestionAnswerAdvisor.builder(simpleVectorStore)
                .searchRequest(SearchRequest.builder()
                        .query(message)
                        .topK(5)
                        .similarityThreshold(0.4f)
                        .build())
                .build();

        String content = chatClient.prompt()
                .user(message)
                .advisors(advisor)
                .call()
                .content();
        System.out.println(content);
    }

    @Test
    public void testRag3() {
        ChatClient chatClient = ChatClient.builder(chatModel).build();
        String message = "奥运会什么时候举行";
//        String message = "北京天气";

       PromptTemplate promptTemplate = new PromptTemplate("""
            {query}
            下面是上下文信息
            ----------------
            {question_answer_context}
            ----------------
            根据给定的上下文信息进行回复, 并遵守以下规则:
            1. 如果上下文信息中有相关的知识, 使用上下文的信息进行回复
            2. 如果上下文信息中没有相关的知识, 直接回复"不知道"
            3. 在回复时, 尽量避免使用"根据提供的信息...", "根据上下文信息..."类似的话语
            """);

        QuestionAnswerAdvisor advisor = QuestionAnswerAdvisor.builder(simpleVectorStore)
                .searchRequest(SearchRequest.builder()
                        .query(message)
                        .topK(5)
                        .similarityThreshold(0.4f)
                        .build())
                .promptTemplate(promptTemplate)
                .build();

        String content = chatClient.prompt()
                .user(message)
                .advisors(advisor)
                .call()
                .content();
        System.out.println(content);
    }
}
