/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package easykanbanapp;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author khumo
 */
public class LoginTest {
    @Test
    public void checkUserName_Valid() {
        Login test1 = new Login();
        assertTrue(test1.checkUserName("kyl_1"));
    }

    @Test
    public void checkUserName_Invalid() {
        Login test1 = new Login();
        assertFalse(test1.checkUserName("kyle!!!!!!!"));
    }

    @Test
    public void checkPasswordComplexity_Valid() {
        Login test1 = new Login();
        assertTrue(test1.checkPasswordComplexity("Ch&&sec@ke99!"));
    }

    @Test
    public void checkPasswordComplexity_Invalid() {
        Login test1 = new Login();
        assertFalse(test1.checkPasswordComplexity("password"));
    }

    @Test
    public void registerUser_Valid() {
        Login test1 = new Login();
        assertEquals("Username successfully captured\nPassword successfully captured\n", test1.registerUser("Ch&&sec@ke99!", "kyl_1"));
    }

    @Test
    public void registerUser_InvalidUsername() {
        Login test1 = new Login();
        assertEquals("Username is not correctly formatted, please ensure that your username contains an underscore and is no more than 5 characters in length.\n", test1.registerUser("Ch&&sec@ke99!", "kyle!!!!!!!"));
    }

    @Test
    public void registerUser_InvalidPassword() {
        Login test1 = new Login();
        assertEquals("Password is not correctly formatted, please ensure that the password contains at least 8 characters, a capital letter, a number, and a special character.\n", test1.registerUser("password", "kyl_1"));
    }

    @Test
    public void loginUser_Successful() {
        Login test1 = new Login();
        assertTrue(test1.loginUser("kyl_1", "kyl_1", "Ch&&sec@ke99!", "Ch&&sec@ke99!"));
    }

    @Test
    public void loginUser_Failed() {
        Login test1 = new Login();
        assertFalse(test1.loginUser("kyl_1", "kyl", "Ch&&sec@ke99!", "password"));
    }
}
