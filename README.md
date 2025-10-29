# Projet SOLID en Java

## 📋 Présentation générale

Ce projet illustre l'application des **principes SOLID** en langage Java. Chaque principe est présenté en deux versions :
- **Avant** : une implémentation non conforme au principe
- **Après** : une version améliorée respectant le principe SOLID correspondant

## 🎯 Les principes SOLID

1. **SRP** (Single Responsibility Principle) - Principe de responsabilité unique
2. **OCP** (Open/Closed Principle) - Principe ouvert/fermé
3. **LSP** (Liskov Substitution Principle) - Principe de substitution de Liskov
4. **ISP** (Interface Segregation Principle) - Principe de ségrégation des interfaces
5. **DIP** (Dependency Inversion Principle) - Principe d'inversion des dépendances

## 📁 Structure du projet

```
projet-solid/
│
├── SRP/
│   ├── avant/
│   └── apres/
│
├── OCP/
│   ├── avant/
│   └── apres/
│
├── LSP/
│   ├── avant/
│   └── apres/
│
├── ISP/
│   ├── avant/
│   └── apres/
│
└── DIP/
    ├── avant/
    └── apres/
```

Chaque principe correspond à un sous-dossier contenant deux packages :
- **avant** : code non conforme au principe
- **apres** : code corrigé et conforme au principe

## 🚀 Compilation et exécution

### Prérequis
- Java JDK 8 ou supérieur
- Terminal/Invite de commandes

### Compilation

Se placer à la racine du projet et exécuter la commande suivante :

```bash
javac sous_dossier/package/*.java
```

**Exemples :**
```bash
javac SRP/avant/*.java
javac SRP/apres/*.java
javac OCP/avant/*.java
javac OCP/apres/*.java
```

### Exécution

Se placer à la racine du projet et exécuter la commande suivante :

```bash
java sous_dossier.package.Main
```

**Exemples :**
```bash
java SRP.avant.Main
java SRP.apres.Main
java OCP.avant.Main
java OCP.apres.Main
```

## 📝 Auteur

**Anou 22U2089**

## 🔗 Liens

- [Repository GitHub](https://github.com/VanelleAnou/devoir-SOLID-anou_22U2089)
