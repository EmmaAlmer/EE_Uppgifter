package com.emmaalmer.lecture.four.webflux.Controller;

import com.emmaalmer.lecture.four.webflux.Message;
import com.emmaalmer.lecture.four.webflux.Service.MessageService;
import jakarta.validation.Valid;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.logging.Logger;

@RestController
public class MessageController {

    MessageService messageService;

    @Autowired
    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    @PostMapping
    public Mono<ResponseEntity<Message>> createMessage(@Valid @RequestBody Message message){

        return messageService.createMessage(message)
                .map(savedUser -> ResponseEntity
                        .status(HttpStatus.CREATED)
                        .body(message));
    }
}
