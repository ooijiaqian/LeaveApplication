package com.campus.client.model;

public class Lecturer {

    private String name;
    private String lecturerID;
    private String nationality;
    private String department;
    private String phone;
    private String email;

    public Lecturer(String name,
                    String lecturerID,
                    String nationality,
                    String department,
                    String phone,
                    String email) {

        this.name = name;
        this.lecturerID = lecturerID;
        this.nationality = nationality;
        this.department = department;
        this.phone = phone;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public String getLecturerID() {
        return lecturerID;
    }

    public String getNationality() {
        return nationality;
    }

    public String getDepartment() {
        return department;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }
}