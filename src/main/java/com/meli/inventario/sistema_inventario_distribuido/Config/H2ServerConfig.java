package com.meli.inventario.sistema_inventario_distribuido.Config;

import java.sql.SQLException;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class H2ServerConfig {
    // @Bean(initMethod = "start", destroyMethod = "stop")
    // public Server h2Server() throws SQLException {
    //     return Server.createWebServer("-web","-webAllowOthers","-webPort","8082");
    // }
}
