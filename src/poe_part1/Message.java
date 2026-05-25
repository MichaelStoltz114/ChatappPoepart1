/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poe_part1;

import org.json.JSONObject ;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class Message {
    private static int totalMessages = 0;
    public String generateMessageID() {
        Random rand = new Random();
        long num = (long)(rand.nextDouble()* 1_000_000_000L);
        return String.valueOf(num);
    }
    
    public boolean checkMessageID(String id) {
        return id.length() <= 10;
    }
    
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
    
    public String createMessageHash(String id, int num, String message) {
        String[] words = message.split(" ");
        String first = words[0];
        String last = words[words.length - 1];
        return (id.substring(0, 2) + ":" + num + ":" + first + last). toUpperCase();
    }
    
    public String sentMessage(int choice) {
        switch (choice) {
            case 1:
                totalMessages++;
                return "Message successfully sent.";
            case 2:
                return "Press 0 to delete the message.";
            case 3:
                return "Message successfully stored.";
            default:
                return "Invalid option.";
        }
    }
    
    public int returnTotalMessages() {
        return totalMessages;
    }
    
    public void storeMessage(String id, String recipient, String message, String hash) {
        JSONObject obj = new JSONObject();
        obj.put("MessageID", id);
        obj.put("hash", hash);
        obj.put("Recipient", recipient);
        obj.put("Message", message);
        
        try (FileWriter file = new FileWriter("message.json", true)) {
            file.write(obj.toString() + "/n");
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    
}
