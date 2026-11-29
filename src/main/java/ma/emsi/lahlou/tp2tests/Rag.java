package ma.emsi.lahlou.tp2tests;

import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.rag.content.retriever.EmbeddingStoreContentRetriever;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.EmbeddingStoreIngestor;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;

final class Rag {
    interface Assistant {
        String chat(String question);
    }

    private Rag() {
    }

    // Configuration Easy RAG du support de cours, utilisée avec un texte ou un PDF.
    static Assistant creerAssistant(Document document) {
        EmbeddingStore<TextSegment> index = new InMemoryEmbeddingStore<>();
        EmbeddingStoreIngestor.ingest(document, index);
        return AiServices.builder(Assistant.class)
                .chatModel(Gemini.modele("gemini-3.5-flash-lite", 0.3, false))
                .chatMemory(MessageWindowChatMemory.withMaxMessages(10))
                .contentRetriever(EmbeddingStoreContentRetriever.from(index))
                .build();
    }
}
