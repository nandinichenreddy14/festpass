package com.festpass.model;

import java.time.LocalDateTime;
import com.festpass.enums.EventStatus;

public class Event {
    private static int nextId = 1;

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public EventStatus getStatus() {
        return status;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public int getSeatsBooked() {
        return seatsBooked;
    }

    public int getAvailableSeats() {
        return totalSeats - seatsBooked;
    }

    public boolean isFull() {
        return seatsBooked >= totalSeats;
    }

    public boolean bookSeat() {
        if (isFull()) {
            return false;
        }
        seatsBooked++;
        return true;
    }

    private int id;
    private String name;
    private LocalDateTime startTime;
    private int totalSeats;
    private EventStatus status;
    private int seatsBooked;

    public Event(String name, LocalDateTime startTime, int totalSeats) {
        this.id = nextId;
        nextId++;
        this.name = name;
        this.startTime = startTime;
        this.totalSeats = totalSeats;
        this.seatsBooked = 0;
        this.status = EventStatus.DRAFT;
    }

    @Override
    public String toString() {
        return "Event ID:" + id + "  Name:" + name + "  Starts:" + startTime
                + "  Seats:" + seatsBooked + "/" + totalSeats + "  Status:" + status;
    }
}
