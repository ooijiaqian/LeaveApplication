package com.campus.client.model;

public class Student {

    private String name;
    private String studentID;
    private String nationality;
    private String programme;
    private String phone;
    private String email;

    public Student(String name, String studentID, String nationality,
                   String programme, String phone, String email) {
        this.name = name;
        this.studentID = studentID;
        this.nationality = nationality;
        this.programme = programme;
        this.phone = phone;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public String getStudentID() {
        return studentID;
    }

    public String getNationality() {
        return nationality;
    }

    public String getProgramme() {
        return programme;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }
}