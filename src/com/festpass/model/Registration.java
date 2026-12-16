package com.festpass.model;

import java.time.LocalDateTime;
import com.festpass.enums.RegistrationStatus;
public class Registration {
    private static int nextId = 1;
    private int id;
    private Student student;
    private Event event;
    private LocalDateTime registeredAt;
    private RegistrationStatus status;

    public Registration(Student student, Event event) {
        this.id = nextId;
        nextId++;
        this.student = student;
        this.event = event;
        this.registeredAt = LocalDateTime.now();
        this.status = RegistrationStatus.CONFIRMED;
    }

    public int getId() {
        return id;
    }

    public Student getStudent() {
        return student;
    }

    public Event getEvent() {
        return event;
    }

    public LocalDateTime getRegisteredAt() {
        return registeredAt;
    }

    public RegistrationStatus getStatus() {
        return status;
    }
}
