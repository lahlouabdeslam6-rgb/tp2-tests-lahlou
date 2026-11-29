# TP 2 — Exercices LangChain4j

Ismail LAHLOU — EMSI Rabat — numéro 16

Projet Java 25 avec Maven. Ouvrir le `pom.xml` dans IntelliJ, puis lancer la méthode `main` de chaque classe après avoir traité l’exercice correspondant.

| Classe | Exercice |
| --- | --- |
| `Test1` | Première requête Gemini |
| `Test2Couts` | Comptage des tokens et coût |
| `Test3Traducteur` | Traduction avec un modèle de prompt |
| `Test4Embeddings` | Comparaison de phrases |
| `Test5Rag1` | RAG sur un fichier texte |
| `Test6Rag2` | Conversation sur un document PDF |
| `Test7Outils` | Assistant avec météo et géolocalisation |
| `TestMeteo` | Essai direct de l’outil météo |

Les méthodes `main` sont à compléter dans l’ordre. Les appels Gemini utiliseront la variable d’environnement `GEMINI_KEY`. L’énoncé demande un commit par exercice terminé, suivi d’un push sur GitHub.

Vérification du projet sous Windows avec Java 25 :

```powershell
.\mvnw.cmd package
```

[Énoncé du TP 2](http://richard.grin.free.fr/emsi/rabat-ia/tp/tp2-langchain4j/index.html#testslangchain4j)
