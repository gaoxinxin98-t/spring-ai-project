package com.lcy.ai;

import org.junit.jupiter.api.Test;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.JsonReader;
import org.springframework.ai.reader.TextReader;
import org.springframework.ai.reader.jsoup.JsoupDocumentReader;
import org.springframework.ai.reader.jsoup.config.JsoupDocumentReaderConfig;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.Resource;

import java.util.List;

@SpringBootTest
public class ReaderTest {


    @Test
    public void testJsonReader(@Value("classpath:/file/web.json")Resource resource){
        JsonReader jsonReader = new JsonReader(resource,"sites");
        List<Document> documents = jsonReader.get();
        System.out.printf("documents size: %d\n", documents.size());
        for (Document document : documents) {
            System.out.println(document.getText());
        }
    }
    @Test
    public void testJsonReader2(@Value("classpath:/file/webArray.json")Resource resource){
        JsonReader jsonReader = new JsonReader(resource,"Trek");
        List<Document> documents = jsonReader.get();
        System.out.printf("documents size: %d\n", documents.size());
        for (Document document : documents) {
            System.out.println(document.getText());
        }
    }

    @Test
    public void testTextReader(){
        TextReader textReader = new TextReader("classpath:/file/text.txt");
        List<Document> documents = textReader.get();
        System.out.printf("documents size: %d\n", documents.size());
        for (Document document : documents) {
            System.out.println(document.getText());
        }
    }

    @Test
    public void testTextReader2(){
        TextReader textReader = new TextReader("classpath:/file/text.txt");
        textReader.getCustomMetadata().put("aa","bb");
        List<Document> documents = textReader.get();
        System.out.printf("documents size: %d\n", documents.size());
        for (Document document : documents) {
            System.out.println(document.getText());
        }
    }



    @Test
    void testHtmlReader(@Value("classpath:/file/my-page.html") Resource resource){
        JsoupDocumentReaderConfig config = JsoupDocumentReaderConfig.builder()
                .selector("article p") // Extract paragraphs within <article> tags
                .charset("ISO-8859-1")  // Use ISO-8859-1 encoding
                .includeLinkUrls(true) // Include link URLs in metadata
                .metadataTags(List.of("author", "date")) // Extract author and date meta tags
                .additionalMetadata("source", "my-page.html") // Add custom metadata
                .build();

        JsoupDocumentReader reader = new JsoupDocumentReader(resource,config);
        List<Document> documents = reader.get();
        System.out.printf("document size: %d \n", documents.size());
        for (Document document: documents){
            System.out.println(document.getText());
            System.out.println(document.getMetadata());
        }
    }
}
