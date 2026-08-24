/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.medforumhospital;

/**
 *
 * @author Nomali Thando Msiza
 */
public class Person {
    //Hidden crucial information
    private String firstName;
    private String lastName;
    private int age;
    private String gender;
    
    public Person(String firstName, String lastName, int age, String gender) {
    this.firstName = firstName;
    this.lastName = lastName;
    this.age = age;
    this.gender = gender;
    }
    
    //Creation of the Getters & Setters
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    
    public String getFullName() {
        return firstName + " " + lastName;
    }
    
    public String displayDetails() {
        return String.format("Name: %-20s | Age: %-3d | Gender: %-6s", getFullName(), age, gender);
        
    }
}
    

