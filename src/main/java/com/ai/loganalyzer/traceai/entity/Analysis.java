package com.ai.loganalyzer.traceai.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Analysis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private Long logId;

    @Column(length = 2000)
    private String summary;

    @Column(length = 2000)
    private String rootCause;

    @Column(length = 2000)
    private String suggestion;

    private String severity;
}
