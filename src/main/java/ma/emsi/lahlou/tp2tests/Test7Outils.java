package ma.emsi.lahlou.tp2tests;

import dev.langchain4j.agent.tool.ToolSpecifications;
import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.tool.DefaultToolExecutor;
import dev.langchain4j.service.tool.ToolArgumentsErrorHandler;
import dev.langchain4j.service.tool.ToolExecutionErrorHandler;
import ma.emsi.lahlou.tp2tests.outil.meteo.MeteoTool;

import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Map;
import java.util.Scanner;

public class Test7Outils {
    public static void main(String[] args) throws NoSuchMethodException {
        boolean journaliser = Arrays.asList(args).contains("--log");
        boolean coordonnees = Arrays.asList(args).contains("--coordonnees");
        ChatMemory memoire = MessageWindowChatMemory.withMaxMessages(50);
        MeteoTool meteo = new MeteoTool();
        AiServices<AssistantMeteo> configuration = AiServices.builder(AssistantMeteo.class)
                .chatModel(Gemini.modele("gemini-3.5-flash-lite", 0.3, journaliser))
                .chatMemory(memoire)
                .toolArgumentsErrorHandler(ToolArgumentsErrorHandler.sendExceptionMessageToLlm())
                .toolExecutionErrorHandler(ToolExecutionErrorHandler.sendGenericMessageToLlmUnlessVisibleToLlm(
                        "L’outil n’a pas renvoyé de données pour cette demande."));
        if (coordonnees) {
            Method pluie = MeteoTool.class.getMethod("isPluiePrevue",
                    double.class, double.class, int.class, int.class);
            configuration.tools(Map.of(ToolSpecifications.toolSpecificationFrom(pluie),
                    new DefaultToolExecutor(meteo, pluie)));
        } else {
            configuration.tools(meteo);
        }
        AssistantMeteo assistant = configuration.build();

        System.out.println("Posez une question. Tapez « nouveau » pour repartir ou « quitter » pour arrêter.");
        try (Scanner clavier = new Scanner(System.in, StandardCharsets.UTF_8)) {
            while (clavier.hasNextLine()) {
                String question = clavier.nextLine().strip();
                if (question.equalsIgnoreCase("quitter")) {
                    return;
                }
                if (question.equalsIgnoreCase("nouveau")) {
                    memoire.clear();
                } else if (!question.isEmpty()) {
                    System.out.println("Question : " + question);
                    System.out.println("Réponse : " + assistant.chat(question));
                }
            }
        }
    }
}
