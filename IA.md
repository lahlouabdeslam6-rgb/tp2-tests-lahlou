# TP 2 — Utilisation de ChatGPT

ChatGPT est intervenu dans la préparation du projet, l’implémentation des exercices et les essais locaux. Cette fiche détaille un blocage du test 7.

1. **Problème rencontré.** Après plusieurs échanges, Gemini a rejeté une requête à cause de l’ordre des messages liés aux outils météo.
2. **Raison de l’utilisation de l’IA.** Il fallait comprendre le rejet et vérifier dans le journal comment les appels et les réponses des outils s’enchaînaient.
3. **Question de révision, formulée après les essais.** Comment vérifier que Gemini reçoit les coordonnées avant de demander la prévision de pluie ?
4. **Explication et aide apportée.** ChatGPT a ajusté la taille de la mémoire et séparé les scénarios de test. Le journal JSON a confirmé que l’application renvoyait les coordonnées avant l’appel à l’outil de prévision.
5. **Ce que je dois savoir expliquer.** Gemini demande les coordonnées. L’application les renvoie, puis Gemini s’en sert pour demander la météo. La mémoire conserve l’ordre de ces étapes.
