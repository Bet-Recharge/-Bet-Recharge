# BET-RECHARGE — suivi du projet

Dernière mise à jour : 14 décembre 2026

## Dépôt et publication
- Dépôt GitHub : Bet-Recharge/-Bet-Recharge
- Branche : main
- Fichier principal du site : index.html
- Publication GitHub Pages : https://bet-recharge.github.io/-Bet-Recharge/
- Toute modification du site doit être faite après lecture de la version actuelle de index.html, puis enregistrée avec le SHA courant.
- Ne jamais annoncer un déploiement réussi sans vérifier une exécution GitHub Actions terminée avec succès.

## Présentation et navigation
- Le site s'appelle BET-RECHARGE.
- L'en-tête du menu utilise un fond bleu nuit.
- Le nom BET-RECHARGE doit rester dans l'en-tête, centré ou légèrement vers la gauche selon les ajustements validés.
- Le lien/bouton de connexion administrateur est libellé « Se connecter », centré et avec une taille de police légèrement augmentée.
- Le bouton ADMINISTRATION du menu conserve un fond bleu nuit, un texte blanc et gras, et une taille de police de 15 px.
- Sur la page d'accueil, le bouton ADMINISTRATION doit également avoir un fond bleu nuit.
- Les espacements verticaux du menu ont été réduits.
- Le pied de page de l'accueil doit apparaître sur les pages du site, sauf la page de connexion, dépôt, retrait et historique, conformément à la demande.
- Éviter les espaces blancs inutiles en bas des pages.
- Le rafraîchissement d'une page doit conserver la page courante au lieu de renvoyer systématiquement à l'accueil.
- Le service support doit être identifiable par une icône dans la barre de pied de page de l'accueil.

## Dépôt et retrait
- Les titres des pages sont « EFFECTUER UN DÉPÔT » et « EFFECTUER UN RETRAIT ».
- Les titres doivent être en gras, centrés et contenus dans un cadre.
- Couleur intérieure du cadre : vert pour le dépôt, rouge pour le retrait; texte blanc.
- Le bouton « Retour » reste sur une ligne séparée sous le titre.
- Les cadres extérieurs autour des moyens de paiement doivent être supprimés.
- Moyens de paiement : MTN MoMo, Moov Money et Celtiis Cash.
- Les formulaires doivent rester compacts : réduire raisonnablement la taille des champs et les interlignes sans nuire à la lisibilité.

## Historique des opérations
- Le titre de la page est « HISTORIQUE DES OPÉRATIONS ».
- Il doit être en majuscules, blanc, gras et centré dans un cadre bleu nuit.
- La taille de police doit s'adapter à la largeur disponible et ne jamais déborder du cadre, y compris sur téléphone.
- Le bouton « Retour » reste sous le titre, sur une ligne distincte.
- La zone d'accès à l'historique demande l'ID-1XBET utilisé lors des opérations.

## Parcours de dépôt et de retrait — règles métier
- Le parcours de dépôt affiche un état « PAIEMENT EN COURS », un indicateur de chargement et une instruction demandant de valider le paiement sur le téléphone.
- Un bouton de suivi du paiement est prévu.
- Les écrans de succès/échec existent dans l'interface, mais aucun paiement réel ne doit être déclaré confirmé sans retour vérifié d'un fournisseur de paiement ou du backend.
- Pour un retrait, les champs ID-1XBET, code de retrait 1XBET, montant, moyen de paiement, numéro de téléphone et nom complet sont obligatoires.
- Le montant saisi par le client est indicatif : le montant réellement validé doit venir de la caisse/API côté serveur.
- Limites de retrait mentionnées dans le projet : minimum 900 FCFA et maximum 2 000 000 FCFA.
- Les notifications email et Telegram doivent être émises depuis un backend sécurisé.

## Administration, données et sécurité
- Le projet utilise Supabase avec les tables profiles et operations, des règles RLS et un mécanisme de client_id.
- Le site est hébergé en statique sur GitHub Pages.
- Aucune clé secrète ou clé service_role ne doit être placée dans le code du navigateur.
- Les opérations de paiement et les validations sensibles nécessitent un backend sécurisé et des callbacks vérifiés.
- Tant qu'aucune API 1XBET ou intégration de paiement n'est connectée, la validation des opérations doit être considérée comme manuelle par un opérateur/admin.

