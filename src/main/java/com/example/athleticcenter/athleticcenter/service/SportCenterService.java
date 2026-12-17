package com.example.athleticcenter.athleticcenter.service;

import com.example.athleticcenter.athleticcenter.domain.Booking;
import com.example.athleticcenter.athleticcenter.domain.SportCenter;
import com.example.athleticcenter.athleticcenter.domain.SportFacility;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class SportCenterService {

    private List<SportFacility>  sportFacilities = new ArrayList<>();


    private UUID createNewBookingId(){
        return UUID.randomUUID();
    }

    public Booking createNewBooking(SportCenter sportCenter){
        return null;
    }

    public void addFacility(SportFacility sportFacility ){
        sportFacilities.add(sportFacility);
    }

    public void removeFacility(SportFacility sportFacility){
        sportFacilities.remove(sportFacility);
    }

    public List<SportFacility> getFacilities(){
        return sportFacilities;
    }

}
