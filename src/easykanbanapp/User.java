/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package easykanbanapp;

/**
 *
 * @author khumo
 */
public class User {
    // Private fields for user details
    private final String username;
    private final String password;
    private final String firstName;
    private final String lastName;

    // Constructor to initialize user details
    public User(String username, String password, String firstName, String lastName) {
        this.username = username;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    // Getter method for username
    public String getUsername() {
        return username;
    }

    // Getter method for password
    public String getPassword() {
        return password;
    }

    // Getter method for first name
    public String getFirstName() {
        return firstName;
    }

    // Getter method for last name
    public String getLastName() {
        return lastName;
    }
}

    