## Pages et styles complémentaires
- Page « À propos » : le titre doit être présenté dans un cadre bleu nuit (#102A53), avec texte blanc, gras et centré; le bouton « ← Retour » doit être placé en dessous, sur une ligne distincte.
- Le cadre du titre « HISTORIQUE DES OPÉRATIONS » utilise également le bleu nuit (#102A53), avec texte blanc, gras et centré. La taille est responsive et le texte doit rester à l'intérieur du cadre.
- Les titres des pages dépôt et retrait sont présentés dans des cadres colorés : vert pour le dépôt et rouge pour le retrait, avec texte blanc, gras et centré. « Retour » se place en dessous.
- Les cadres extérieurs autour des moyens de paiement ont été retirés.
- Le fond général des pages peut être gris clair selon les ajustements validés; conserver les choix de couleurs déjà présents dans le fichier et ne pas les remplacer sans demande.

## Journal des modifications enregistrées
- Navigation et présentation : libellé « Se connecter » à la place de « Connexion Administrateur », centrage et légère augmentation de sa taille; ajustements de position du nom BET-RECHARGE dans l'en-tête.
- Menu : bouton ADMINISTRATION en bleu nuit avec texte blanc et gras; réduction des espacements verticaux entre les éléments du menu.
- Pages dépôt/retrait : titres en majuscules, gras et centrés dans des cadres de couleur appropriée; bouton Retour sur une ligne séparée.
- Formulaires : réduction demandée de la taille des champs et des interlignes.
- Moyens de paiement : suppression du grand cadre extérieur qui entourait les options.
- Pied de page : affichage demandé sur les pages concernées, avec exceptions pour connexion, dépôt, retrait et historique; suppression des espaces blancs superflus en bas.
- Navigation : conservation de la page courante après actualisation.
- Historique : titre « HISTORIQUE DES OPÉRATIONS » en majuscules, dans un cadre bleu nuit, avec taille de police responsive pour éviter le débordement; bouton Retour en dessous.
- Page À propos : titre dans un carré bleu nuit, texte blanc, gras et centré; bouton Retour en dessous.
- Le fichier SUIVI_PROJET.md sert de registre de continuité pour les demandes, décisions d'interface et limites techniques du projet. Le mettre à jour après chaque nouvelle série de modifications validées.

## État de publication connu
- Dernier commit de correction de la page À propos : 2a2bb66898c9c80ccae0f04c79e21be58e7f0522.
- Lors du contrôle GitHub Actions du 14 décembre 2026, l'exécution « Deploy static content to Pages » (run 147) était encore « in_progress ». Le déploiement n'était donc pas encore confirmé comme terminé à ce moment-là.

## Consigne de continuité
Avant toute nouvelle modification, relire index.html sur main et conserver les changements déjà validés. Modifier uniquement les éléments demandés. Après chaque commit, contrôler le résultat GitHub Actions et communiquer clairement si le déploiement est confirmé ou non.

## Lisibilité du thème

- Thème bleu nuit : renforcement global du contraste pour rendre les textes, libellés, descriptions, aides et messages lisibles; opacité forcée à 1 pour les textes ciblés.
- Champs de formulaire en thème bleu nuit : fond clair, texte foncé et placeholders plus contrastés pour rester faciles à lire.
- Liens en thème bleu nuit : couleur claire renforcée.
- Commit de cette amélioration : 145bc045e287a7455354dc356ee46fa4ba77c6d8.


- Renforcement supplémentaire du thème bleu nuit : contraste forcé sur tous les éléments de toutes les pages, y compris les textes portés par des éléments personnalisés; les champs de saisie et les liens gardent leurs règles de contraste dédiées.
- Commit : f3feb28ba37cfe60af27eed5c6cc00aa2b29a2bb.

- Correction du thème bleu nuit : les cartes auparavant claires et les tableaux (en-têtes, cellules, lignes alternées) utilisent désormais des fonds sombres avec textes clairs; champs de saisie clairs à texte foncé; couleurs de texte des boutons MTN, Moov et Celtiis préservées.
- Commit : 83f694729a7ee6f04b505a1c4e5ae80d294fb57a.

- Ajustement complémentaire : encadrés d'information et messages de sécurité assombris en thème bleu nuit pour éviter le texte clair sur fond clair.
- Commit complémentaire : 2392302a086f7830b58d91c7a2524cec1712d7d3.

- Thème bleu nuit sur les formulaires Dépôt et Retrait : panneaux assombris, textes et libellés clairs, champs de saisie clairs à texte foncé, placeholders lisibles, boutons de retour et moyens de paiement avec couleurs contrastées, encadrés de statut adaptés.
- Commit : 6256531290d9d2f46c0cf2a7585c1b5e0ea8bf4d.


- Navigation Android : les ouvertures de pages ajoutent désormais une entrée à l'historique du navigateur; la touche Retour réaffiche la page précédente et l'événement `popstate` synchronise l'affichage des panneaux. Commit : 460f55029e83694673d0019996f8b0c7d0058f7f.
