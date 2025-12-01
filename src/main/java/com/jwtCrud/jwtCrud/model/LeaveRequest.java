package com.jwtCrud.jwtCrud.model;

import java.sql.Date;


public class LeaveRequest {

    private String category;

    private int noOfDays;

    private Date appliedOn;

    private String description;

    public LeaveRequest() {
    }

    public LeaveRequest(String category, int noOfDays, Date appliedOn, String description) {
        this.category = category;
        this.noOfDays = noOfDays;
        this.appliedOn = appliedOn;
        this.description = description;
    }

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

    public LeaveRequest category(String category) {
        setCategory(category);
        return this;
    }

    public LeaveRequest noOfDays(int noOfDays) {
        setNoOfDays(noOfDays);
        return this;
    }

    public LeaveRequest appliedOn(Date appliedOn) {
        setAppliedOn(appliedOn);
        return this;
    }

    public LeaveRequest description(String description) {
        setDescription(description);
        return this;
    }

   
    

    
}
