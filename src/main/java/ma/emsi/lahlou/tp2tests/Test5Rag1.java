package ma.emsi.lahlou.tp2tests;

import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.loader.FileSystemDocumentLoader;

public class Test5Rag1 {
    public static void main(String[] args) {
        Document document = FileSystemDocumentLoader.loadDocument("infos.txt");
        if (args.length == 1 && args[0].equals("--marseille")) {
            Document variante = Document.from(document.text().replace("La capitale de la France est Paris.",
                    "La capitale de la France est Marseille."));
            interroger(Rag.creerAssistant(variante), "Quelle est la capitale de la France ?");
            return;
        }
        Rag.Assistant assistant = Rag.creerAssistant(document);
        if (args.length != 0) {
            interroger(assistant, String.join(" ", args));
            return;
        }
        interroger(assistant, "Comment s'appelle le chat de Pierre ?");
        interroger(assistant, "Pierre appelle son chat. Qu'est-ce qu'il pourrait dire ?");
    }

    private static void interroger(Rag.Assistant assistant, String question) {
        System.out.println("Question : " + question);
        System.out.println("Réponse : " + assistant.chat(question));
    }
}
