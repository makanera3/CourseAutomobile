# Projet Course Automobile – Java et Docker

## 1. Présentation du projet

Le projet Course Automobile consiste à développer une application Java permettant de simuler une course entre plusieurs voitures.

L'application permet de gérer les participants, de simuler leur progression et d'afficher le classement final.

Une simulation automatique a également été mise en place afin de permettre l'exécution sans intervention de l'utilisateur, notamment dans un environnement Docker et Jenkins.

## 2. Organisation du projet

Fichier

Description

Voiture.java ---------------------------> Représente une voiture et ses caractéristiques.

Course.java   ---------------------------> Gère la course et son déroulement.

VoitureRunnable.java    -----------------> Permet l'exécution concurrente d'une voiture.

SimulationAutomatique.java --------------> Lance automatiquement la simulation.

VerificationTests.java -------------------> Contient les tests de vérification.

Dockerfile ---------------------------------> Permet de construire l'image Docker.

**Dépôt GitHub du projet :**

https://github.com/makanera3/CourseAutomobile

## 2. Technologies utilisées

- Java 21
- Docker
- Git et GitHub
- Jenkins
- GitHub Codespaces

## 3. Récupérer le projet

Pour récupérer le projet, exécuter les commandes suivantes :

```bash
git clone https://github.com/makanera3/CourseAutomobile.git
cd CourseAutomobile
```

## 4. Construire l'image Docker

Construire l'image Docker nommée `course-automobile` :

```bash
docker build -t course-automobile .
```

## 5. Lancer le conteneur

Exécuter la simulation dans un conteneur Docker :

```bash
docker run --name course-automobile-test course-automobile
```

La simulation démarre automatiquement et affiche la progression des voitures ainsi que le classement final.

Le conteneur s'arrête normalement lorsque la course est terminée.

## 6. Vérifier les conteneurs

Afficher tous les conteneurs, y compris ceux qui sont arrêtés :

```bash
docker ps -a
```

## 7. Consulter les logs

Afficher les logs de la simulation :

```bash
docker logs course-automobile-test
```

## 8. Vérifier le code de sortie

Exécuter :

```bash
docker inspect course-automobile-test --format='{{.State.ExitCode}}'
```

Le résultat attendu est `0`, ce qui signifie que l'application s'est terminée normalement.

## 9. Pipeline Jenkins

Le pipeline Jenkins permet de :

1. Récupérer le projet depuis GitHub.
2. Compiler les fichiers Java.
3. Exécuter les cinq tests.
4. Vérifier le bon fonctionnement de la simulation automatique.


## 10. Résultat attendu

À la fin de la simulation, le programme affiche le classement final des voitures :

1. Ferrari
2. Mercedes
3. BMW

Le message `Fin de la simulation` confirme la fin normale de l'exécution.

---
