// StandardMember.java
package com.matchmaker.model;
import java.time.LocalDate;

public class StandardMember extends User {
    public StandardMember(int userId, String fullName, String email, String password,
                          String gender, String city, LocalDate dob, String contactInfo,
                          boolean verified, boolean active) {
        super(userId, fullName, email, password, gender, city, dob, contactInfo, verified, active);
    }

    @Override public String getRoleName() { return "STANDARD"; }
    @Override public int getDailyLikeLimit() { return 5; } // Limited daily likes
    @Override public boolean canSeeAdmirers() { return false; }
}