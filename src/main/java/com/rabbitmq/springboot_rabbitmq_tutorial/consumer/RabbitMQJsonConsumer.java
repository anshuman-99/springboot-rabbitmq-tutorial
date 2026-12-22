package com.rabbitmq.springboot_rabbitmq_tutorial.consumer;

import com.rabbitmq.springboot_rabbitmq_tutorial.dto.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class RabbitMQJsonConsumer {
    private static final Logger LOGGER= LoggerFactory.getLogger(RabbitMQConsumer.class);


    @RabbitListener(queues ={"${rabbit.queue.json.name}"})
    public  void consumeJsonMessage(User user){
        LOGGER.info(String.format("Message consumed -> %s",user.toString()));
    }
}
