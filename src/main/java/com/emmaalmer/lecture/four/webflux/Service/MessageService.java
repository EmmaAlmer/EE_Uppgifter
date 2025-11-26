package com.emmaalmer.lecture.four.webflux.Service;

import com.emmaalmer.lecture.four.webflux.Message;
import com.emmaalmer.lecture.four.webflux.Repository.MessageRepository;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import org.slf4j.Logger;

import java.time.LocalDateTime;


@Service
public class MessageService {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());
    MessageRepository messageRepository;

    @Autowired
    public MessageService(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    public Mono<Message> createMessage(Message message){

        logger.info("Added message: {}", message);
        Message msg = new Message (
                null,
                message.message (),
                LocalDateTime.now(),
                message.pinned()
        );
        return messageRepository.save(msg);
    }
}
