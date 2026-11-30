# 🎓 PortailBourseApp — Gestion des Bourses Universitaires

![Java](https://img.shields.io/badge/Java-17%20LTS-orange?logo=openjdk)
![Jakarta EE](https://img.shields.io/badge/Jakarta%20EE-10.0-blue?logo=eclipseide)
![Apache Tomcat](https://img.shields.io/badge/Apache%20Tomcat-10.1.62-yellow?logo=apachetomcat)
![SQL Server](https://img.shields.io/badge/SQL%20Server-Express-red?logo=microsoftsqlserver)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36?logo=apachemaven)

Application Web développée en **Jakarta EE 10** dans le cadre du module **Développement Java EE** à l'**Institut Supérieur de Gestion de Tunis (ISG)**.  
Le projet illustre l'évolution progressive d'une architecture **MVC stricte** (Servlets, JSP, JavaBeans) vers une application multi-tiers complète intégrant la **persistance relationnelle sous Microsoft SQL Server (JDBC / DAO)** et un **tableau de bord statistique dynamique**.

---

## ✨ Fonctionnalités Principales

- **Saisie & Validation Défensive :** Formulaire Web ergonomique avec contrôle côté serveur des champs obligatoires, gestion des exceptions numériques (`NumberFormatException`) et vérification des bornes métier (`moyenne` entre `0` et `20`, valeurs positives).
- **Évaluation Automatique d'Éligibilité :** Calcul instantané de la décision de la commission et du montant alloué selon les critères socio-académiques.
- **Modularité des Vues JSP :** En-tête (`header.jsp`) et pied de page (`footer.jsp`) réutilisables via la directive `<%@ include %>`, combinés à une feuille de style externe (`css/style.css`) et au rendu sans scriptlet (`EL` & `JSTL 3.0`).
- **Persistance Sécurisée (JDBC & DAO) :** Enregistrement et consultation des demandes dans la base `isg_bourse_db` via `PreparedStatement` et gestion centralisée des connexions par le patron **Singleton** (`DBConnection`).
- **Tableau de Bord Statistique (KPI) :** Visualisation temps réel de 4 indicateurs clés et historique complet des candidatures avec badges d'état (`Accordé` / `Refusé`).

---

## 📊 Règles Métier d'Attribution

| Niveau d'Attribution | Condition Académique | Condition Sociale | Décision | Montant Alloué |
| :--- | :---: | :---: | :--- | :---: |
| **Bourse Complète (Taux Plein)** | `moyenne >= 12.0` | `revenuParental <= 12 000 TND` | Accordée | **1 200 TND** |
| **Demi-Bourse (Taux Partiel)** | `moyenne >= 10.0` | `revenuParental <= 18 000 TND` | Accordée | **600 TND** |
| **Non Éligible** | Critères non atteints | Critères non atteints | Refusée | **0 TND** |

---

## 🏗️ Architecture du Projet

```text
PortailBourseApp/
├── database/                      # Script DDL de création de la base et de la table SQL Server
├── Screenshots/                   # Captures d'écran de l'application
├── src/main/
│   ├── java/tn/isg/
│   │   ├── bourse/
│   │   │   ├── controller/        # BourseController, SoumissionBourseServlet, DashboardServlet
│   │   │   └── model/             # CandidatBourse (JavaBean & logique métier)
│   │   ├── dao/                   # DemandeBourseDAO (CRUD & agrégations SQL)
│   │   ├── models/                # StatistiquesBourseBean (JavaBean KPI)
│   │   └── utils/                 # DBConnection (Singleton JDBC)
│   └── webapp/
│       ├── css/style.css          # Feuille de style globale
│       ├── WEB-INF/web.xml        # Configuration du déploiement (welcome-file)
│       ├── saisieCandidat.jsp     # Formulaire de candidature
│       ├── traitementDirect.jsp   # Traitement direct (Approche Model 1)
│       ├── resultatMVC.jsp        # Bulletin de décision MVC (en mémoire)
│       ├── resultat.jsp           # Confirmation après persistance en base
│       ├── dashboard.jsp          # Tableau de bord statistique (JSTL)
│       ├── header.jsp             # En-tête modulaire
│       └── footer.jsp             # Pied de page modulaire
└── pom.xml                        # Dépendances Maven (Jakarta Servlet, JSTL 3.0, mssql-jdbc)
```

---

## 🚀 Installation et Exécution

### 1. Prérequis
- **JDK 17 LTS** ou supérieur
- **Apache Tomcat 10.1.x** (compatible Jakarta EE 10)
- **Microsoft SQL Server** (Express ou Developer) avec protocole **TCP/IP activé sur le port `1433`**

### 2. Configuration de la Base de Données
1. Ouvrir **SQL Server Management Studio (SSMS)**.
2. Exécuter le script SQL situé dans le dossier `database/` pour créer la base `isg_bourse_db` et la table `DemandesBourse`.
3. Vérifier l'activation de l'authentification SQL Server et mettre à jour vos identifiants dans `src/main/java/tn/isg/utils/DBConnection.java` :
   ```java
   private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=isg_bourse_db;encrypt=false;trustServerCertificate=true";
   private static final String USER = "sa";
   private static final String PASSWORD = "YOUR_PASSWORD";
   ```

### 3. Déploiement sous IntelliJ IDEA
1. Cloner le dépôt :
   ```bash
   git clone https://github.com/USERNAME/PortailBourseApp.git
   ```
2. Ouvrir le dossier `PortailBourseApp` dans **IntelliJ IDEA** et charger les dépendances Maven (`pom.xml`).
3. Configurer un serveur local **Tomcat 10.1** avec l'artefact `PortailBourseApp:war exploded`.
4. Démarrer le serveur : l'application s'ouvre automatiquement sur `http://localhost:8080/PortailBourseApp_war_exploded/`.

---

## 📸 Aperçu de l'Application

### Tableau de Bord Statistique (`/dashboard`)
![Tableau de Bord Statistique](Screenshots/Dashboard.png)

### Formulaire & Validation Côté Serveur
| Formulaire de Candidature | Gestion des Erreurs de Saisie |
| :---: | :---: |
| ![Formulaire](Screenshots/saisieCandidat.png) | ![Validation](Screenshots/Validation.png) |

### Confirmation d'Enregistrement & Persistance SQL Server
| Bulletin de Confirmation (`/soumettreBourse`) | Données Persistées sous SSMS |
| :---: | :---: |
| ![Résultat](Screenshots/Resultat.png) | ![Base de Données](Screenshots/db-Result.png) |