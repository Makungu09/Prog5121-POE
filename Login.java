/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.part1poe;

/**
 *
 * @author Student
 */
public class Login {

    public boolean checkUserName(String username){
        return username.contains("_") && username.length() <= 10;
    }

    public boolean checkPasswordComplexity(String password){
        return password.length() >= 8 &&
               password.matches(".*[A-Z].*") &&
               password.matches(".*[a-z].*") &&
               password.matches(".*\\d.*") &&
               password.matches(".*[!@#$%^&*(),.?\":{}|<>].*");
    }

    public boolean checkCellPhoneNumber(String phone){
        if (phone.length() != 12) return false;

        return phone.startsWith("+27") &&
               Character.isDigit(phone.charAt(3));
    }

    public String registerUser(String username, String password, String phone){
        if(checkUserName(username) && checkPasswordComplexity(password) && checkCellPhoneNumber(phone)){
            return "User is successfully registered";
        } else {
            return "User registration failed";
        }
    }

    public boolean loginUser(String username, String password, String storedUsername, String storedPassword){
        return username.equals(storedUsername) && password.equals(storedPassword);
    }

    public String returnLoginStatus(String username, String password, String storedUsername, String storedPassword){
        if(loginUser(username, password, storedUsername, storedPassword)){
            return "A successful login";
        } else {
            return "A failed login";
        }
    }
}