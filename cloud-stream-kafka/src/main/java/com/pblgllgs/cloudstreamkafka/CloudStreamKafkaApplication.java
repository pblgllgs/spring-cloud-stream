package com.pblgllgs.cloudstreamkafka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.pblgllgs.cloudstreamkafka.${sec}")
public class CloudStreamKafkaApplication {

    public static void main(String[] args) {
        SpringApplication.run(CloudStreamKafkaApplication.class, args);
    }

}
