package com.example.athleticcenter.athleticcenter.domain;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class Booking {
    private UUID id;
    private String fullName;
    private LocalDateTime startBookingTime;
    private LocalDateTime endBookingTime;
    private List<SportFacility> sportFacilities;

    public Booking() {}

   public Booking(UUID id, String fullName, LocalDateTime startBookingTime, LocalDateTime endBookingTime) {
        this.id = id;
        this.fullName = fullName;
        this.startBookingTime = startBookingTime;
        this.endBookingTime = endBookingTime;
   }

    public Booking(UUID id){
        this.id = id;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public LocalDateTime getStartBookingTime() {
        return startBookingTime;
    }

    public void setStartBookingTime(LocalDateTime startBookingTime) {
        this.startBookingTime = startBookingTime;
    }

    public LocalDateTime getEndBookingTime() {
        return endBookingTime;
    }

    public void setEndBookingTime(LocalDateTime endBookingTime) {
        this.endBookingTime = endBookingTime;
    }
}
