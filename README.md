# Spring Boot GraphQL Produit API

Ce projet est une API GraphQL construite avec Spring Boot pour gérer des produits et leurs catégories.

## Prérequis

- Java 17
- Maven
- MySQL

## Configuration de la Base de Données

1. Créez une base de données MySQL nommée `graphql_db` :
```sql
CREATE DATABASE graphql_db;
```

2. Configurez les identifiants de la base de données dans `src/main/resources/application.properties` :
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/graphql_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=medou
spring.datasource.password=1234
```

## Installation et Démarrage

1. Clonez le projet
2. Naviguez vers le dossier du projet
3. Exécutez les commandes suivantes :

```bash
# Compilation et installation
mvn clean install

# Démarrage de l'application
mvn spring-boot:run
```

## Structure du Projet

```
src/main/java/com/example/demo/
├── config/
│   └── GraphQLConfig.java
├── controller/
│   ├── CategorieController.java
│   ├── GraphiQLController.java
│   └── ProduitController.java
├── model/
│   ├── Categorie.java
│   └── Produit.java
└── repository/
    ├── CategorieRepository.java
    └── ProduitRepository.java
```

## Accès à l'Interface GraphiQL

L'interface GraphiQL est accessible à :
- http://localhost:8080/graphiql.html

## Exemples de Requêtes GraphQL

### Lister toutes les catégories
```graphql
query {
  categories {
    id
    nom
  }
}
```

### Lister tous les produits
```graphql
query {
  produits {
    id
    nom
    prix
    categorie {
      id
      nom
    }
  }
}
```

### Ajouter une catégorie
```graphql
mutation {
  ajouterCategorie(input: {
    nom: "Électronique"
  }) {
    id
    nom
  }
}
```

### Ajouter un produit
```graphql
mutation {
  ajouterProduit(input: {
    nom: "Laptop",
    prix: 999.99,
    categorieId: "1"
  }) {
    id
    nom
    prix
    categorie {
      nom
    }
  }
}
```

### Modifier un produit
```graphql
mutation {
  modifierProduit(id: "1", input: {
    nom: "Laptop Pro",
    prix: 1299.99,
    categorieId: "1"
  }) {
    id
    nom
    prix
  }
}
```

### Supprimer un produit
```graphql
mutation {
  supprimerProduit(id: "1")
}
```

## Configuration Technique

### GraphQL
- Le schéma GraphQL est défini dans `src/main/resources/graphql/schema.graphqls`
- L'interface GraphiQL est configurée avec une page HTML personnalisée dans `src/main/resources/static/graphiql.html`

### Spring Boot
- Version : 3.2.0
- JPA/Hibernate pour la persistance des données
- Configuration CORS activée pour permettre les requêtes depuis l'interface GraphiQL

## Dépendances Principales

- spring-boot-starter-web
- spring-boot-starter-graphql
- spring-boot-starter-data-jpa
- mysql-connector-j
- spring-boot-devtools

## Notes de Développement

1. La configuration CORS est activée pour permettre les requêtes depuis l'interface GraphiQL
2. L'interface GraphiQL utilise des CDN fiables pour React et GraphiQL
3. La base de données est automatiquement mise à jour avec les entités (spring.jpa.hibernate.ddl-auto=update)
4. Les logs SQL sont activés pour le débogage (spring.jpa.show-sql=true)

## Dépannage

Si vous rencontrez des problèmes d'accès à GraphiQL :
1. Vérifiez que la base de données MySQL est en cours d'exécution
2. Assurez-vous que les identifiants de la base de données sont corrects
3. Vérifiez les logs de l'application pour d'éventuelles erreurs
4. Videz le cache du navigateur si nécessaire