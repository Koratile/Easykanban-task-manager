/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package easykanbanapp;

/**
 *
 * @author khumo
 */
public class Login {
    // Check if the username meets the required criteria
    public static boolean checkUserName(String username) {
        return username.contains("_") && username.length() <= 5;
    }

    // Check if the password meets the required complexity
    public static boolean checkPasswordComplexity(String password) {
        return password.length() >= 8 &&
               password.matches(".*[A-Z].*") &&
               password.matches(".*[0-9].*") &&
               password.matches(".*[!@#$%^&*()].*");
    }

    // Register user by checking the username and password
    public static String registerUser(String password, String username) {
        boolean isUsernameValid = checkUserName(username);
        boolean isPasswordValid = checkPasswordComplexity(password);

        if (isUsernameValid && isPasswordValid) {
            return "Username and password are valid.";
        } else if (!isUsernameValid) {
            return "Username is not correctly formatted.";
        } else {
            return "Password is not correctly formatted.";
        }
    }

    // Check if login credentials match
    public static boolean loginUser(String loginUsername, String registeredUsername, String loginPassword, String registeredPassword) {
        return loginUsername.equals(registeredUsername) && loginPassword.equals(registeredPassword);
    }

    // Return the login status message
    public static String returnLoginStatus(boolean loginStatus, String firstName, String lastName) {
        if (loginStatus) {
            return "Welcome " + firstName + " " + lastName + "! You have successfully logged in.";
        } else {
            return "Username or password incorrect. Please try again.";
        }
    }
}