package com.meli.inventario.sistema_inventario_distribuido.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.client.SimpleClientHttpRequestFactory;

@Configuration
public class RestTemplateConfig {

    @Bean
    public RestTemplate restTemplate() {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(5000); // 5 segundos timeout de conexión
        factory.setReadTimeout(10000);   // 10 segundos timeout de lectura
        
        return new RestTemplate(factory);
    }
}






