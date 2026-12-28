package com.example.mydesign;

public class HelperClass {
    private String name, phone, district, taluka, pincode;

    // Default constructor (needed for Firebase)
    public HelperClass() {
    }

    // Parameterized constructor
    public HelperClass(String name, String phone, String district, String taluka, String pincode) {
        this.name = name;
        this.phone = phone;
        this.district = district;
        this.taluka = taluka;
        this.pincode = pincode;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getTaluka() {
        return taluka;
    }

    public void setTaluka(String taluka) {
        this.taluka = taluka;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }
}
