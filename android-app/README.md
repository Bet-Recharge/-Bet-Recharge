# Application Android BET-RECHARGE

Projet mobile séparé du site web existant. La structure utilise Capacitor pour ouvrir l'interface Bet-Recharge dans une application Android installable, sans barre d'adresse ni onglets de navigateur.

## Identifiants
- Nom : `BET-RECHARGE`
- Identifiant Android : `com.betrecharge.app`
- Dossier des ressources embarquées : `www/`

## État de préparation
- [x] Structure mobile isolée dans `android-app/`.
- [x] Dépendances Capacitor déclarées.
- [x] Configuration Capacitor créée.
- [ ] Copier et vérifier l'ensemble des ressources web nécessaires dans `www/`.
- [ ] Installer les dépendances et générer le projet natif avec `npx cap add android`.
- [ ] Configurer l'icône, l'écran de lancement et les autorisations strictement nécessaires.
- [ ] Construire et tester un APK debug sur Android.
- [ ] Créer une clé de signature de publication, la conserver hors du dépôt, puis générer l'APK release signé.
- [ ] Tester installation, mises à jour et parcours dépôt/retrait sans transaction réelle.

## Préparer le projet
Depuis ce dossier :

```bash
npm install
npx cap add android
npx cap sync android
npx cap open android
```

Après chaque mise à jour des ressources web :

```bash
npx cap sync android
```

## Sécurité de publication
- Ne jamais mettre de secrets Supabase, clés privées ou identifiants de signature dans Git.
- Ne pas activer de paiement réel pour tester l'APK.
- Les mises à jour doivent être signées avec la même clé de publication que la première version.
- La version distribuée doit embarquer les ressources web : pas de dépendance à une page de navigateur externe pour démarrer.

**Important :** cette branche prépare la configuration et le dossier mobile. Elle ne contient pas encore un APK compilé ou signé.
