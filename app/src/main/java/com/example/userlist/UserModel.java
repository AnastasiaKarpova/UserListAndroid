package com.example.userlist;

import java.io.Serializable;

public class UserModel implements Serializable {
    private int photoResId;
    private String firstName;
    private String lastName;
    private long birthDate;
    private String country;
    private String city;
    public UserModel(int photoId, String firstName, String lastName, long birthDate, String countryName, String cityName) {
        this.photoResId = photoResId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthDate = birthDate;
        this.country = country;
        this.city = city;
    }
    public int getPhotoResId() {
        return photoResId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public long getBirthDate() {
        return birthDate;
    }
    public int getAge() {
        long currentTime = System.currentTimeMillis();
        long ageInMillis = currentTime - birthDate;
        long ageInYears = ageInMillis / (1000L * 60 * 60 * 24 * 365);
        return (int) ageInYears;
    }

    public String getCountry() {
        return country;
    }

    public String getCity() {
        return city;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }
}
