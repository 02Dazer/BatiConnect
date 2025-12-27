# BatiConnect
<img src="/src/main/resources/images/logo.png" alt="BatiConnect Logo" width="200"/>

Application de gestion de chantiers et communication client.

##  Description

**BatiConnect** est une application Java destinée à la **gestion et au suivi des chantiers** pour les entreprises du **secteur du BTP (Bâtiment et Travaux Publics)**.
Développée avec **JavaFX** pour l’interface graphique et **PostgreSQL** pour la base de données, elle permet de **centraliser la gestion du personnel, des projets, du matériel et des clients** dans un environnement simple, visuel et performant.

L’objectif principal est d’améliorer la **productivité**, la **traçabilité** et la **communication** entre les différents acteurs d’un chantier.


##  Fonctionnalités principales

* **Gestion des employés** : ajout, modification, suppression et consultation des fiches employés
* **Suivi des chantiers** : création et suivi des projets avec états d’avancement
* **Gestion du matériel** : inventaire, disponibilité, maintenance et affectation
* **Gestion des clients** : base de données clients et historique des projets
* **Tableau de bord** : indicateurs clés et graphiques de suivi
* **Authentification sécurisée** : rôles Administrateur / Employé
* **Base PostgreSQL** : stockage fiable et relationnel des données
* **Interface JavaFX** : design moderne et réactif


## Structure du Projet

```
BatiConnect/
├── pom.xml
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── baticonnect/
│   │   │           ├── controllers/
│   │   │           │   ├── AccueilController.java
│   │   │           │   ├── ChefChantierController.java
│   │   │           │   ├── ClientController.java
│   │   │           │   ├── GerantController.java
│   │   │           │   ├── LoginController.java
│   │   │           │   ├── ParametersController.java
│   │   │           │   └── SignupController.java
│   │   │           ├── dao/
│   │   │           │   ├── MaterielDAO.java
│   │   │           │   ├── MessageDAO.java
│   │   │           │   ├── OuvrierDAO.java
│   │   │           │   ├── ProjetDAO.java
│   │   │           │   ├── RapportDAO.java
│   │   │           │   └── UtilisateurDAO.java
│   │   │           ├── models/
│   │   │           │   ├── Materiel.java
│   │   │           │   ├── Message.java
│   │   │           │   ├── Ouvrier.java
│   │   │           │   ├── Projet.java
│   │   │           │   ├── Rapport.java
│   │   │           │   └── Utilisateur.java
│   │   │           ├── services/
│   │   │           │   ├── DocumentService.java
│   │   │           │   ├── MaterielService.java
│   │   │           │   ├── OuvrierService.java
│   │   │           │   ├── ProjetService.java
│   │   │           │   ├── RapportService.java
│   │   │           │   └── UserService.java
│   │   │           ├── utils/
│   │   │           │   ├── DatabaseInitializer.java
│   │   │           │   ├── DBConnection.java
│   │   │           │   ├── LanguageManager.java
│   │   │           │   ├── PDFGenerator.java
│   │   │           │   ├── ReportGenerator.java
│   │   │           │   ├── ThemeManager.java
│   │   │           │   └── UTF8Control.java
│   │   │           └── Main.java
│   │   └── resources/
│   │       ├── config/
│   │       │   └── config.properties
│   │       ├── images/
│   │       ├── lang/
│   │       │   ├── messages_ar.properties
│   │       │   ├── messages_en.properties
│   │       │   └── messages_fr.properties
│   │       ├── sql/
│   │       │   ├── data.sql
│   │       │   └── schema.sql
│   │       ├── styles/
│   │       │   ├── styles-gerant.css
│   │       │   ├── theme-clair.css
│   │       │   └── theme-sombre.css
│   │       └── view/
│   │           ├── accueil.fxml
│   │           ├── chefChantier.fxml
│   │           ├── client.fxml
│   │           ├── gerant.fxml
│   │           ├── login.fxml
│   │           ├── parameters.fxml
│   │           └── signup.fxml
│   └── test/
│       └── java/
│           └── com/
│               └── baticonnect/
│                   └── (Tests unitaires)
├── target/
└── user_profiles/
```


## Prérequis

Avant d’exécuter le projet, installez :

* **Java JDK 17** ou supérieur
* **Apache Maven 3.8+**
* **PostgreSQL 14+**
* **JavaFX SDK** (si non inclus dans votre IDE)
* **IDE recommandé :** IntelliJ IDEA, Eclipse, ou VS Code


## Installation et Configuration

### 1️⃣ Cloner le dépôt

```bash
git clone https://github.com/<ton-nom-utilisateur>/BatiConnect.git
cd BatiConnect
```

### 2️⃣ Configurer la base de données PostgreSQL

1. Créez une base de données nommée :

   ```sql
   CREATE DATABASE bati_connect;
   ```
2. Importez les tables et données :

   ```bash
   psql -U postgres -d bati_connect -f sql/schema.sql
   psql -U postgres -d bati_connect -f sql/data.sql
   ```
3. Vérifiez la connexion dans la classe `DatabaseConnection.java` :

   ```java
   private static final String URL = "jdbc:postgresql://localhost:5432/bati_connect";
   private static final String USER = "postgres";
   private static final String PASSWORD = "votre_mot_de_passe";
   ```

### 3️⃣ Compiler le projet

```bash
mvn clean install
```

### 4️⃣ Lancer l’application

```bash
mvn javafx:run
```



##  Tests

Les tests unitaires sont réalisés avec **JUnit 5**.
Pour exécuter les tests :

```bash
mvn test
```

Les tests sont situés dans :

```
src/test/com/baticonnect/tests/
```



##  Interface Graphique (JavaFX)

L’application utilise **JavaFX** pour son interface.
Les fichiers `.fxml` sont situés dans `src/main/resources/views/`.
Chaque interface est reliée à un **contrôleur JavaFX** dans le dossier `controllers/`.

Exemples d’écrans :

* Page de connexion
* Tableau de bord
* Gestion des employés
* Gestion des chantiers
* Gestion du matériel



##  Contribuer

Les contributions sont les bienvenues !

### Étapes :

1. **Fork** le projet
2. **Créez une branche** :

   ```bash
   git checkout -b feature/nouvelle-fonctionnalite
   ```
3. **Faites vos modifications**
4. **Committez vos changements** :

   ```bash
   git commit -am "Ajout de la fonctionnalité X"
   ```
5. **Poussez** :

   ```bash
   git push origin feature/nouvelle-fonctionnalite
   ```
6. **Ouvrez une pull request**

### Bonnes pratiques :

* Respecter les **conventions Java** et **JavaFX MVC**
* Ajouter des **tests JUnit** pour chaque nouvelle fonctionnalité
* Documenter le code avec des **commentaires JavaDoc**



## Licence

Ce projet est distribué sous la licence **MIT**.
Voir le fichier [`LICENSE.txt`](LICENSE.txt) pour plus de détails.
BatiConnect: Application Java Desktop (JavaFX + Maven) pour gérer les projets de construction et améliorer la communication entre chef de chantier, responsable et clients. Fonctionnalités CRUD complètes, tableaux de bord, et interface client dédiée.
