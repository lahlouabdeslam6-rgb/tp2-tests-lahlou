# TP 2 — Aide de ChatGPT

La préparation du projet Maven, l’implémentation des exercices et les essais locaux ont été réalisés avec ChatGPT. La démarche Easy RAG et le code météo viennent du cours. Les deux points ci-dessous résument les principaux blocages techniques.

## Test 4 — Modèle BGE introuvable

**Difficulté.** L’import du modèle BGE empêchait la compilation.

**Question de révision.** Quel modèle BGE la dépendance Easy RAG fournit-elle ?

**Aide apportée.** ChatGPT a repéré dans le JAR la version quantifiée de BGE et corrigé l’import. Les six comparaisons avec les embeddings de Gemini ont ensuite été exécutées.

## Test 7 — Ordre des appels météo

**Difficulté.** Après plusieurs échanges, Gemini a rejeté l’ordre des messages liés aux appels d’outils.

**Question de révision.** Comment vérifier que Gemini reçoit le résultat de chaque outil au bon moment ?

**Aide apportée.** ChatGPT a ajusté la taille de la mémoire et séparé les scénarios d’essai. Le journal JSON a confirmé que l’application renvoyait les coordonnées à Gemini avant que celui-ci demande la prévision de pluie.
