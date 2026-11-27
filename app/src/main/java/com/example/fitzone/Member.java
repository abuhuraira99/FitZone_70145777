package com.example.fitzone;

/**
 * Task 4: a FitZone member.
 * The fields are private, so other classes read them through the getters.
 */
public class Member {

    private String name;
    private String sapId;
    private String email;

    public Member(String name, String sapId, String email) {
        this.name = name;
        this.sapId = sapId;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public String getSapId() {
        return sapId;
    }

    public String getEmail() {
        return email;
    }

    // The member ID is "FZ-" followed by the SAP ID, for example FZ-12345678
    public String getMemberId() {
        return "FZ-" + sapId;
    }
}
