/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package poe_part1;

import java.util.ArrayList;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Intel Ultra
 */
public class MessageTest {
    
    public MessageTest() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
    }
    
    @After
    public void tearDown() {
    }

    /**
     * Test of generateMessageID method, of class Message.
     */
    @Test
    public void testGenerateMessageID() {
        System.out.println("generateMessageID");
        Message instance = new Message();
        String expResult = "";
        String result = instance.generateMessageID();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of checkMessageID method, of class Message.
     */
    @Test
    public void testCheckMessageID() {
        System.out.println("checkMessageID");
        String id = "";
        Message instance = new Message();
        boolean expResult = false;
        boolean result = instance.checkMessageID(id);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of checkRecipientCell method, of class Message.
     */
    @Test
    public void testCheckRecipientCell() {
        System.out.println("checkRecipientCell");
        String number = "";
        Message instance = new Message();
        String expResult = "";
        String result = instance.checkRecipientCell(number);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of validateMessageLength method, of class Message.
     */
    @Test
    public void testValidateMessageLength() {
        System.out.println("validateMessageLength");
        String message = "";
        Message instance = new Message();
        String expResult = "";
        String result = instance.validateMessageLength(message);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of createMessageHash method, of class Message.
     */
    @Test
    public void testCreateMessageHash() {
        System.out.println("createMessageHash");
        String id = "";
        int num = 0;
        String message = "";
        Message instance = new Message();
        String expResult = "";
        String result = instance.createMessageHash(id, num, message);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of sentMessage method, of class Message.
     */
    @Test
    public void testSentMessage() {
        System.out.println("sentMessage");
        int choice = 0;
        Message instance = new Message();
        String expResult = "";
        String result = instance.sentMessage(choice);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of returnTotalMessages method, of class Message.
     */
    @Test
    public void testReturnTotalMessages() {
        System.out.println("returnTotalMessages");
        Message instance = new Message();
        int expResult = 0;
        int result = instance.returnTotalMessages();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of storeMessage method, of class Message.
     */
    @Test
    public void testStoreMessage() {
        System.out.println("storeMessage");
        String id = "";
        String recipient = "";
        String message = "";
        String hash = "";
        Message instance = new Message();
        instance.storeMessage(id, recipient, message, hash);
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of getLongestMessage method, of class Message.
     */
    @Test
    public void testGetLongestMessage() {
        System.out.println("getLongestMessage");
        Message instance = new Message();
        String expResult = "";
        String result = instance.getLongestMessage();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of searchByMessageID method, of class Message.
     */
    @Test
    public void testSearchByMessageID() {
        System.out.println("searchByMessageID");
        String id = "";
        Message instance = new Message();
        String expResult = "";
        String result = instance.searchByMessageID(id);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of searchByRecipient method, of class Message.
     */
    @Test
    public void testSearchByRecipient() {
        System.out.println("searchByRecipient");
        String recipient = "";
        Message instance = new Message();
        String expResult = "";
        String result = instance.searchByRecipient(recipient);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of deleteMessage method, of class Message.
     */
    @Test
    public void testDeleteMessage() {
        System.out.println("deleteMessage");
        String hash = "";
        Message instance = new Message();
        String expResult = "";
        String result = instance.deleteMessage(hash);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of displayReport method, of class Message.
     */
    @Test
    public void testDisplayReport() {
        System.out.println("displayReport");
        Message instance = new Message();
        String expResult = "";
        String result = instance.displayReport();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of getSentMessages method, of class Message.
     */
    @Test
    public void testGetSentMessages() {
        System.out.println("getSentMessages");
        ArrayList<String> expResult = null;
        ArrayList<String> result = Message.getSentMessages();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
    
    }

    /**
     * Test of getDisregerdedMessages method, of class Message.
     */
    @Test
    public void testGetDisregerdedMessages() {
        System.out.println("getDisregerdedMessages");
        ArrayList<String> expResult = null;
        ArrayList<String> result = Message.getDisregerdedMessages();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of getStoredMessages method, of class Message.
     */
    @Test
    public void testGetStoredMessages() {
        System.out.println("getStoredMessages");
        ArrayList<String> expResult = null;
        ArrayList<String> result = Message.getStoredMessages();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of getMessageHashes method, of class Message.
     */
    @Test
    public void testGetMessageHashes() {
        System.out.println("getMessageHashes");
        ArrayList<String> expResult = null;
        ArrayList<String> result = Message.getMessageHashes();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of getMessageIDs method, of class Message.
     */
    @Test
    public void testGetMessageIDs() {
        System.out.println("getMessageIDs");
        ArrayList<String> expResult = null;
        ArrayList<String> result = Message.getMessageIDs();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        
    }
    
}
