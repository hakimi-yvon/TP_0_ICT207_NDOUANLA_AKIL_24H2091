# TP 0 - Programmation orientée objet en Java

## Informations Générales
- Auteur : NDOUANLA AKIL
- Numéro Étudiant : 24H2091
- Matière : ICT 207 - Développement Logiciel en Java
- Année Universitaire : 2025-2026
- Email : yvonndouanla@gmail.com

## Description du Projet
Ce projet contient une série d'exercices de programmation orientée objet en Java, organisés en différents dossiers correspondant aux diapositives du cours. Chaque exercice met en pratique des concepts spécifiques de la POO en Java.

## Structure du Projet

TP_0 :
Structure principale du TP :

TP_0_ICT207_NDOUANLA_AKIL_24H2091
├── Exo_diapo_22_24               # Package des Points
│   ├── Point.java                # constructeur
│   └── TestPoint.java            # classe de test
├── Exo_diapo_34                  # Package des divisions
│   ├── Division.java             # constructeur
│   └── TestDivision.java         # classe de test
├── Exo_diapo_53                  # Package de la voiture
│   ├── Voiture.java              # constructeur
│   ├── VoitureElectrique.java    #-/-
│   └── testVoiture.java          # classe de test
├── Exo_diapo_55                  # Package polymorphisme
│   ├── Bateau.java               # constructeur
│   ├── Testpolymorphisme.java    # classe de test
│   ├── Train.java                # constructeur
│   ├── Vehicule.java             #-/-
│   └── Voiture.java              #-/-
└── README.md

## Exercice 1 : Classe Point (Diapos 22-24)

Objectif :
Implémenter une classe Point représentant un point dans un plan 2D.

Fonctionnalités :
- Constructeur par défaut Point()
- Constructeur paramétré Point(double x, double y)
- Constructeur de copie Point(Point p)
- afficher() : affiche les coordonnées
- distance(Point p) : calcule la distance entre deux points
- deplacer(double dx, double dy) : déplace le point

Exécution :
javac Exo_diapo_22_24/Point.java Exo_diapo_22_24/TestPoint.java
java TP_0_ICT207_NDOUANLA_AKIL_24H2091.Exo_diapo_22_24.TestPoint

## Exercice 2 : Méthodes d’instance et de classe (Diapo 34)

Objectif :
Démontrer la différence entre méthodes d’instance et méthodes statiques.

Fonctionnalités :
- Méthode d’instance : diviser(double a, double b)
- Méthode statique : diviser_static(double a, double b)

Exécution :
javac Exo_diapo_34/Division.java Exo_diapo_34/TestDivision.java
java TP_0_ICT207_NDOUANLA_AKIL_24H2091.Exo_diapo_34.TestDivision

## Exercice 3 : Héritage et redéfinition (Diapo 53)

Objectif :
Illustrer l’héritage entre Voiture et VoitureElectrique.

Fonctionnalités :
- Classe Voiture : nom, puissance, estDemarre, vitesse
- Méthodes : demarrer(), accelerer(double v), afficher()
- Classe VoitureElectrique : typeChargeur
- Redéfinition de afficher()

Exécution :
javac Exo_diapo_53/Voiture.java Exo_diapo_53/VoitureElectrique.java Exo_diapo_53/testVoiture.java
java TP_0_ICT207_NDOUANLA_AKIL_24H2091.Exo_diapo_53.testVoiture

## Exercice 4 : Polymorphisme (Diapo 55)

Objectif :
Démontrer le polymorphisme avec une hiérarchie de véhicules.

Fonctionnalités :
- Vehicule : seDeplacer()
- Voiture : "Roulant sur la route"
- Bateau : "Flottant au dessus de l'eau"
- Train : "Roulant sur les rails"

Exécution :
javac Exo_diapo_55/Vehicule.java Exo_diapo_55/Voiture.java Exo_diapo_55/Bateau.java Exo_diapo_55/Train.java Exo_diapo_55/Testpolymorphisme.java
java TP_0_ICT207_NDOUANLA_AKIL_24H2091.Exo_diapo_55.Testpolymorphisme

## Remarques
- Assurez-vous d’avoir installé le JDK.
- Respectez les noms des packages pour éviter les erreurs de compilation.
