/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.ArrayList;

public class MessengerApp {

    private HashMap<String, User> users;
    private User currentUser;
    private ArrayList<Message> messages;

    // Frames
    private JFrame loginFrame;
    private JFrame mainMenuFrame;
    private JFrame registerFrame;
    private JFrame sendMessageFrame;

    public MessengerApp() {
        users = new HashMap<>();
        messages = new ArrayList<>();

        // Add test user for quick testing
        users.put("kyl_1", new User("kyl_1", "Ch&sec@ke99!", "+27838968976", "Kyle", "Smith"));

        initializeFrames();
    }

    private void initializeFrames() {
        // Login Frame
        loginFrame = new JFrame("Messenger App - Login");
        loginFrame.setSize(400, 300);
        loginFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        loginFrame.setLocationRelativeTo(null);

        // Main Menu Frame 
        mainMenuFrame = new JFrame("QuickChat - Main Menu");
        mainMenuFrame.setSize(500, 400);
        mainMenuFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainMenuFrame.setLocationRelativeTo(null);

        // Register Frame
        registerFrame = new JFrame("Register New Account");
        registerFrame.setSize(500, 500);
        registerFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        registerFrame.setLocationRelativeTo(null);

        // Send Message Frame
        sendMessageFrame = new JFrame("Send Messages");
        sendMessageFrame.setSize(650, 550);
        sendMessageFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        sendMessageFrame.setLocationRelativeTo(null);
    }

