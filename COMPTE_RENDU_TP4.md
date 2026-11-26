# Compte Rendu — TP4 : Intents Explicites (« Démarrer un composant de votre application »)

| Champ | Détail |
| :--- | :--- |
| **Établissement** | Faculté des Sciences de Sfax — Département d'informatique et de communication |
| **Année Universitaire** | 2026–2027 |
| **Filière** | LSI3 |
| **Matière** | Développement Mobile |
| **Enseignante TP** | Fourati Héla |
| **Étudiant** | Mohamed Bilel Mabrouk |
| **Lien GitHub** | `https://github.com/<votre-username>/med_bilel_mabrouk_TP4` |

---

## Objectifs du TP
- Savoir passer d'une activité à une autre à l'aide d'un **Intent Explicite**.
- Savoir transférer et récupérer des données entre deux activités via `putExtra()` et `getIntent().getExtras()`.

---

## I. Interfaces graphiques (IHM)

### 1. Première activité (`activity_main.xml`)
Formulaire structuré dans un `LinearLayout` vertical imbriqué dans un conteneur `LinearLayout` vertical, composé de 7 vues :
- Trois paires `TextView` + `EditText` pour le **Nom** (`@+id/nom`), le **Prénom** (`@+id/prenom`) et l'**Email** (`@+id/mail`).
- Un `Button` **`Envoyer`** (`@+id/btnsend`) permettant de lancer la deuxième activité.

> **[CAPTURE D'ÉCRAN 1 : Interface `activity_main.xml` en mode Split / Design]**

### 2. Deuxième activité (`welcom_activity.xml`)
Interface composée d'un `LinearLayout` vertical centré contenant un `TextView` (`@+id/tvWelcome`) affichant les informations transférées sous forme de paragraphe.

> **[CAPTURE D'ÉCRAN 2 : Interface `welcom_activity.xml` en mode Split / Design]**

---

## II. Gestion des événements et transfert de données

### 1. Activité de départ (`MainActivity.java`)
- Liaison des composants (`edtnom`, `edtprenom`, `edtmail`, `envoyer`) dans `onCreate()` via `findViewById()`.
- Au clic sur `envoyer` :
  - Récupération des valeurs saisies (`getnom`, `getprenom`, `getmail`).
  - Création de l'Intent explicite : `Intent myintent = new Intent(MainActivity.this, WelcomeActivity.class);`.
  - Ajout des données via `putExtra("name", getnom)`, `putExtra("lastname", getprenom)`, `putExtra("mymail", getmail)`.
  - Démarrage de la seconde activité avec `startActivity(myintent);`.

> **[CAPTURE D'ÉCRAN 3 : Code complet de `MainActivity.java`]**

### 2. Activité cible (`WelcomeActivity.java` et `AndroidManifest.xml`)
- Déclaration de `WelcomeActivity` dans `AndroidManifest.xml`.
- Récupération de `tvWelcome` dans `onCreate()` après `setContentView(R.layout.welcom_activity)`.
- Extraction des extras via `getIntent().getExtras().getString(...)` pour les clés `"name"`, `"lastname"` et `"mymail"`.
- Affichage du message de bienvenue dans le `TextView` avec `setText(...)`.

> **[CAPTURE D'ÉCRAN 4 : Code complet de `WelcomeActivity.java` et `AndroidManifest.xml`]**

> **[CAPTURE D'ÉCRAN 5 : Exécution sur l'émulateur — Saisie dans `MainActivity` et affichage dans `WelcomeActivity`]**

---

## Conclusion
Ce TP4 m'a permis de maîtriser la navigation entre plusieurs écrans Android via les **Intents explicites** ainsi que le passage et la récupération de paramètres entre activités avec `putExtra()` et `getIntent().getExtras()`.
