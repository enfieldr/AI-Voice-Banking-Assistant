package com.ai.banking;

import com.ai.banking.core.BankService;
import com.ai.banking.core.DatabaseManager;
import com.ai.banking.speech.SpeechRecognizer;
import com.ai.banking.nlp.IntentParser;
import com.ai.banking.ui.VoiceUI;

public class App {
    public static void main(String[] args) {
        // Initialize database manager
        DatabaseManager databaseManager = new DatabaseManager();
        databaseManager.connect();

        // Initialize bank service
        BankService bankService = new BankService(databaseManager);

        // Initialize speech recognizer
        SpeechRecognizer speechRecognizer = new SpeechRecognizer();

        // Initialize intent parser
        IntentParser intentParser = new IntentParser();

        // Initialize voice UI for user interaction
        VoiceUI voiceUI = new VoiceUI();

        // Start the microphone listener
        speechRecognizer.startListening(input -> {
            // Convert speech to text
            String speechText = input;

            // Parse intent and entities
            var parsedIntent = intentParser.parse(speechText);

            // Execute banking operations based on intent
            switch (parsedIntent.getIntent()) {
                case "balance inquiry":
                    voiceUI.respond("Your balance is " + bankService.checkBalance(parsedIntent.getUserId()));
                    break;
                case "fund transfer":
                    if (bankService.transferFunds(parsedIntent.getFromAccount(), parsedIntent.getToAccount(), parsedIntent.getAmount())) {
                        voiceUI.respond("Transfer successful.");
                    } else {
                        voiceUI.respond("Transfer failed.");
                    }
                    break;
                case "transaction history":
                    voiceUI.respond("Here are your last transactions: " + bankService.getTransactionHistory(parsedIntent.getUserId(), 5));
                    break;
                default:
                    voiceUI.respond("Sorry, I didn't understand that.");
            }
        });
    }
}