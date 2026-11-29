package ma.emsi.lahlou.tp2tests;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.input.Prompt;
import dev.langchain4j.model.input.PromptTemplate;

import java.util.Map;

public class Test3Traducteur {
    public static void main(String[] args) {
        ChatModel modele = Gemini.modele("gemini-3.5-flash-lite", 0.3, false);
        String texte = "Je prends le tramway pour aller à la bibliothèque.";

        Prompt anglais = PromptTemplate.from("Traduis en anglais sans commentaire : {{texte}}")
                .apply(Map.of("texte", texte));
        Prompt autreLangue = PromptTemplate.from("Traduis en {{langue}} sans commentaire : {{texte}}")
                .apply(Map.of("texte", texte, "langue", "espagnol"));

        System.out.println("Anglais : " + modele.chat(anglais.text()));
        System.out.println("Espagnol : " + modele.chat(autreLangue.text()));
    }
}
