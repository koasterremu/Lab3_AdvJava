package com.dev.spring.core.example;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Test {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
        Book book = ctx.getBean(Book.class);
        book.setId(1003);
        book.setName("Spring In Action - Pham Le Duy Bao");
        System.out.println(book);
        ctx.close();
    }
}
