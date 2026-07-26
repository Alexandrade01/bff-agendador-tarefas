package com.alexandre.bffagendador_tarefas.infrastructure.configs;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig {

    @Bean
    public WebMvcConfigurer corsConfigurer() {

        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {

                registry.addMapping("/**")  //Adiciona todos os endpoints
                        .allowedOrigins("http://localhost:4200") // permite requisições do front 4200 é uma porta padrão front
                        .allowedMethods("GET","POST","PUT","PATCH","DELETE")  //METODOS PERMITIDOS
                        .allowedHeaders("*")
                        .allowCredentials(true) //permitir receber cookies ou tokens em geral
                        .maxAge(360);
            }
        };
    }
}
