/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import org.junit.Test;
import static org.junit.Assert.*;

public class MessageTest {

    @Test
    public void testCheckMessageID() {
        Message msg = new Message("+27718693002", "Test");
        assertTrue(msg.checkMessageID());
    }

    @Test
    public void testCheckRecipientCell() {
        Message msg1 = new Message("+27718693002", "Test");
        assertEquals(1, msg1.checkRecipientCell());

        Message msg2 = new Message("08575975889", "Test");
        assertEquals(1, msg2.checkRecipientCell());
    }

    @Test
    public void testCreateMessageHash() {
        Message msg = new Message("+27718693002", "Hi Mike can you join us for dinner tonight");
        String hash = msg.createMessageHash();
        assertTrue(hash.matches("^\\d{2}:\\d+:HITONIGHT$"));
    }

    @Test
    public void testCheckMessageLength() {
        Message msg = new Message("+27718693002", "Short");
        assertEquals("Message ready to send.", msg.checkMessageLength());
    }

    @Test
    public void testSentMessage() {
        Message msg = new Message("+27718693002", "Test");
        assertEquals("Message successfully sent.", msg.SentMessage(1));
        assertEquals("Press 0 to delete message.", msg.SentMessage(2));
        assertEquals("Message successfully stored.", msg.SentMessage(3));
    }
}
