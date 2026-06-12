/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poe_part1;

import org.json.JSONObject ;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

// this class handles all message related functions
public class Message {
    private static int totalMessages = 0;
    // to keep track of total number of sent messages
    public static ArrayList<String> sentMessages = new ArrayList<>();
    public static ArrayList<String> disregardedMessages = new ArrayList<>();
    public static ArrayList<String> messageHashes = new ArrayList<>();
    public static ArrayList<String> messageIDs = new ArrayList<>();
    public static ArrayList<String> storedMessages = new ArrayList<>();
    
    // generates a unique random message ID
    public String generateMessageID() {
        Random rand = new Random();
        long num = (long)(rand.nextDouble()* 1_000_000_000L);
        return String.valueOf(num);
    }
    
    // to validate that the message ID is not longer than 10 numbers
    public boolean checkMessageID(String id) {
        return id.length() <= 10;
    }
    
    // to validate cell number for the recipient
    public String checkRecipientCell(String number) {
        if (number.startsWith("+") && number.length() <= 12){
            return "Cellphone number is successfully captured.";
        }
            else {
                    return "Cellphone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
                    }
        }
    
    
    public String validateMessageLength(String message) {
        if (message.length() <= 250) {
            return "Message ready to send.";
        }
        else {
            int excess = message.length() - 250;
            return "Message exceeds 250 characters by " + excess + "; please reduse the number of characters.";
        }
    }
    //creates a hash using the message ID
    public String createMessageHash(String id, int num, String message) {
        String[] words = message.split(" ");
        String first = words[0];
        String last = words[words.length - 1];
        return (id.substring(0, 2) + ":" + num + ":" + first + last). toUpperCase();
    }
    
    // Processes the user's choice to send
    public String sentMessage(int choice, String id, String recipient, String message, String hash) {
        switch (choice) {
            case 1:
                totalMessages++;
                sentMessages.add("Recipient: " + recipient + "Message: " + message);
                messageHashes.add(hash);
                messageIDs.add(id);
                return "Message successfully sent.";
            case 2:
                disregardedMessages.add("Recipient: " + recipient + "Message: " + message);
                return "Press 0 to delete the message.";
            case 3:
                storeMessage(id ,recipient, message, hash);
                storedMessages.add("Recipient: " + recipient + "Message: " + message);
                return "Message successfully stored.";
            default:
                return "Invalid option.";
        }
    }
    
    // Return the total number of messages sent
    public int returnTotalMessages() {
        return totalMessages;
    }
    
    // stores in json file
    public void storeMessage(String id, String recipient, String message, String hash) {
        JSONObject obj = new JSONObject();
        obj.put("MessageID", id);
        obj.put("hash", hash);
        obj.put("Recipient", recipient);
        obj.put("Message", message);
        
        try (FileWriter file = new FileWriter("message.json", true)) {
            file.write(obj.toString() + "\n");
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }
    // finds and returns the longest message
    public String getLongestMessage() {
        ArrayList<String> allMessages = new ArrayList<>();
        allMessages.addAll(sentMessages);
        allMessages.addAll(storedMessages);
        
        if (allMessages.isEmpty()) {
            return "No message found.";
        }
        
        String longest = "";
        for (String msg : allMessages) {
            if (msg.length() > longest.length()) {
                longest = msg;
            }
        }
        return longest;
    }
    
    //search for a message using its unique ID
    public String searchByMessageID(String id) {
        for (int i = 0; i < messageIDs. size(); i++) {
            if (messageIDs.get(i).equals(id)) {
                if (i < sentMessages. size()) {
                return sentMessages.get(i);
                } else {
                    return storedMessages.get(i - sentMessages.size());
                }
            }
        }
        return "Message ID not found.";
    }
    // to search for the specific repients number
    public String searchByRecipient(String recipient) {
        StringBuilder result = new StringBuilder();
        ArrayList<String> allMessages = new ArrayList<>();
        allMessages.addAll(sentMessages);
        allMessages.addAll(storedMessages);
        
        for (String msg : allMessages) {
            if (msg.contains(recipient)) {
                result.append(msg).append("\n");
            }
        }
        return result.length() > 0 ? result.toString() : "no messages found for recient.";
    }
    // deletes a message using its hash value
    public String deleteMessage(String hash) {
        for (int i = 0; i < messageHashes.size(); i++) {
            if (messageHashes.get(i).equals(hash)) {
                String deleted;
                if (i < sentMessages.size()) {
                    deleted = sentMessages.remove(i);
                } else {
                    deleted = storedMessages.remove(i - sentMessages.size());
                }
                messageHashes.remove(i);
                messageIDs.remove(i);
                return "Message: \"" + deleted + "\" successfully deleted.";
            }
        }
        return "Hash not found";
    }
    
    //display a report containing all sent and stored message
    public String displayReport() {
        if (sentMessages.isEmpty() && storedMessages.isEmpty()) {
            return "no messages to display.";
        }
        
        StringBuilder report = new StringBuilder();
        report.append("\n=== MESSAGE REPORT ===\n");
        
        ArrayList<String> allMessages = new ArrayList<>();
        allMessages.addAll(sentMessages);
        allMessages.addAll(storedMessages);
        
        for (int i = 0; i < allMessages.size(); i++) {
            report.append("\nMessage ").append(i + 1).append(":\n");
            report.append("Hash: ").append(i < messageHashes.size() ? messageHashes.get(i) : "N/A").append("\n");
            report.append(allMessages.get(i)).append("\n");
            report.append("---");
        }
        return report.toString();
    }
    public static ArrayList<String> getSentMessages() {
        return sentMessages;
    }
    public static ArrayList<String> getDisregerdedMessages() {
        return disregardedMessages;   
    }
    public static ArrayList<String> getStoredMessages() {
        return storedMessages;
    }
    public static ArrayList<String> getMessageHashes() {
        return messageHashes;
    }
    public static ArrayList<String> getMessageIDs() {
        return messageIDs;
    }

    
}
