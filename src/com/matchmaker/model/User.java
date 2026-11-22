package com.matchmaker.model;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;

public abstract class User {
    private int userId;
    private String fullName;
    private String email;
    private String password;
    private String gender;
    private String city;
    private LocalDate dob;
    private String contactInfo;
    private boolean verified;
    private boolean active;
    private ArrayList<String> interests;

    public User(int userId, String fullName, String email, String password,
                String gender, String city, LocalDate dob, String contactInfo,
                boolean verified, boolean active) {
        this.userId = userId;
        this.fullName = fullName;
        this.email = email;
        this.password = password;
        this.gender = gender;
        this.city = city;
        this.dob = dob;
        this.contactInfo = contactInfo;
        this.verified = verified;
        this.active = active;
        this.interests = new ArrayList<>();
    }

    // Abstract methods to be overridden by child classes (Polymorphism)
    public abstract String getRoleName();
    public abstract int getDailyLikeLimit();
    public abstract boolean canSeeAdmirers();

    // Date & Time calculation using java.time
    public int getAge() {
        return Period.between(this.dob, LocalDate.now()).getYears();
    }

    // Encapsulation: Getters and Setters
    public int getUserId() { return userId; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getEmail() { return email; }
    public String getGender() { return gender; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public LocalDate getDob() { return dob; }
    public String getContactInfo() { return contactInfo; }
    public void setContactInfo(String contactInfo) { this.contactInfo = contactInfo; }
    public boolean isVerified() { return verified; }
    public void setVerified(boolean verified) { this.verified = verified; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
    public ArrayList<String> getInterests() { return interests; }
    public void setInterests(ArrayList<String> interests) { this.interests = interests; }
}