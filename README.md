# AI Voice-Enabled Smart Banking Assistant

## Overview
The AI Voice-Enabled Smart Banking Assistant is a Java-based application that allows users to interact with their banking services using voice commands. The assistant can perform tasks such as checking account balances, transferring funds, and retrieving transaction history, all through natural language processing and speech recognition.

## Features
- **Speech Recognition**: Converts spoken commands into text using the Vosk API.
- **Natural Language Processing**: Extracts intents and entities from user input using Stanford CoreNLP.
- **Fraud Detection**: Implements AI-based fraud detection using DeepLearning4J to ensure secure transactions.
- **Voice Confirmation**: Confirms critical actions with the user through voice prompts.
- **Database Integration**: Utilizes MySQL for secure storage and retrieval of user and transaction data.

## Project Structure
```
AI-Voice-Banking-Assistant/
├── pom.xml
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── ai/
│       │           └── banking/
│       │               ├── App.java
│       │               ├── speech/
│       │               │   └── SpeechRecognizer.java
│       │               ├── nlp/
│       │               │   └── IntentParser.java
│       │               ├── core/
│       │               │   ├── BankService.java
│       │               │   ├── FraudDetection.java
│       │               │   └── DatabaseManager.java
│       │               ├── model/
│       │               │   ├── User.java
│       │               │   ├── Account.java
│       │               │   └── Transaction.java
│       │               └── ui/
│       │                   └── VoiceUI.java
│       └── resources/
│           └── application.properties
└── README.md
```

## Setup Instructions
1. **Clone the Repository**: 
   ```
   git clone https://github.com/your-repo/AI-Voice-Banking-Assistant.git
   cd AI-Voice-Banking-Assistant
   ```

2. **Install Dependencies**: 
   Ensure you have Maven installed. Run the following command to install the required dependencies:
   ```
   mvn clean install
   ```

3. **Configure Database**: 
   Update the `application.properties` file with your MySQL database connection settings.

4. **Run the Application**: 
   Execute the main application:
   ```
   mvn exec:java -Dexec.mainClass="com.ai.banking.App"
   ```

## Usage
- Speak commands such as:
  - "Check my balance"
  - "Transfer 5000 to Ravi"
  - "Show last 5 transactions"
- The assistant will respond with the requested information or prompt for confirmation when necessary.

## Contributing
Contributions are welcome! Please submit a pull request or open an issue for any enhancements or bug fixes.

## License
This project is licensed under the MIT License. See the LICENSE file for more details.