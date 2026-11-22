// VIPMember.java
package com.matchmaker.model;
import java.time.LocalDate;

public class VIPMember extends User {
    private LocalDate vipExpiry;

    public VIPMember(int userId, String fullName, String email, String password,
                     String gender, String city, LocalDate dob, String contactInfo,
                     boolean verified, boolean active, LocalDate vipExpiry) {
        super(userId, fullName, email, password, gender, city, dob, contactInfo, verified, active);
        this.vipExpiry = vipExpiry;
    }

    public LocalDate getVipExpiry() { return vipExpiry; }

    @Override public String getRoleName() { return "VIP"; }
    @Override public int getDailyLikeLimit() { return 9999; } // Unlimited likes
    @Override public boolean canSeeAdmirers() { return true; }
}