    public void showLoginFrame() {
        loginFrame.getContentPane().removeAll();

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Title
        JLabel titleLabel = new JLabel("MESSENGER APPLICATION");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 15));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(titleLabel);
        panel.add(Box.createRigidArea(new Dimension(0, 30)));

        // Register Button
        JButton registerButton = new JButton("Register");
        registerButton.setMaximumSize(new Dimension(200, 40));
        registerButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        registerButton.addActionListener(e -> {
            loginFrame.setVisible(false);
            showRegisterFrame();
        });
        panel.add(registerButton);
        panel.add(Box.createRigidArea(new Dimension(0, 15)));

        // Login Button
        JButton loginButton = new JButton("Login");
        loginButton.setMaximumSize(new Dimension(200, 40));
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginButton.addActionListener(e -> showLoginDialog());
        panel.add(loginButton);
        panel.add(Box.createRigidArea(new Dimension(0, 15)));

        // Exit Button
        JButton exitButton = new JButton("Exit");
        exitButton.setMaximumSize(new Dimension(200, 40));
        exitButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        exitButton.addActionListener(e -> System.exit(0));
        panel.add(exitButton);

        loginFrame.getContentPane().add(panel);
        loginFrame.setVisible(true);
    }

    private void showLoginDialog() {
        JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));

        JTextField usernameField = new JTextField(15);
        JPasswordField passwordField = new JPasswordField(15);

        panel.add(new JLabel("Username:"));
        panel.add(usernameField);
        panel.add(new JLabel("Password:"));
        panel.add(passwordField);

        int result = JOptionPane.showConfirmDialog(loginFrame, panel, "Login",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());

            if (Login.loginUser(username, password, users)) {
                currentUser = users.get(username);
                loginFrame.setVisible(false);
                showMainMenu();
            } else {
                JOptionPane.showMessageDialog(loginFrame,
                        "Username or password incorrect, please try again.",
                        "Login Failed", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void showRegisterFrame() {
        registerFrame.getContentPane().removeAll();

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title
        gbc.gridwidth = 2;
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel titleLabel = new JLabel("REGISTER NEW ACCOUNT");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 15));
        panel.add(titleLabel, gbc);

        // Username
        gbc.gridwidth = 1;
        gbc.gridy++;
        panel.add(new JLabel("Username (must contain an underscore and be no more than 5 characters):"), gbc);
        gbc.gridx = 1;
        JTextField usernameField = new JTextField(20);
        panel.add(usernameField, gbc);
        
        // Password
        gbc.gridx = 0;
        gbc.gridy++;
        panel.add(new JLabel("Password (min 8 chars, must include capital letter, number, and special character):"), gbc);
        gbc.gridx = 1;
        JPasswordField passwordField = new JPasswordField(20);
        panel.add(passwordField, gbc);
        
        // Cell Phone
        gbc.gridx = 0;
        gbc.gridy++;
        panel.add(new JLabel("Cell Phone Number (must include international code):"), gbc);
        gbc.gridx = 1;
        JTextField cellPhoneField = new JTextField(20);
        panel.add(cellPhoneField, gbc);
        
        // First Name
        gbc.gridx = 0;
        gbc.gridy++;
        panel.add(new JLabel("First Name:"), gbc);
        gbc.gridx = 1;
        JTextField firstNameField = new JTextField(20);
        panel.add(firstNameField, gbc);
        
        // Last Name
        gbc.gridx = 0;
        gbc.gridy++;
        panel.add(new JLabel("Last Name:"), gbc);
        gbc.gridx = 1;
        JTextField lastNameField = new JTextField(20);
        panel.add(lastNameField, gbc);

        

        // Buttons
        gbc.gridy++;
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton registerBtn = new JButton("Register");
        JButton cancelBtn = new JButton("Cancel");

        registerBtn.addActionListener(e -> {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());
            String cellPhone = cellPhoneField.getText();
            String firstName = firstNameField.getText();
            String lastName = lastNameField.getText();

            // Validate
            String validationResult = Login.registerUser(username, password, cellPhone);

            if (!validationResult.equals("Registration successful!")) {
                JOptionPane.showMessageDialog(registerFrame, validationResult,
                        "Registration Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (firstName.trim().isEmpty() || lastName.trim().isEmpty()) {
                JOptionPane.showMessageDialog(registerFrame,
                        "First name and last name cannot be empty.",
                        "Registration Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Create user
            User newUser = new User(username, password, cellPhone, firstName, lastName);
            users.put(username, newUser);

            JOptionPane.showMessageDialog(registerFrame,
                    "Registration successful!\nUsername: " + username,
                    "Success", JOptionPane.INFORMATION_MESSAGE);

            registerFrame.dispose();
            loginFrame.setVisible(true);
        });

        cancelBtn.addActionListener(e -> {
            registerFrame.dispose();
            loginFrame.setVisible(true);
        });

        buttonPanel.add(registerBtn);
        buttonPanel.add(cancelBtn);
        gbc.gridx = 0;
        panel.add(buttonPanel, gbc);

        registerFrame.getContentPane().add(new JScrollPane(panel));
        registerFrame.setVisible(true);
    }

    private void showMainMenu() {
        JOptionPane.showMessageDialog(null,
                "Welcome to QuickChat.",
                "QuickChat", JOptionPane.INFORMATION_MESSAGE);

        mainMenuFrame.getContentPane().removeAll();

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Welcome user
        JLabel welcomeLabel = new JLabel("Welcome, " + currentUser.getFullName() + "!", JLabel.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(welcomeLabel, BorderLayout.NORTH);

        // Menu options panel
        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new GridLayout(3, 1, 20, 20));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(40, 60, 40, 60));

        // Option 1: Send Messages
        JButton sendMessagesBtn = new JButton("1) Send Messages");
        sendMessagesBtn.setFont(new Font("Arial", Font.PLAIN, 15));
        sendMessagesBtn.addActionListener(e -> {
            mainMenuFrame.setVisible(false);
            showSendMessagesFrame();
        });

        // Option 2: Show recently sent messages
        JButton showRecentBtn = new JButton("2) Show recently sent messages");
        showRecentBtn.setFont(new Font("Arial", Font.PLAIN, 15));
        showRecentBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(mainMenuFrame,
                    "Coming Soon.",
                    "Feature in Development Stage", JOptionPane.INFORMATION_MESSAGE);
        });

        // Option 3: Quit
        JButton quitBtn = new JButton("3) Quit");
        quitBtn.setFont(new Font("Arial", Font.PLAIN, 15));
        quitBtn.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(mainMenuFrame,
                    "Are you sure you want to quit?", "Quit",
                    JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                currentUser = null;
                mainMenuFrame.setVisible(false);
                loginFrame.setVisible(true);
            }
        });

        menuPanel.add(sendMessagesBtn);
        menuPanel.add(showRecentBtn);
        menuPanel.add(quitBtn);

        panel.add(menuPanel, BorderLayout.CENTER);

        // Status bar
        JLabel statusLabel = new JLabel("Total Messages Sent: " + Message.returnTotalMessages(),
                JLabel.CENTER);
        panel.add(statusLabel, BorderLayout.SOUTH);

        mainMenuFrame.getContentPane().add(panel);
        mainMenuFrame.setVisible(true);
    }

    private void showSendMessagesFrame() {
        sendMessageFrame.getContentPane().removeAll();

        // Ask how many messages first
        String numMessagesStr = JOptionPane.showInputDialog(sendMessageFrame,
                "How many messages do you wish to enter?",
                "Number of Messages", JOptionPane.QUESTION_MESSAGE);

        if (numMessagesStr == null) {
            sendMessageFrame.dispose();
            mainMenuFrame.setVisible(true);
            return;
        }

        try {
            int numMessages = Integer.parseInt(numMessagesStr);

            if (numMessages <= 0) {
                JOptionPane.showMessageDialog(sendMessageFrame,
                        "Please enter a positive number.",
                        "Invalid Input", JOptionPane.ERROR_MESSAGE);
                sendMessageFrame.dispose();
                mainMenuFrame.setVisible(true);
                return;
            }

            // Process each message
            for (int i = 0; i < numMessages; i++) {
                processSingleMessage(i + 1, numMessages);
            }

            // Show total after all messages
            JOptionPane.showMessageDialog(sendMessageFrame,
                    "All messages processed!\nTotal messages sent: " + Message.returnTotalMessages(),
                    "Complete", JOptionPane.INFORMATION_MESSAGE);

            sendMessageFrame.dispose();
            mainMenuFrame.setVisible(true);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(sendMessageFrame,
                    "Please enter a valid number.",
                    "Invalid Input", JOptionPane.ERROR_MESSAGE);
            sendMessageFrame.dispose();
            mainMenuFrame.setVisible(true);
        }
    }

    private void processSingleMessage(int current, int total) {
        // Create input panel
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title
        gbc.gridwidth = 2;
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel titleLabel = new JLabel("MESSAGE " + current + " OF " + total);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        panel.add(titleLabel, gbc);

        // Recipient
        gbc.gridwidth = 1;
        gbc.gridy++;
        panel.add(new JLabel("Recipient Number:"), gbc);
        gbc.gridx = 1;
        JTextField recipientField = new JTextField(20);
        panel.add(recipientField, gbc);

        // Message
        gbc.gridx = 0;
        gbc.gridy++;
        panel.add(new JLabel("Message (max 250 chars):"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weighty = 1.0;
        JTextArea messageArea = new JTextArea(5, 30);
        messageArea.setLineWrap(true);
        messageArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(messageArea);
        panel.add(scrollPane, gbc);

        // Show dialog
        int result = JOptionPane.showConfirmDialog(sendMessageFrame, panel,
                "Enter Message Details", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            String recipient = recipientField.getText().trim();
            String message = messageArea.getText().trim();

            // Validate message length
            if (message.length() > 250) {
                JOptionPane.showMessageDialog(sendMessageFrame,
                        "Message exceeds 250 characters by " + (message.length() - 250) + ", please reduce size.",
                        "Message Too Long", JOptionPane.ERROR_MESSAGE);
                processSingleMessage(current, total); // Retry
                return;
            }

            // Create message object
            Message newMessage = new Message(recipient, message);

            // Validate recipient
            if (newMessage.checkRecipientCell() == 0) {
                JOptionPane.showMessageDialog(sendMessageFrame,
                        "Cell phone number is incorrectly formatted or does not contain an international code. Please correct it.",
                        "Invalid Number", JOptionPane.ERROR_MESSAGE);
                processSingleMessage(current, total); // Retry
                return;
            }

            // Ask for action
            String[] options = {"Send Message", "Disregard Message", "Store Message to send later"};
            int actionChoice = JOptionPane.showOptionDialog(sendMessageFrame,
                    "What would you like to do with this message?",
                    "Message Action", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE,
                    null, options, options[0]);

            // Process action (0=Send, 1=Disregard, 2=Store)
            String resultMsg = newMessage.SentMessage(actionChoice + 1);
            JOptionPane.showMessageDialog(sendMessageFrame, resultMsg,
                    "Message Status", JOptionPane.INFORMATION_MESSAGE);

            // If sent, show full details in JOptionPane as required
            if (actionChoice == 0) {
                String messageDetails
                        = "Message ID: " + newMessage.getMessageID() + "\n"
                        + "Message Hash: " + newMessage.getMessageHash() + "\n"
                        + "Recipient: " + newMessage.getRecipient() + "\n"
                        + "Message: " + newMessage.getMessageContent();

                JOptionPane.showMessageDialog(sendMessageFrame, messageDetails,
                        "Message Sent - Details", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }
}
