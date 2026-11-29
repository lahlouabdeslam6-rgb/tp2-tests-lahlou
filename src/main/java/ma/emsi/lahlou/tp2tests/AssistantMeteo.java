package ma.emsi.lahlou.tp2tests;

import dev.langchain4j.service.SystemMessage;

public interface AssistantMeteo {
    @SystemMessage("""
            Réponds en français, même aux questions sans rapport avec la météo.
            Pour une prévision, utilise les outils disponibles. Ne devine pas les coordonnées.
            Si un outil ne trouve pas la ville ou ne donne pas de données, explique cette limite.
            Une probabilité sous le seuil de pluie n'implique pas qu'il ne pleuvra pas.
            """)
    String chat(String question);
}
