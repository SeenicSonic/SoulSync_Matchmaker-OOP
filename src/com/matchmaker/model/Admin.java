// Admin.java
package com.matchmaker.model;
import java.time.LocalDate;

public class Admin extends User {
    public Admin(int userId, String fullName, String email, String password,
                 String gender, String city, LocalDate dob, String contactInfo,
                 boolean verified, boolean active) {
        super(userId, fullName, email, password, gender, city, dob, contactInfo, verified, active);
    }

    @Override public String getRoleName() { return "ADMIN"; }
    @Override public int getDailyLikeLimit() { return 0; }
    @Override public boolean canSeeAdmirers() { return false; }
}