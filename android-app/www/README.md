# Contenu web embarqué

Ce dossier recevra les fichiers web de production de Bet-Recharge avant la génération de l'application Android.

Ne pas utiliser `server.url` pour la version distribuée : les ressources du site devront être intégrées dans l'APK. Les appels aux services Supabase restent effectués depuis l'application, sans intégrer de clé secrète serveur dans le code mobile.
