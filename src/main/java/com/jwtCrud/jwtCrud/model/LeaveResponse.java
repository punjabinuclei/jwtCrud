package com.jwtCrud.jwtCrud.model;

import java.sql.Date;


public class LeaveResponse {

    private String category;

    private int noOfDays;

    private Date appliedOn;

    private String description;


    public String getCategory() {
        return this.category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getNoOfDays() {
        return this.noOfDays;
    }

    public void setNoOfDays(int noOfDays) {
        this.noOfDays = noOfDays;
    }

    public Date getAppliedOn() {
        return this.appliedOn;
    }

    public void setAppliedOn(Date appliedOn) {
        this.appliedOn = appliedOn;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LeaveResponse category(String category) {
        setCategory(category);
        return this;
    }

    public LeaveResponse noOfDays(int noOfDays) {
        setNoOfDays(noOfDays);
        return this;
    }

    public LeaveResponse appliedOn(Date appliedOn) {
        setAppliedOn(appliedOn);
        return this;
    }

    public LeaveResponse description(String description) {
        setDescription(description);
        return this;
    }

}
