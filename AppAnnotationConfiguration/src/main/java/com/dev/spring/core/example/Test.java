package com.dev.spring.core.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
    public static void main(String[] args) {
        ApplicationContext ctx = new ClassPathXmlApplicationContext("com/dev/spring/core/example/config.xml");
        Book book = ctx.getBean(Book.class);
        book.setId(1002);
        book.setName("Spring In Action - Pham Le Duy Bao");
        System.out.println(book);
    }
}
