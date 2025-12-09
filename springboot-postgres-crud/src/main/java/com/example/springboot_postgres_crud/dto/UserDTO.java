package com.example.springboot_postgres_crud.dto;

public class UserDTO {
    

    private Long id; // Not editable in UI
    private String fname;
    private String lname;
    private String city;
    private int phoneNo;

    public UserDTO() {}

    public UserDTO(Long id, String fname, String lname, String city, int phoneNo) {
        this.id = id;
        this.fname = fname;
        this.lname = lname;
        this.city = city;
        this.phoneNo = phoneNo;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFname() { return fname; }
    public void setFname(String fname) { this.fname = fname; }
    public String getLname() { return lname; }
    public void setLname(String lname) { this.lname = lname; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public int getPhoneNo() { return phoneNo; }
    public void setPhoneNo(int phoneNo) { this.phoneNo = phoneNo; }
}

    

