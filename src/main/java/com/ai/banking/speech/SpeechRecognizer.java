package com.ai.banking.speech;

import org.vosk.Model;
import org.vosk.Recognizer;
import org.vosk.StreamingRecognitionResult;
import org.vosk.Vosk;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.TargetDataLine;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class SpeechRecognizer {
    private Recognizer recognizer;
    private TargetDataLine microphone;

    public SpeechRecognizer(String modelPath) {
        Vosk.setModelPath(modelPath);
        Model model = new Model(modelPath);
        recognizer = new Recognizer(model, 16000.0f);
    }

    public String recognizeSpeech() {
        try {
            microphone = AudioSystem.getTargetDataLine(null);
            microphone.open();
            microphone.start();

            byte[] buffer = new byte[4096];
            StringBuilder result = new StringBuilder();

            while (true) {
                int bytesRead = microphone.read(buffer, 0, buffer.length);
                if (bytesRead > 0) {
                    recognizer.acceptWaveForm(buffer, bytesRead);
                    StreamingRecognitionResult recognitionResult = recognizer.getResult();
                    if (recognitionResult != null && recognitionResult.getText() != null) {
                        result.append(recognitionResult.getText()).append(" ");
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            if (microphone != null) {
                microphone.stop();
                microphone.close();
            }
        }
    }

    public String getFallbackInput() {
        // Implement fallback for typed input
        // This can be a simple console input or GUI input
        return "Fallback input not implemented";
    }
}