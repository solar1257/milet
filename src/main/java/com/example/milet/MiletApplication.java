package com.example.milet;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan(basePackages = "com.example.milet.mapper") // 매퍼 인터페이스가 있는 패키지 경로 지정
public class MiletApplication {

	public static void main(String[] args) {
		SpringApplication.run(MiletApplication.class, args);
	}

}
