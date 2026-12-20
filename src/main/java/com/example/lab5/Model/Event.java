package com.example.lab5.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.text.DateFormat;
import java.time.LocalDateTime;
import java.time.chrono.ChronoLocalDateTime;
import java.util.Date;

@Data
@AllArgsConstructor
public class Event {
    private String ID;
    private String description;
    private int capacity;
    private LocalDateTime startDate;
    private LocalDateTime endDate;

}
