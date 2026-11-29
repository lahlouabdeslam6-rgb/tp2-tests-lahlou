package ma.emsi.lahlou.tp2tests;

import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.loader.FileSystemDocumentLoader;

import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Test6Rag2 {
    public static void main(String[] args) {
        Document support = FileSystemDocumentLoader.loadDocument("ml.pdf");
        Rag.Assistant assistant = Rag.creerAssistant(support);

        System.out.println("Posez une question sur le support de cours. Tapez « quitter » pour arrêter.");
        try (Scanner clavier = new Scanner(System.in, StandardCharsets.UTF_8)) {
            while (clavier.hasNextLine()) {
                String question = clavier.nextLine().strip();
                if (question.equalsIgnoreCase("quitter")) {
                    return;
                }
                if (!question.isEmpty()) {
                    System.out.println("Question : " + question);
                    System.out.println("Réponse : " + assistant.chat(question));
                }
            }
        }
    }
}
