package com.emmaalmer.lecture.four.webflux;

import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Table("messages")
public record Message(Long id, String message, @Column ("created_at") LocalDateTime createdAt, boolean pinned) {



}
