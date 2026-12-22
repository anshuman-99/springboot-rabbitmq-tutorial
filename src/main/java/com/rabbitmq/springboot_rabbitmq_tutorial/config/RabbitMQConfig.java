package com.rabbitmq.springboot_rabbitmq_tutorial.config;

import com.rabbitmq.client.AMQP;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;



@Configuration
public class RabbitMQConfig {

    @Value("${rabbit.queue.name}")
    private String queue;

    @Value("${rabbit.queue.json.name}")
    private String jsonQueue;

    @Value("${rabbit.queue.exchange}")
    private String exchange;

    @Value("${rabbitmq.routing.key}")
    private String routingKey;

    @Value("${rabbitmq.routing.json.key}")
    private String routingJsonKey;


    //spring bean for rabbit mq queue
    @Bean
    public Queue queue(){
        return new Queue(queue);
    }

    //spring bean for queue(store json message)
    @Bean
    public Queue jsonQueue(){
        return new Queue(jsonQueue);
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

    //binding between queue and exchange using routing key
    @Bean
    public Binding jsonBinding(){
        return BindingBuilder.bind(jsonQueue()).to(exchange())
                .with(routingJsonKey);
    }

    //for json message consumer we created messageConverter and rabbittemplate(amqptemplate). so rabbit template support json message for communication
    @Bean
    public MessageConverter messageConverter(){
        return new JacksonJsonMessageConverter();
    }

    @Bean
    public AmqpTemplate amqpTemplate(ConnectionFactory connectionFactory){
        RabbitTemplate rabbitTemplate=new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(messageConverter());
        return rabbitTemplate;
    }

    //springboot autoconfiguration will automatically configure these 3 beans ConnectionFactory , RabbitTemplate,RabbitAdmin
}
