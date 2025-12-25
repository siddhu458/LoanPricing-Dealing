package com.example.demo.model;

import java.time.Instant;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Audit {

    private String by;              // user / admin email
    private AuditAction action;     // CREATED, SUBMITTED, APPROVED...
    private String comments;        // remarks
    private Instant timestamp;      // when
}
