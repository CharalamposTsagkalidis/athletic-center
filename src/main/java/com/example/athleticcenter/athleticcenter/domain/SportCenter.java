package com.example.athleticcenter.athleticcenter.domain;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class SportCenter {
    private String name;
    private String location;
    private LocalTime openingTime;
    private LocalTime closingTime;
    private List<SportFacility> sportFacilities;
    private List<Booking> bookings;

    public SportCenter() {}

    public SportCenter(String name,String location){
        this.name = name;
        this.location = location;
    }

    public SportCenter(String name, String location, LocalTime openingTime, LocalTime closingTime, List<SportFacility> sportFacilities, List<Booking> bookings) {
        this.name = name;
        this.location = location;
        this.openingTime = openingTime;
        this.closingTime = closingTime;
        this.sportFacilities = sportFacilities != null
                ? new ArrayList<>(sportFacilities)
                : new ArrayList<>();

        this.bookings = bookings != null
                ? new ArrayList<>(bookings)
                : new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public List<SportFacility> getSportFacilities() {
        return sportFacilities;
    }

    public void setSportFacilities(List<SportFacility> sportFacilities) {
        this.sportFacilities = sportFacilities;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }

    public LocalTime getOpeningTime() {
        return openingTime;
    }

    public void setOpeningTime(LocalTime openingTime) {
        this.openingTime = openingTime;
    }

    public LocalTime getClosingTime() {
        return closingTime;
    }

    public void setClosingTime(LocalTime closingTime) {
        this.closingTime = closingTime;
    }
}
