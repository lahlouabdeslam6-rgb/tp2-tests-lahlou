package ma.emsi.lahlou.tp2tests;

import com.google.genai.Client;
import com.google.genai.types.ClientOptions;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import okhttp3.OkHttpClient;
import okio.Buffer;

import java.time.Duration;

final class Gemini {
    private Gemini() {
    }

    static String cle() {
        String cle = System.getenv("GEMINI_KEY");
        if (cle == null || cle.isBlank()) {
            throw new IllegalStateException("La variable GEMINI_KEY est absente.");
        }
        return cle;
    }

    static ChatModel modele(String nom, double temperature, boolean journaliser) {
        GoogleGenAiChatModel.Builder modele = GoogleGenAiChatModel.builder()
                .modelName(nom)
                .temperature(temperature)
                .timeout(Duration.ofSeconds(60))
                .maxRetries(0)
                .logRequests(journaliser)
                .logResponses(journaliser);
        if (journaliser) {
            modele.client(clientJournalise());
        } else {
            modele.apiKey(cle());
        }
        return modele.build();
    }

    private static Client clientJournalise() {
        OkHttpClient http = new OkHttpClient.Builder()
                .callTimeout(Duration.ofSeconds(60))
                .addInterceptor(chaine -> {
                    var requete = chaine.request();
                    if (requete.body() != null) {
                        Buffer corps = new Buffer();
                        requete.body().writeTo(corps);
                        System.out.println("JSON application -> Gemini : " + corps.readUtf8());
                    }
                    var reponse = chaine.proceed(requete);
                    // Journaliser le corps sans lire les en-têtes ni consommer la réponse.
                    System.out.println("JSON Gemini -> application : " + reponse.peekBody(128 * 1024).string());
                    return reponse;
                })
                .build();
        return Client.builder().apiKey(cle())
                .clientOptions(ClientOptions.builder().customHttpClient(http).build())
                .build();
    }
}
