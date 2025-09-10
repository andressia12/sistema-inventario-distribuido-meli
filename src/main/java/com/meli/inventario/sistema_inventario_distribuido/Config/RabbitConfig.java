package com.meli.inventario.sistema_inventario_distribuido.Config;



import org.springframework.amqp.rabbit.annotation.EnableRabbit;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuración de RabbitMQ para el Sistema Central de Inventario.
 * 
 * <p>Esta clase configura los componentes necesarios para la comunicación
 * asíncrona entre el sistema central y las tiendas locales.</p>
 * 
 * <p>Configuración incluye:</p>
 * <ul>
 *   <li>Convertidor JSON para serialización/deserialización de mensajes</li>
 *   <li>Template de RabbitMQ para envío de mensajes</li>
 *   <li>Factory de contenedores para consumidores de mensajes</li>
 *   <li>Habilitación de anotaciones @RabbitListener</li>
 * </ul>
 * 
 * <p>El sistema central actúa como consumidor de eventos, procesando
 * las actualizaciones de stock que provienen de las tiendas locales.</p>
 * 
 * @author Sistema de Inventario MELI
 * @version 1.0
 * @since 2024
 */
@Configuration
@EnableRabbit
public class RabbitConfig {

    /** Nombre del exchange para eventos de stock */
    public static final String EXCHANGE = "stock.exchange";
    
    /** Clave de enrutamiento para eventos de stock */
    public static final String ROUTING_KEY = "stock.updated";

    /**
     * Configura el convertidor JSON para serialización/deserialización de mensajes.
     * 
     * @return Jackson2JsonMessageConverter configurado
     */
    @Bean
    public Jackson2JsonMessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    /**
     * Configura el template de RabbitMQ para envío de mensajes.
     * 
     * @param connectionFactory factory de conexiones RabbitMQ
     * @param converter convertidor de mensajes JSON
     * @return RabbitTemplate configurado
     */
    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory, Jackson2JsonMessageConverter converter) {
        RabbitTemplate template = new RabbitTemplate(connectionFactory);
        template.setMessageConverter(converter);
        return template;
    }

    /**
     * Configura el factory de contenedores para consumidores de mensajes RabbitMQ.
     * 
     * <p>Este factory es utilizado por las anotaciones @RabbitListener
     * para configurar los contenedores de consumidores de mensajes.</p>
     * 
     * @param connectionFactory factory de conexiones RabbitMQ
     * @param converter convertidor de mensajes JSON
     * @return SimpleRabbitListenerContainerFactory configurado
     */
    @Bean
    public SimpleRabbitListenerContainerFactory rabbitListenerContainerFactory(
            ConnectionFactory connectionFactory,
            Jackson2JsonMessageConverter converter
    ) {
        SimpleRabbitListenerContainerFactory factory = new SimpleRabbitListenerContainerFactory();
        factory.setConnectionFactory(connectionFactory);
        factory.setMessageConverter(converter);
        return factory;
    }
}
