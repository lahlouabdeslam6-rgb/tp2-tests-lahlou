package ma.emsi.lahlou.tp2tests;

import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.output.TokenUsage;

import java.util.Locale;

public class Test2Couts {
    private static final double PRIX_ENTREE_PAR_MILLION = 0.30;
    private static final double PRIX_SORTIE_PAR_MILLION = 2.50;

    public static void main(String[] args) {
        String question = args.length == 0 ? Test1.QUESTION : String.join(" ", args);
        ChatModel modele = Gemini.modele("gemini-3.5-flash-lite", 0.7, false);
        ChatResponse reponse = modele.chat(UserMessage.from(question));
        TokenUsage tokens = reponse.tokenUsage();

        System.out.println("Question : " + question);
        System.out.println("Réponse : " + reponse.aiMessage().text());
        if (tokens == null || tokens.inputTokenCount() == null || tokens.outputTokenCount() == null) {
            System.out.println("L'API n'a pas retourné les nombres de tokens.");
            return;
        }
        int entree = tokens.inputTokenCount();
        int sortie = tokens.outputTokenCount();
        double cout = (entree * PRIX_ENTREE_PAR_MILLION + sortie * PRIX_SORTIE_PAR_MILLION) / 1_000_000;
        System.out.printf(Locale.FRANCE, "Entrée : %d tokens%nSortie : %d tokens%nCoût : %.8f $%n", entree, sortie, cout);
        if (cout > 0) {
            System.out.println("Requêtes entières avec 1 $ : " + (long) Math.floor(1 / cout));
        }
    }
}
