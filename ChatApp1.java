package com.example.chatapp;

import java.util.Scanner;

public class ChatApp1 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        login loginSystem = new login();

        System.out.println("=== Welcome to Chat Application ===");

        // ---------------- REGISTER ----------------
        System.out.println("\n--- Registration ---");

        System.out.print("Enter username: ");
        String username = input.nextLine();

        System.out.print("Enter password: ");
        String password = input.nextLine();

        System.out.print("Enter South African cellphone (+27...): ");
        String cellphone = input.nextLine();

        String registrationMessage = loginSystem.registerUser(username, password, cellphone);
        System.out.println(registrationMessage);

        // ---------------- LOGIN ----------------
        System.out.println("\n--- Login ---");

        System.out.print("Enter username: ");
        String loginUsername = input.nextLine();

        System.out.print("Enter password: ");
        String loginPassword = input.nextLine();

        boolean loginSuccess = loginSystem.loginUser(loginUsername, loginPassword);
        String loginMessage = loginSystem.returnLoginStatus(loginSuccess, loginUsername);
        System.out.println(loginMessage);

        // ---------------- QUICKCHAT CORE PROGRAM (PART 2) ----------------
        if (loginSuccess) {
            System.out.println("\nWelcome to QuickChat.");
            
            System.out.print("How many messages do you wish to enter? ");
            int maxMessages = 0;
            if (input.hasNextInt()) {
                maxMessages = input.nextInt();
            }
            input.nextLine(); // Clear scanner buffer

            Message msgManager = new Message();
            int menuChoice = 0;

            while (menuChoice != 3) {
                System.out.println("\n--- QuickChat Menu ---");
                System.out.println("Option 1) Send Messages");
                System.out.println("Option 2) Show recently sent messages");
                System.out.println("Option 3) Quit");
                System.out.print("Select an option: ");

                if (input.hasNextInt()) {
                    menuChoice = input.nextInt();
                    input.nextLine(); // Clear buffer
                } else {
                    input.nextLine();
                    continue;
                }

                switch (menuChoice) {
                    case 1:
                        if (msgManager.returnTotalMessages() >= maxMessages) {
                            System.out.println("Maximum message limit reached (" + maxMessages + "). Cannot send more.");
                            break;
                        }

                        // Input fields
                        System.out.print("Enter Recipient Cell Number: ");
                        String recipient = input.nextLine();

                        System.out.print("Enter Message Content: ");
                        String content = input.nextLine();

                        // 1. Check message length compliance
                        String lengthCheck = msgManager.checkMessageLength(content);
                        System.out.println(lengthCheck);
                        if (!lengthCheck.equals("Message ready to send.")) {
                            break;
                        }

                        // 2. Check recipient cellphone format
                        String cellCheck = msgManager.checkRecipientCell(recipient);
                        System.out.println(cellCheck);
                        if (!cellCheck.contains("successfully captured")) {
                            break;
                        }

                        // 3. User choice interaction: Send, Disregard, or Store
                        System.out.println("\nChoose an option for your message:");
                        System.out.println("1 - Send Message");
                        System.out.println("2 - Disregard Message");
                        System.out.println("3 - Store Message to send later");
                        System.out.print("Choice: ");
                        int handlingChoice = 0;
                        if (input.hasNextInt()) {
                            handlingChoice = input.nextInt();
                            input.nextLine();
                        }

                        String executionStatus = msgManager.SentMessage(handlingChoice, recipient, content);
                        System.out.println(executionStatus);
                        break;

                    case 2:
                        System.out.println("Coming Soon.");
                        break;

                    case 3:
                        System.out.println("Exiting QuickChat. Total messages process loop summary:");
                        System.out.println(msgManager.printMessages());
                        System.out.println("Total successful messages registered: " + msgManager.returnTotalMessages());
                        break;

                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            }
        }

        input.close();
    }
}