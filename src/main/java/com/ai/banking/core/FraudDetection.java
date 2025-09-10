package com.ai.banking.core;

import org.deeplearning4j.nn.multilayer.MultiLayerNetwork;
import org.deeplearning4j.nn.modelimport.keras.KerasModelImport;
import org.nd4j.linalg.api.ndarray.INDArray;
import org.nd4j.linalg.factory.Nd4j;

public class FraudDetection {

    private MultiLayerNetwork model;

    public FraudDetection(String modelPath) {
        try {
            model = KerasModelImport.importKerasSequentialModelAndWeights(modelPath);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to load the fraud detection model.");
        }
    }

    public boolean isTransactionSuspicious(double amount, int frequency, String timeOfDay) {
        // Prepare input features for the model
        INDArray input = Nd4j.create(new double[]{amount, frequency, convertTimeToFeature(timeOfDay)}, new int[]{1, 3});
        
        // Get prediction from the model
        INDArray output = model.output(input);
        
        // Assuming the model outputs a probability of being fraudulent
        return output.getDouble(0) > 0.5; // Threshold for suspicion
    }

    private double convertTimeToFeature(String timeOfDay) {
        // Convert time of day to a numerical feature (e.g., morning, afternoon, evening)
        switch (timeOfDay) {
            case "morning":
                return 1.0;
            case "afternoon":
                return 2.0;
            case "evening":
                return 3.0;
            default:
                return 0.0; // Unknown time
        }
    }
}