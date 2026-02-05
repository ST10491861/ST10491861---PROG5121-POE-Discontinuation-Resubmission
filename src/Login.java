/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.util.HashMap;
import java.util.regex.Pattern;

public class Login {

    public static boolean checkUserName(String username) {
        if (username == null || username.isEmpty()) {
            return false;
        }
        return username.contains("_") && username.length() <= 5;
    }

    public static boolean checkPasswordComplexity(String password) {
        if (password == null || password.length() < 8) {
            return false;
        }

        boolean hasUpperCase = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) {
                hasUpperCase = true;
            }
            if (Character.isDigit(c)) {
                hasDigit = true;
            }
            if (!Character.isLetterOrDigit(c) && !Character.isWhitespace(c)) {
                hasSpecial = true;
            }
        }

        return hasUpperCase && hasDigit && hasSpecial;
    }

    public static boolean checkCellPhoneNumber(String cellPhone) {
        if (cellPhone == null || cellPhone.isEmpty()) {
            return false;
        }
        // South African format: +27 followed by 9 digits
        return Pattern.matches("^\\+27[0-9]{9}$", cellPhone);
    }

    public static String registerUser(String username, String password, String cellPhone) {
        if (!checkUserName(username)) {
            return "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.";
        }

        if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted, please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }

        if (!checkCellPhoneNumber(cellPhone)) {
            return "Cell phone number incorrectly formatted or does not contain an international code, please correct the number and try again.";
        }

        return "Registration successful!";
    }

    public static boolean loginUser(String username, String password, HashMap<String, User> users) {
        if (!users.containsKey(username)) {
            return false;
        }
        return users.get(username).getPassword().equals(password);
    }

    public static String returnLoginStatus(boolean loginSuccess, User user) {
        if (loginSuccess) {
            return "Welcome " + user.getFirstName() + ", " + user.getLastName() + " it is great to see you again.";
        }
        return "Username or password incorrect, please try again.";
    }
}
