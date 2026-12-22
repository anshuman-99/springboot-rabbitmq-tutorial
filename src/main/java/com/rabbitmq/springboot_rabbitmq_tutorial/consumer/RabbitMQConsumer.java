package com.rabbitmq.springboot_rabbitmq_tutorial.consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;

import org.springframework.stereotype.Service;

@Service
public class RabbitMQConsumer {
    private static final Logger LOGGER= LoggerFactory.getLogger(RabbitMQConsumer.class);


    @RabbitListener(queues ={"${rabbit.queue.name}"})
    public  void consume(String message){
        LOGGER.info(String.format("Message consumed -> %s",message));
    }

}
