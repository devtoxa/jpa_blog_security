package org.example.jpa_blog;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing  // @CreatedDate 에 값 들어감
@SpringBootApplication
public class JpaBlogApplication {

    public static void main(String[] args) {
        SpringApplication.run(JpaBlogApplication.class, args);
    }

}
