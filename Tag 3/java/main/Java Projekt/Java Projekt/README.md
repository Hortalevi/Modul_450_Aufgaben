# Java Projekt

## 1. Hello World (ohne Maven)
    cd HelloWorld
    javac HelloWorld.java
    java HelloWorld

## 2. Maven-Projekt (Quickstart-Struktur)
    cd mein-erstes-projekt
    mvn package
    java -cp target/mein-erstes-projekt-1.0-SNAPSHOT.jar ch.tbz.App

## 3. Vorgegebene Tests laufen lassen
    mvn test
Erwartet: Tests run: 1, Failures: 0, Errors: 0 -> BUILD SUCCESS

Getestet mit OpenJDK 21 und Apache Maven 3.9.11.
