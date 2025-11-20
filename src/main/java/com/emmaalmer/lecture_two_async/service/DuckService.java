package com.emmaalmer.lecture_two_async.service;

import com.emmaalmer.lecture_two_async.Duck;
import reactor.core.publisher.Mono;

public interface DuckService {

    Mono<Duck> getDuck ();
}
