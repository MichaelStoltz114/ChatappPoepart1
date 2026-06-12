/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poe_part1;

import java.util.Scanner;

//The class that runs the program 
public class MainApp {
   
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        Login system = new Login();
        Message message = new Message();
        //Loops to keep the program running
        while (true) {
            //For displaying menu options
            System.out.println("\n=== MENU ===");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            
            int choice = input.nextInt();//Get user choice
            input.nextLine();//Fix newline issue
            
            switch (choice) {
                
                case 1:
                    //REGISTER
        
        System.out.println("=== REGISTER===");
        
        //Gets user details
        System.out.print("Username: ");
        String username = input.nextLine();
        
        System.out.print("Password: ");
        String password = input.nextLine();
        
        System.out.print("Phone (+27...): ");
        String phone = input.nextLine();
        
        System.out.print("Firstname: ");
        String firstname = input.nextLine();
        
        System.out.print ("Lastname: ");
        String lastname = input.nextLine();
        
        //Results
        System.out.println(system.registerUser(username, password, phone, firstname, lastname));
        
        break;
        
                case 2:
                    //LOGIN
        
        System.out.println("\n=== LOGIN ===");
        
        //Gets login details
        System.out.print("Username: ");
        String loginUser = input.nextLine();
        
        System.out.print("password: ");
        String loginPass = input.nextLine();
        
        
        
        boolean success = system.loginUserAuth(loginUser, loginPass);
        
        System.out.println(system.returnLoginStatus(success));
        
        break;
        
                case 3:
                    //EXIT
        System.out.println("Goodbye");
        input.close();// Close scanner
        return;//Ends the program
        
                default:
                    System.out.println("Invalid option.");
            
            }
                  //PART2 QUICKCHAT
            System.out.println("/nWelcome to QuickChat.");
            System.out.print("/nHow many messages would you would you like to send? ");
            
            int numMessages = Integer.parseInt(input.nextLine());
            // Track how many messages have been sent
            int messageCount = 0;
            //Keeps the menu running until the user quits
            boolean running = true;
            
            while (running) {
                //Displays the menu
                System.out.println("/n==== Menu ====");
                System.out.println("1. Send Messages");
                System.out.println("2. Show recently sents messages");
                System.out.println("3. Quit");
                System.out.println("4. Stored Messages");
                System.out.print("Choose an option: ");
                int menuChoice = Integer.parseInt(input.nextLine());
                
                switch (menuChoice) {
                    case 1:
                        //Checks if user has thei limits
                        if (messageCount >= numMessages) {
                            System.out.println("You have raeched your message limit.");
                            break;
                        }
                        
                        String msgID = message.generateMessageID();
                        System.out.println("Message ID generated: " + msgID);
                        
                        System.out.print("Enter recipient cell number: ");
                        String recipient = input.nextLine();
                        System.out.println(message.checkRecipientCell(recipient));
                        
                        System.out.print("Enter your message: ");
                        String messageText = input.nextLine();
                        
                        String LengthCheck = message.validateMessageLength(messageText);
                        System.out.println(LengthCheck);
                        
                        // To stop if message is too long
                        if (!LengthCheck.equals("Message ready to send.")) {
                            break;
                        }
                            //To generate the message hash
                            String hash = message.createMessageHash(msgID, messageCount + 1, messageText);
                            System.out.println("/nMessageID: " + msgID);
                            System.out.println("Hash: " + hash);
                            System.out.println("Recipient: " + recipient);
                            System.out.println("Message: " + messageText);
                            
                            System.out.println("/n1. Send message");
                            System.out.println("2. Discard message");
                            System.out.println("3. Store message");
                            System.out.println("Choose:");
                            int option = Integer.parseInt(input.nextLine());
                            
                            System.out.println(message.sentMessage(option, msgID, recipient, messageText, hash));
                            // If stored, save to JSON file
                            if (option ==3) {
                                message.storeMessage(msgID, recipient, messageText, hash);
                            }
                                // Increment count if message was sent
                                if (option == 1) {
                                    messageCount++;
                                }
                                // Display total once all messages have been sent
                                if (messageCount == numMessages) {
                                    System.out.println("/nTotal sent: " + message.returnTotalMessages());                                
                                }
                                break;
                                
                                case 2:
                                    //When feature is in development
                                System.out.println("coming soon. ");
                                break;
                                
                                case 3:
                                    // When user choses to quit
                                running = false;
                                System.out.println("Goodbye!");
                                break;
                                
                                case 4:
                    boolean inStoredMenu = true;
                    while (inStoredMenu) {
                        System.out.println("\n=== Stored Messages Menu ===");
                        System.out.println("a. Display all stored messages");
                        System.out.println("b. Display longest message");
                        System.out.println("c. Search by message ID");
                        System.out.println("d. Search by recipient");
                        System.out.println("e. Delete message by hash");
                        System.out.println("f. Display report");
                        System.out.println("g. Back to main menu");
                        System.out.print("Choose: ");
                        String subChoice = input.nextLine();

                        switch (subChoice) {
                            case "a":
                                System.out.println("\n--- Stored Messages ---");
                                System.out.println(Message.getStoredMessages());
                                break;
                            case "b":
                                System.out.println("\n--- Longest Message ---");
                                System.out.println(message.getLongestMessage());
                                break;
                            case "c":
                                System.out.print("Enter message ID: ");
                                String searchID = input.nextLine();
                                System.out.println(message.searchByMessageID(searchID));
                                break;
                            case "d":
                                System.out.print("Enter recipient number: ");
                                String searchRecipient = input.nextLine();
                                System.out.println(message.searchByRecipient(searchRecipient));
                                break;
                            case "e":
                                System.out.print("Enter message hash: ");
                                String deleteHash = input.nextLine();
                                System.out.println(message.deleteMessage(deleteHash));
                                break;
                            case "f":
                                System.out.println(message.displayReport());
                                break;
                            case "g":
                                inStoredMenu = false;
                                break;
                            default:
                                System.out.println("Invalid option.");
                        }
                    }
                    break;
                                
                                default:
                                    // Handles invalid menu input
                                System.out.println("Invaild option.");
                            }
                            
                        }
                                
                }
            }
        }
    

    

