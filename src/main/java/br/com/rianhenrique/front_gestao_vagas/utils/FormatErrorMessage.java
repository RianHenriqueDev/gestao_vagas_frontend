package br.com.rianhenrique.front_gestao_vagas.utils;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

public class FormatErrorMessage {


    public static String formatErrorMessage(String message) {
        ObjectMapper objectMapper = new ObjectMapper();

        try {
            JsonNode rNode = objectMapper.readTree(message);
            if(rNode.isArray()) {
return formatArrayErrorMessage(rNode);
            }
            return rNode.asString();
        } catch (Exception e) {
            return message;
        }
    }

    public static String formatArrayErrorMessage(JsonNode arrayNode) {
        StringBuilder fmessage = new StringBuilder();
        for( JsonNode node : arrayNode) {
            fmessage.append("- " + node.get("message").asString()).append("\n");
        }
        return fmessage.toString();
    }
    
}
