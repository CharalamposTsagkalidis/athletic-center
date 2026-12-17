package com.example.athleticcenter.athleticcenter.domain;

import com.example.athleticcenter.athleticcenter.helper.CourtType;
import com.example.athleticcenter.athleticcenter.helper.PoolType;

import java.util.List;


public class SportFacility {


    private CourtType type;
    private PoolType poolType;
    private List<String> fitnessRoom;
    private boolean indoor;
    private String courtCode;

    public SportFacility(){}

    public SportFacility(CourtType type, PoolType poolType, List<String> fitnessRoom, boolean indoor){
        this.type = type;
        this.poolType = poolType;
        this.fitnessRoom = fitnessRoom;
        this.indoor = indoor;
    }

    public SportFacility(String courtCode,CourtType type, PoolType poolType, List<String> fitnessRoom, boolean indoor ){
        this.courtCode = courtCode;
        this.type = type;
        this.poolType = poolType;
        this.fitnessRoom = fitnessRoom;
        this.indoor = indoor;

    }

    public SportFacility(String courtCode,CourtType type,boolean indoor){
        this.courtCode = courtCode;
        this.type = type;
        this.indoor = indoor;
    }

    public SportFacility(CourtType type){
        this.type = type;
    }

    public CourtType getType() {
        return type;
    }
    public void setType(CourtType type) {
        this.type = type;
    }

    public PoolType getPoolType() {
        return poolType;
    }

    public void setPoolType(PoolType poolType) {
        this.poolType = poolType;
    }
    public List<String> getFitnessRoom() {
        return fitnessRoom;
    }
    public void setFitnessRoom(List<String> fitnessRoom) {
        this.fitnessRoom = fitnessRoom;
    }

    public boolean isIndoor() {
        return indoor;
    }

    public void setIndoor(boolean indoor) {
        this.indoor = indoor;
    }

    public String getCourtCode() {
        return courtCode;
    }

    public void setCourtCode(String courtCode) {
        this.courtCode = courtCode;
    }
}
