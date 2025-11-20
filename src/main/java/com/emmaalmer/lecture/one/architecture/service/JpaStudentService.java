package com.emmaalmer.lecture.one.architecture.service;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Profile("prod")
@Service
public class JpaStudentService implements StudentService {
    @Override
    public String getStudentInfo (Long id) {
        return "Hello from JPA (id = " + id + ")";
    }
}
