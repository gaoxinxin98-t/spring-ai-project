package com.lcy.ai;

import org.junit.jupiter.api.Test;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.ExtractedTextFormatter;
import org.springframework.ai.reader.JsonReader;
import org.springframework.ai.reader.TextReader;
import org.springframework.ai.reader.jsoup.JsoupDocumentReader;
import org.springframework.ai.reader.jsoup.config.JsoupDocumentReaderConfig;
import org.springframework.ai.reader.markdown.MarkdownDocumentReader;
import org.springframework.ai.reader.markdown.config.MarkdownDocumentReaderConfig;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;

import org.springframework.ai.reader.pdf.ParagraphPdfDocumentReader;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.Resource;

import java.awt.*;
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

    @Test
    void testMackDownReader(@Value("classpath:/file/code.md") Resource resource) {
        MarkdownDocumentReaderConfig config = MarkdownDocumentReaderConfig.builder()
                .withHorizontalRuleCreateDocument(true)
                .withIncludeCodeBlock(false)
                .withIncludeBlockquote(false)
                .withAdditionalMetadata("filename", "code.md")
                .build();

        MarkdownDocumentReader reader = new MarkdownDocumentReader(resource, config);
        List<Document> documents = reader.get();
        System.out.printf("document size: %d \n", documents.size());
        for (Document document : documents) {
            System.out.println(document.getText());
            System.out.println(document.getMetadata());
        }
    }

    @Test
    void testPdfReader() {
//        PagePdfDocumentReader pdfReader = new PagePdfDocumentReader("classpath:/file/sample1.pdf",
//                PdfDocumentReaderConfig.builder()
//                        .withPageTopMargin(0)
//                        .withPageExtractedTextFormatter(ExtractedTextFormatter.builder()
//                                .withNumberOfTopTextLinesToDelete(0)
//                                .build())
//                        .withPagesPerDocument(1)
//                        .build());

        PagePdfDocumentReader pdfReader = new PagePdfDocumentReader("classpath:/file/sample-page.pdf");

        List<Document> documents = pdfReader.get();//.read();
        System.out.printf("document size: %d \n", documents.size());
        for (Document document: documents){
            System.out.println(document.getText());
            System.out.println(document.getMetadata());
        }

    }
    @Test
    void testPdfReader2() {
//        ParagraphPdfDocumentReader pdfReader = new ParagraphPdfDocumentReader("classpath:/file/sample1.pdf",
//                PdfDocumentReaderConfig.builder()
//                        .withPageTopMargin(0)
//                        .withPageExtractedTextFormatter(ExtractedTextFormatter.builder()
//                                .withNumberOfTopTextLinesToDelete(0)
//                                .build())
//                        .withPagesPerDocument(1)
//                        .build());

        ParagraphPdfDocumentReader pdfReader = new ParagraphPdfDocumentReader("classpath:/file/sample-paragraph.pdf");

        List<Document> documents = pdfReader.get();//.read();
        System.out.printf("document size: %d \n", documents.size());
        for (Document document: documents){
            System.out.println(document.getText());
            System.out.println(document.getMetadata());
        }

    }

    @Test
    void testTikaReader(@Value("classpath:/file/tika.docx") Resource resource){
        TikaDocumentReader reader = new TikaDocumentReader(resource);
        List<Document> documents = reader.get();
        System.out.printf("document size: %d \n", documents.size());
        for (Document document: documents){
            System.out.println(document.getText());
            System.out.println(document.getMetadata());
        }
    }
    @Test
    void testTikaReader2(@Value("classpath:/file/sample-page.pdf") Resource resource){
        TikaDocumentReader reader = new TikaDocumentReader(resource);
        List<Document> documents = reader.get();
        System.out.printf("document size: %d \n", documents.size());
        for (Document document: documents){
            System.out.println(document.getText());
            System.out.println(document.getMetadata());
        }
    }
    @Test
    void testTikaReader3(@Value("classpath:/file/ppt-sample.pptx") Resource resource){
        TikaDocumentReader reader = new TikaDocumentReader(resource);
        List<Document> documents = reader.get();
        System.out.printf("document size: %d \n", documents.size());
        for (Document document: documents){
            System.out.println(document.getText());
            System.out.println(document.getMetadata());
        }
    }


}
