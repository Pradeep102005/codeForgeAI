package com.codingshuttle.projects.lovable.clone.entity;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.Instant;
import java.time.LocalDateTime;
@Getter
@Setter

@FieldDefaults(level = AccessLevel.PRIVATE)
public class UsageLog {
    Long id;
    User user;
    Project project;
    String action;
    Integer tokensUSed;
    Integer durationMs;
    String metaData;//Json of {model_used,prompt_used}
    Instant createdAt;
}
