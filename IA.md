# TP 2 — Aide de ChatGPT pour les exercices

ChatGPT a préparé le projet Maven, écrit les exercices et exécuté les essais locaux. Le TP reprend la démarche Easy RAG et le code météo fournis dans le cours. Les questions ci-dessous ont été formulées pour revoir les difficultés rencontrées.

## Test 4 — Trouver le modèle BGE local

**Difficulté rencontrée.** La compilation échouait car Maven ne trouvait pas la classe du modèle BGE importée.

**Question de révision.** Comment vérifier quel modèle est fourni par Easy RAG ?

**Explication.** Le modèle à importer dépend du module présent dans le projet. Easy RAG fournit ici la version quantifiée de BGE. ChatGPT a identifié la classe dans le JAR Maven, adapté l’import, puis vérifié les six comparaisons entre BGE et Gemini.

## Test 7 — Enchaîner les outils météo

**Difficulté rencontrée.** Après plusieurs échanges, Gemini a refusé une requête parce que l’historique des appels d’outils ne respectait plus l’ordre attendu.

**Question de révision.** Pourquoi faut-il conserver les messages d’un même appel d’outil dans le bon ordre ?

**Explication.** Gemini demande d’abord l’exécution d’un outil. L’application exécute la fonction Java et renvoie son résultat avant que Gemini réponde ou demande un autre outil. ChatGPT a ajusté la mémoire, séparé les scénarios de test et vérifié dans le journal JSON que la recherche de coordonnées précédait la prévision de pluie.
