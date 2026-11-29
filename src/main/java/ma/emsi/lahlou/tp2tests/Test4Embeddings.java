package ma.emsi.lahlou.tp2tests;

import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.embedding.onnx.bgesmallenv15q.BgeSmallEnV15QuantizedEmbeddingModel;
import dev.langchain4j.model.google.genai.GoogleGenAiEmbeddingModel;
import dev.langchain4j.store.embedding.CosineSimilarity;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public class Test4Embeddings {
    public static void main(String[] args) {
        String[][] couples = {
                {"Le bus est arrivé en retard.", "L'autobus est arrivé après l'heure prévue."},
                {"La porte est ouverte.", "La porte est fermée."},
                {"La tasse est en verre.", "Saturne a des anneaux."},
                {"Les enfants jouent au ballon.", "Les enfants disputent un match de football."},
                {"Elle termine son livre.", "Elle commence un roman."},
                {"The dog is sleeping.", "A dog is taking a nap."}
        };
        List<TextSegment> textes = Arrays.stream(couples).flatMap(Arrays::stream).map(TextSegment::from).toList();
        EmbeddingModel local = new BgeSmallEnV15QuantizedEmbeddingModel();
        EmbeddingModel google = GoogleGenAiEmbeddingModel.builder()
                .apiKey(Gemini.cle())
                .modelName("gemini-embedding-001")
                .taskType(GoogleGenAiEmbeddingModel.TaskTypeEnum.SEMANTIC_SIMILARITY)
                .timeout(Duration.ofSeconds(20))
                .build();
        List<Embedding> vecteursLocaux = local.embedAll(textes).content();
        List<Embedding> vecteursGoogle = google.embedAll(textes).content();

        for (int i = 0; i < couples.length; i++) {
            double scoreLocal = CosineSimilarity.between(vecteursLocaux.get(i * 2), vecteursLocaux.get(i * 2 + 1));
            double scoreGoogle = CosineSimilarity.between(vecteursGoogle.get(i * 2), vecteursGoogle.get(i * 2 + 1));
            System.out.printf(Locale.FRANCE, "%s / %s%nBGE local : %.4f | Gemini : %.4f%n%n",
                    couples[i][0], couples[i][1], scoreLocal, scoreGoogle);
        }
    }
}
