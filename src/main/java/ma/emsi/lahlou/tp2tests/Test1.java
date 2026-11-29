package ma.emsi.lahlou.tp2tests;

import dev.langchain4j.model.chat.ChatModel;

public class Test1 {
    static final String QUESTION = "Pourquoi le ciel est-il bleu ?";

    public static void main(String[] args) {
        ChatModel modele = Gemini.modele("gemini-3.5-flash", 0.7, false);

        // Chaque appel envoie une question indépendante.
        String[] questions = args.length == 0
                ? new String[]{QUESTION, "Quelle heure est-il à Rabat ?",
                        "Bonjour, je m'appelle Ismail Lahlou.", "Quel est mon nom ?"}
                : new String[]{String.join(" ", args)};
        for (String question : questions) {
            System.out.println("Question : " + question);
            System.out.println("Réponse : " + modele.chat(question));
            System.out.println();
        }
    }
}
