/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.util.Random;
import java.util.ArrayList;

public class Message {

    private String messageID;
    private int messageNumber;
    private String recipient;
    private String messageContent;
    private String messageHash;

    private static int totalMessages = 0;
    private static int sentCount = 0;
    private static ArrayList<Message> allMessages = new ArrayList<>();
    private static ArrayList<Message> sentMessagesList = new ArrayList<>();

    public Message(String recipient, String messageContent) {
        this.messageID = generateMessageID();
        this.messageNumber = ++totalMessages;
        this.recipient = recipient;
        this.messageContent = messageContent;
        this.messageHash = createMessageHash();
        allMessages.add(this);
    }

    // Method 1: checkMessageID() 
    public boolean checkMessageID() {
        return messageID != null && messageID.length() <= 10;
    }

    // Method 2: checkRecipientCell() 
    public int checkRecipientCell() {
        if (recipient == null) {
            return 0;
        }
        if (recipient.matches("^0[0-9]{9}$")) {
            return 1; // Local format: 0 followed by 9 digits
        } else if (recipient.matches("^\\+27[0-9]{9}$")) {
            return 1; // International format
        }
        return 0;
    }

    // Method 3: createMessageHash()
    public String createMessageHash() {
        if (messageID == null || messageID.length() < 2) {
            return "";
        }

        String firstTwo = messageID.substring(0, 2);
        String[] words = messageContent.trim().split("\\s+");

        String firstWord = words.length > 0 ? words[0].replaceAll("[^a-zA-Z]", "") : "";
        String lastWord = words.length > 0 ? words[words.length - 1].replaceAll("[^a-zA-Z]", "") : "";

        if (firstWord.isEmpty()) {
            firstWord = "NO";
        }
        if (lastWord.isEmpty()) {
            lastWord = "WORDS";
        }

        return (firstTwo + ":" + messageNumber + ":" + firstWord.toUpperCase() + lastWord.toUpperCase());
    }

    // Method 4: SentMessage() 
    public String SentMessage(int choice) {
        switch (choice) {
            case 1: // Send Message
                sentCount++;
                sentMessagesList.add(this);
                return "Message successfully sent.";
            case 2: // Disregard Message
                return "Press 0 to delete message.";
            case 3: // Store Message
                storeMessage(); // Store in JSON
                return "Message successfully stored.";
            default:
                return "Invalid choice.";
        }
    }

    // Method 5: printMessages()
    public String printMessages() {
        StringBuilder sb = new StringBuilder();
        for (Message msg : sentMessagesList) {
            sb.append("Message ID: ").append(msg.messageID).append("\n")
                    .append("Message Hash: ").append(msg.messageHash).append("\n")
                    .append("Recipient: ").append(msg.recipient).append("\n")
                    .append("Message: ").append(msg.messageContent).append("\n")
                    .append("---\n");
        }
        return sb.toString();
    }

    // Method 6: returnTotalMessages()
    public static int returnTotalMessages() {
        return sentCount;
    }

    // Method 7: storeMessage() 
    public void storeMessage() {
        try {
            // Create JSON manually
            String json = String.format(
                    "{\n"
                    + "  \"messageID\": \"%s\",\n"
                    + "  \"messageNumber\": %d,\n"
                    + "  \"recipient\": \"%s\",\n"
                    + "  \"message\": \"%s\",\n"
                    + "  \"messageHash\": \"%s\",\n"
                    + "  \"timestamp\": \"%s\"\n"
                    + "}",
                    messageID, messageNumber, recipient,
                    messageContent.replace("\"", "\\\"").replace("\n", "\\n"),
                    messageHash, java.time.LocalDateTime.now()
            );

            // Create directory
            java.io.File dir = new java.io.File("stored_messages");
            if (!dir.exists()) {
                dir.mkdir();
            }

            // Write to file
            java.io.FileWriter writer = new java.io.FileWriter(
                    "stored_messages/message_" + messageID + ".json"
            );
            writer.write(json);
            writer.close();

        } catch (Exception e) {
            System.err.println("Error storing message: " + e.getMessage());
        }
    }

    // Helper methods
    private String generateMessageID() {
        Random rand = new Random();
        StringBuilder id = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            id.append(rand.nextInt(10));
        }
        return id.toString();
    }

    // Validation methods for unit tests
    public String checkMessageLength() {
        if (messageContent.length() > 250) {
            return "Message exceeds 250 characters by " + (messageContent.length() - 250) + ", please reduce size.";
        }
        return "Message ready to send.";
    }

    public String checkRecipientFormat() {
        if (checkRecipientCell() == 1) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct it.";
        }
    }

    // Getters
    public String getMessageID() {
        return messageID;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessageContent() {
        return messageContent;
    }

    public String getMessageHash() {
        return messageHash;
    }

    public int getMessageNumber() {
        return messageNumber;
    }

    // Get all sent messages
    public static ArrayList<Message> getSentMessages() {
        return sentMessagesList;
    }
}
