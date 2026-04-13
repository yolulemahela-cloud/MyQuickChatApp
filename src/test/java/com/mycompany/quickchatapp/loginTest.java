/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.quickchatapp;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


/**
 *
 * @author Student
 */
public class loginTest {
    
    public loginTest() {
    }

    

    /** 
     * Test of checkUsername method, of class login.
     */
    @Test
    public void testCheckUsername() {
        System.out.println("checkUsername");
        String username = "yolz_";
        login instance = new login();
        boolean expResult = true;
        boolean result = instance.checkusername(username);
        assertEquals(expResult, result);
        }

    /**
     * Test of checkcellphoneNumber method, of class login.
     */
    @Test
    public void testCheckcellphoneNumber() {
        System.out.println("checkcellphoneNumber");
        String cellphoneNumber = "0721190804";
        login instance = new login();
        boolean expResult = true;
        boolean result = instance.checkcellphoneNumber(cellphoneNumber);
        assertEquals(expResult, result);
     }

    /**
     * Test of registrationUser method, of class login.
     */
    @Test
    public void testRegistrationUser() {
        System.out.println("registrationUser");
        String name = "Yolule";
        String surname = "Mahela";
        String username = "yolz_";
        String password = "Password#77";
        String cellphoneNumber = "0721190804";
        login instance = new login();
        String expResult = "User successfully registered";
        String result = instance.registrationUser(name, surname, username, password, cellphoneNumber);
        assertEquals(expResult, result);
        }

    /**
     * Test of loginUser method, of class login.
     */
    @Test
    public void testLoginUser() {
        System.out.println("loginUser");
        String username = "yolz_";
        String password = "Password#77";
        String loginUsername = "yolz_";
        String loginPassword = "Password#77";
        login instance = new login();
        boolean expResult = true;
        boolean result = instance.loginUser(username, password, loginUsername, loginPassword);
        assertEquals(expResult, result);
       
    }

    /**
     * Test of checkPasswordComplexity method, of class login.
     */
    @Test
    public void testCheckPasswordComplexity() {
        System.out.println("checkPasswordComplexity");
        String password = "Password#77";
        login instance = new login();
        boolean expResult = true;
        boolean result = instance.checkPasswordComplexity(password);
        assertEquals(expResult, result);
       
    }
    
}
