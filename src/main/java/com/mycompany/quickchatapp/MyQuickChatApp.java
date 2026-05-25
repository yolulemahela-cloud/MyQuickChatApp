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

    public static void main(String[] args, String text, int act) {
     Scanner input = new Scanner(System.in);
     login login = new login();
     
     
     //Declareing variables
     String name;
     String surname;
     String username;
     String password;
     String message;
     String storeMessage;
     String RecipientNumber;
     String cellphoneNumber;
     String messageContent;
     String messageHash;
     int totalMessages; 
     int maxMessages = 0;
     int messageCount = 0;
     int messageCountSent = 0;
     boolean checkMessagesID;
     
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
     
        //Check if the useris successfully logged in
        if(loginUsername.equals(username) && loginPassword.equals(password)){
            System.out.println("Welcome to QuickChat.");
          System.out.println("Please enter how many messages you wish to enter ");
          maxMessages = input.nextInt();
        }
     boolean keepRunning = true;   
     
        while (true){
          // Numeric menu options display
            System.out.println("\nPlease select an option");
            System.out.println("1) Send messages.");
            System.out.println("2) Show recently sent messages.");
            System.out.println("3) Quit");
         
            //message object
            Message newMessage = new Message(0);
            Message.setRecipient(messageRecipientNumber);
            Message.setMessage(text);
            Message.MessageID;
            message.createHash(messageCount);
            
            int option = input.nextInt();
            if(option == 1){
                //Checking if user has reached the limit set earlier
               if(messageCount >= maxMessages){
                   System.out.println("Limit reached. You cannot enter more messages than" + maxMessages);
               } else{
                   System.out.println("Enter the recipient cellphone number");
                   cellphoneNumber = input.nextLine();
                   
                   System.out.println("Enter the content of your message");
                   messageCount = input.nextInt();
                   
                   if(Message.checkMessageID() && message.checkRecipientNumber()){
                       System.out.println("Message sent");
                       System.out.println("result");
                   } else {
                       System.out.println("Message validation failed");
                      
                       System.out.println("ID verification status " + message.checkmessageID());
                       System.out.println("Cellphone format result " + message.checkRecipientNumber());
                   
                       //Menu options
                       System.out.println("What would you like to do with this message");
                       System.out.println("Press 1 to send the message");
                       System.out.println("Press 2 to diregard the message");
                       System.out.println("Press 3 to store the message to send later");
                       int choice;
                       
                       //Process choice
                       String result = message.sentMessage(choice);
                       System.out.println("Result");
                       
                       if(act == 1){
                            messageHandler.addSentMessage(message);
                            message.storeMessage();
                            messageCount++;
                       } else if{ (choice == 2){
                           System.out.println("Message deleted");
                       } else if (choice == 3){
                           System.out.println("Message stored");
                       }
                       //Showing of all the details
                       System.out.println("---------Message Data Summary------");
                       System.out.println("Message ID: " + message.checkMessageID());
                       System.out.println(" Message Hash: " + message.checkMessageHash());
                       System.out.println("Cellpone Number: " + cellphoneNumber);
                       System.out.println("Message text: " + text);
                       System.out.println("-----------------------");
                       
                       //Increasing the message counter
                        messageCount++;
                   }
                       
               }       
                 
               System.out.println("Coming Soon");
                 break;
                 
                 System.out.println("Exiting program......");
                 String sentMessages = " ";
                 System.out.println("Total acccumulated messages sent during run: " + messageCountSent);
                 System.out.println("Goodbye!");
                 input.close();
                 return;
                 
                 default:
                System.out.println("Invalid option selection pattern. Please choose 1, 2 or 3.");
                 break;
            }
            }
              }
        }

    private static class messageHandler {

        private static void addSentMessage(String message) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        public messageHandler() {
        }
    }
            
        } else {
            System.out.println("Application locked. Access denied due to incorrect login credentials.");
    }

}
    

  

