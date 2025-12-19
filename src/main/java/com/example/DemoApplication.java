package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Demo 애플리케이션 메인 클래스
 */
@SpringBootApplication
public class DemoApplication {

    /**
     * 애플리케이션 시작점
     * @param args 커맨드 라인 인자
     */
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
}
