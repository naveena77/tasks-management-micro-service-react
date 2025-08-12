package com.nan.tasks_management_service.model;


import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
@Table(name="tasks")
public class Tasks {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="task_name")
    private String taskName;

    @Column(name="task_description")
    private String taskDescription;

    @Column(name="author")
    private String author;

    @Column(name="status")
    private String status;

    @Column(name="created_dt")
    private LocalDate createdDate;

    @Column(name="closed_dt")
    private LocalDate closedDate;
}
