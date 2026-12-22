package com.rabbitmq.springboot_rabbitmq_tutorial.config;

import com.rabbitmq.client.AMQP;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;



@Configuration
public class RabbitMQConfig {

    @Value("${rabbit.queue.name}")
    private String queue;
    @Value("${rabbit.queue.exchange}")
    private String exchange;

    @Value("${rabbitmq.routing.key}")
    private String routingKey;


    //spring bean for rabbit mq queue
    @Bean
    public Queue queue(){
        return new Queue(queue);
    }


    //spring bean for rabbit mq exchange
    @Bean
    public TopicExchange exchange(){
        return new TopicExchange(exchange);
    }

    //binding between queue and exchange using routing key
    @Bean
    public Binding binding(){
        return BindingBuilder.bind(queue()).to(exchange())
                .with(routingKey);
    }

    //springboot autoconfiguration will automatically configure these 3 beans ConnectionFactory , RabbitTemplate,RabbitAdmin
}
