/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.part1poe;

import java.util.ArrayList;
/**
 *
 * @author Student
 */
        
import java.util.ArrayList; 

import java.io.*; 

import java.nio.file.Files; 

import java.nio.file.Paths; 

 

public class MessageManager { 

     

    // 5 arrays required by rubric 

    private ArrayList<Message> sentMessages = new ArrayList<>(); 

    private ArrayList<Message> disregardedMessages = new ArrayList<>(); 

    private ArrayList<Message> storedMessages = new ArrayList<>(); 

    private ArrayList<String> messageHashes = new ArrayList<>(); 

    private ArrayList<String> messageIDs = new ArrayList<>(); 

     

    public MessageManager() { 

        loadStoredMessagesFromFile(); // Load on startup for Part 3 

    } 

     

    public void addMessage(Message msg) { 

        messageHashes.add(msg.getMessageHash()); 

        messageIDs.add(msg.getMessageID()); 

         

        switch (msg.getFlag()) { 

            case "Sent": sentMessages.add(msg); break; 

            case "Stored":  

                storedMessages.add(msg);  

                saveStoredMessagesToFile();  

                break; 

            case "Disregard": disregardedMessages.add(msg); break; 

        } 

    } 

     

    // === FILE SAVE/LOAD - No external JAR needed === 

    public void saveStoredMessagesToFile() { 

        try (PrintWriter writer = new PrintWriter("storedMessages.txt")) { 

            for (Message msg : storedMessages) { 

                writer.println(msg.getMessageID() + "," + msg.getMessageHash() + ","  

                             + msg.getRecipient() + "," + msg.getFlag() + "," + msg.getMessage()); 

            } 

        } catch (Exception e) { 

            System.out.println("Error saving: " + e.getMessage()); 

        } 

    } 

     

    public void loadStoredMessagesFromFile() { 

        try (BufferedReader reader = new BufferedReader(new FileReader("storedMessages.txt"))) { 

            String line; 

            while ((line = reader.readLine())!= null) { 

                String[] parts = line.split(",", 5); 

                Message msg = new Message(parts[2], parts[4], parts[3], parts[0], parts[1]); 

                storedMessages.add(msg); 

                messageHashes.add(msg.getMessageHash()); 

                messageIDs.add(msg.getMessageID()); 

            } 

        } catch (Exception e) { 

            // File doesn't exist yet - normal on first run 

        } 

    } 

     

    // === MENU 4: a-f METHODS === 

     

    // a. Display sender and recipient of all stored messages 

    public String displayStoredSendersRecipients() { 

        if (storedMessages.isEmpty()) return "No stored messages."; 

        String result = "Stored Messages - Recipients:\n"; 

        for (Message msg : storedMessages) { 

            result += msg.getRecipient() + "\n"; 

        } 

        return result; 

    } 

     

    // b. Display the longest stored message 

    public String displayLongestStoredMessage() { 

        if (storedMessages.isEmpty()) return "No stored messages."; 

        Message longest = storedMessages.get(0); 

        for (Message msg : storedMessages) { 

            if (msg.getMessage().length() > longest.getMessage().length()) { 

                longest = msg; 

            } 

        } 

        return longest.getMessage(); 

    } 

     

    // c. Search for message ID and display recipient + message 

    public String searchByMessageID(String id) { 

        for (Message msg : storedMessages) { 

            if (msg.getMessageID().equals(id)) { 

                return "Recipient: " + msg.getRecipient() + "\nMessage: " + msg.getMessage(); 

            } 

        } 

        return "Message ID not found."; 

    } 

     

    // d. Search all messages for a particular recipient 

    public String searchByRecipient(String recipient) { 

        String result = ""; 

        for (Message msg : storedMessages) { 

            if (msg.getRecipient().equals(recipient)) { 

                result += msg.getMessage() + "\n"; 

            } 

        } 

        return result.isEmpty()? "No messages for that recipient." : result.trim(); 

    } 

     

    // e. Delete message using message hash - THIS IS THE MISSING METHOD 

    public String deleteByHash(String hash) { 

        for (int i = 0; i < storedMessages.size(); i++) { 

            if (storedMessages.get(i).getMessageHash().equals(hash)) { 

                String deletedMsg = storedMessages.get(i).getMessage(); 

                storedMessages.remove(i); 

                messageHashes.remove(hash); 

                saveStoredMessagesToFile(); 

                return "Message: \"" + deletedMsg + "\" successfully deleted."; 

            } 

        } 

        return "Message hash not found."; 

    } 

     

    // f. Display report of all stored messages 

    public String displayReport() { 

        if (storedMessages.isEmpty()) return "No stored messages."; 

        String report = "STORED MESSAGES REPORT\n"; 

        report += "--------------------------------------------------\n"; 

        for (Message msg : storedMessages) { 

            report += "Message Hash: " + msg.getMessageHash() + "\n"; 

            report += "Recipient: " + msg.getRecipient() + "\n"; 

            report += "Message: " + msg.getMessage() + "\n"; 

            report += "--------------------------------------------------\n"; 

        } 

        return report; 

    } 

     

    // Getters for unit tests 

    public ArrayList<Message> getSentMessages() { return sentMessages; } 

    public ArrayList<Message> getStoredMessages() { return storedMessages; } 

    public ArrayList<Message> getDisregardedMessages() { return disregardedMessages; } 

    public ArrayList<String> getMessageHashes() { return messageHashes; } 

    public ArrayList<String> getMessageIDs() { return messageIDs; } 

}