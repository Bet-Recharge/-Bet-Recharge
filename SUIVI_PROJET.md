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

## Dernières modifications enregistrées
- Le titre « Historique des opérations » a été rétabli en casse normale à la demande de l'utilisateur.
- Il a ensuite été remis en majuscules : « HISTORIQUE DES OPÉRATIONS ».
- Le CSS du titre historique a été ajusté pour utiliser box-sizing:border-box, une largeur maximale de 100 %, des marges intérieures réduites et une taille responsive (clamp(14px, 4.2vw, 21px)) afin d'éviter tout débordement du cadre.
- Dernier commit connu pour cette modification : aa089e3bc5a3a3ceb2aaaaa5b483537e48d43b38.
- Dernier contrôle GitHub Actions pour ce commit : aucun workflow push retourné; publication non confirmée au moment de la rédaction.

## Consigne de continuité
Avant toute nouvelle modification, relire index.html sur main et conserver les changements déjà validés. Modifier uniquement les éléments demandés. Après chaque commit, contrôler le résultat GitHub Actions et communiquer clairement si le déploiement est confirmé ou non.
