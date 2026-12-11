package com.example.eswachta;

public class UserProfile {
    public String name;
    public String email;
    public String mobile;

    // Default constructor required for Firebase
    public UserProfile() {}

    public UserProfile(String name, String email, String mobile) {
        this.name = name;
        this.email = email;
        this.mobile = mobile;
    }
}
