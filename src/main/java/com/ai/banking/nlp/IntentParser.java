package com.ai.banking.nlp;

import edu.stanford.nlp.pipeline.*;
import edu.stanford.nlp.util.*;

import java.util.*;

public class IntentParser {

    private StanfordCoreNLP pipeline;

    public IntentParser() {
        Properties props = new Properties();
        props.setProperty("annotators", "tokenize,ssplit,pos,lemma,ner,parse");
        props.setProperty("outputFormat", "text");
        pipeline = new StanfordCoreNLP(props);
    }

    public Map<String, Object> parseInput(String input) {
        Map<String, Object> result = new HashMap<>();
        String intent = "";
        List<String> entities = new ArrayList<>();
        List<String> amounts = new ArrayList<>();

        Annotation annotation = new Annotation(input);
        pipeline.annotate(annotation);

        for (CoreMap sentence : annotation.get(CoreAnnotations.SentencesAnnotation.class)) {
            for (CoreLabel token : sentence.get(CoreAnnotations.TokensAnnotation.class)) {
                String word = token.get(CoreAnnotations.TextAnnotation.class);
                String ne = token.get(CoreAnnotations.NamedEntityTagAnnotation.class);

                if (ne.equals("MONEY")) {
                    amounts.add(word);
                } else if (ne.equals("PERSON")) {
                    entities.add(word);
                }
            }

            if (input.toLowerCase().contains("check my balance")) {
                intent = "balance inquiry";
            } else if (input.toLowerCase().contains("transfer")) {
                intent = "fund transfer";
            } else if (input.toLowerCase().contains("show last") && input.toLowerCase().contains("transactions")) {
                intent = "transaction history";
            }
        }

        result.put("intent", intent);
        result.put("entities", entities);
        result.put("amounts", amounts);
        return result;
    }
}