/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quickchatapp;
import java.util.Scanner;
/**
 *
 * @author ST10536853
 */
public class QuickChatApp {

    public static void main(String[] args) {
     Scanner input = new Scanner(System.in);
     login login = new login();
     
     
     //Declareing variables
     String name;
     String surname;
     String username;
     String password;
     String cellphoneNumber;
     
     //inputs
        System.out.println("Enter your name");
        name = input.nextLine();
        System.out.println("Enter your surname");
        surname = input.nextLine();
        System.out.println("Create a username");
        username = input.nextLine();
       
     //Validate
     if(login.checkusername(username)){
         System.out.println("Username successfully captured");
     }else{System.out.println("Username is not correctly formatted; please ensure that your username contains an underscore more thanfive characters in length.");
    }
   //Prompt user to enter their details
        System.out.println("Enter your password");
     password = input.nextLine();
     
     //validate
     if(login.checkPasswordComplexity(password)){
         System.out.println("Password successfully captured."); 
     }else {
         System.out.println("Password is not correctly formatted, please ensure that the pasword contains at least eight characters, a capital letter, a number and a special character.");
     }  
     
     System.out.println("Enter your cellphone number");
      cellphoneNumber = input.nextLine();
      
      //validate
      if(login.checkcellphoneNumber(cellphoneNumber)){
          System.out.println("Cellphone number successfully added");
     }else{
          System.out.println("Cellphone not correctly formatted or does not contain international code");
      }
    
      //Display the registration status
        System.out.println(login.registrationUser(name,surname,username,password,cellphoneNumber));
        
        //Declare temporary variables to allow user to login
        String loginUsername, loginPassword;
        
        System.out.println("**********LOGIN************");
        
        System.out.println("Please enter your login username");
        loginUsername = input.nextLine();
        System.out.println("Please enter your login password");
        loginPassword = input.nextLine();
        
        System.out.println(login.returnLoginStatus(name, surname, username, password, loginUsername, loginPassword));
     
    }

}
    

  

