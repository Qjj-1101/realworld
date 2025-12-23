package io.zhc1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CoreApplication {

    public static void main(String[] args) {

        //这一行会启动内置的Tomcat服务器
        SpringApplication.run(CoreApplication.class,args);

    }

}
