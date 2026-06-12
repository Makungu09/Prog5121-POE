/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.part1poe;

/**
 *
 * @author Student
 */

import java.nio.file.Files;
import java.nio.file.Paths;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

 

public class MessageManagerTest { 

     private MessageManager setupTestData() { 

        try { Files.deleteIfExists(Paths.get("storedMessages.json")); } catch (Exception e) {} 

        MessageManager manager = new MessageManager(); 

        manager.addMessage(new Message("+27834557896", "Did you get the cake?", "Sent", "1234567890", "12:1:DIDCake")); 

        manager.addMessage(new Message("+27838884567", "Where are you? You are late! I have asked you to be on time.", "Stored", "2345678901", "23:2:WHERETime")); 

        manager.addMessage(new Message("+27834484567", "Yohoooo, I am at your gate.", "Disregard", "3456789012", "34:3:YOHOGate")); 

        manager.addMessage(new Message("0838884567", "It is dinner time!", "Sent", "4567890123", "45:4:ITDinner")); 

        manager.addMessage(new Message("+27838884567", "Ok, I am leaving without you.", "Stored", "5678901234", "56:5:OKYou")); 

        return manager; 

    } 

     

    @Test 

    public void testArraysCorrectlyPopulated() { 

        MessageManager manager = setupTestData(); 

        assertEquals(2, manager.getSentMessages().size()); 

        assertEquals(2, manager.getStoredMessages().size()); 

        assertEquals(1, manager.getDisregardedMessages().size()); 

    } 

     

    @Test 

    public void testDisplayLongestStoredMessage() { 

        MessageManager manager = setupTestData(); 

        String expected = "Where are you? You are late! I have asked you to be on time."; 

        assertEquals(expected, manager.displayLongestStoredMessage()); 

    } 

     

    @Test 

    public void testSearchByRecipient() { 

        MessageManager manager = setupTestData(); 

        String result = manager.searchByRecipient("+27838884567"); 

        assertTrue(result.contains("Where are you? You are late!")); 

        assertTrue(result.contains("Ok, I am leaving without you.")); 

    } 

     

    @Test 

    public void testSearchByMessageID() { 

        MessageManager manager = setupTestData(); 

        String result = manager.searchByMessageID("4567890123"); 

        assertTrue(result.contains("It is dinner time!")); 

    } 

     

    @Test 

    public void testDeleteByHash() { 

        MessageManager manager = setupTestData(); 

        String result = manager.deleteByHash("23:2:WHERETime"); 

        assertEquals("Message: \"Where are you? You are late! I have asked you to be on time.\" successfully deleted.", result); 

        assertEquals(1, manager.getStoredMessages().size()); 

    } 

     

    @Test 

    public void testReadJSONFileAndDisplayReport() { 

        setupTestData(); // Saves to JSON 

        MessageManager newManager = new MessageManager(); // Loads from JSON 

        String report = newManager.displayReport(); 

        assertTrue(report.contains("Message Hash: 23:2:WHERETime")); 

        assertTrue(report.contains("Recipient: +27838884567")); 

    } 

}
