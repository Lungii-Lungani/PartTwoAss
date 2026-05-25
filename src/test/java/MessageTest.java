package com.mycompany.chatappklaar;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MessageTest {

    @Test
    public void testMessageSuccess() {

        String result = Message.validateMessage("Orlando Pirates is the best team in South Africa NTSHEPE.");
        assertEquals("Message ready to send.", result);
    }

    @Test
    public void testMessageFailure() {

        String longMessage = "a".repeat(260);
        String result = Message.validateMessage(longMessage);
        assertEquals("Message exceeds 250 characters by 10; please reduce the size.", result);
    }

    @Test
    public void testRecipientSuccess() {

        String result = Message.checkRecipientCell("+27662136499");
        assertEquals("Cell phone number successfully captured.", result);
    }

    @Test
    public void testRecipientFailure() {

        String result = Message.checkRecipientCell("0662136499");
        assertEquals("Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.", result);
    }

    @Test
    public void testMessageID() {

        boolean result = Message.checkMessageID("1234567890");
        assertTrue(result);
    }

    @Test
    public void testMessageHash() {

        String result = Message.createMessageHash("0012345678", 0, "Pirates won the league");
        assertEquals("00:0:PIRATESLEAGUE", result);
    }

    @Test
    public void testSendMessage() {

        String result = Message.sentMessage(1);
        assertEquals("Message successfully sent.", result);
    }

    @Test
    public void testDiscardMessage() {

        String result = Message.sentMessage(2);
        assertEquals("Press 0 to delete the message.", result);
    }

    @Test
    public void testStoreMessage() {

        String result = Message.sentMessage(3);
        assertEquals("Message successfully stored.", result);
    }
}