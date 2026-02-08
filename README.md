# TP Store API – Gestion d’Articles

Ce projet est une API REST basée sur Spring Boot, destinée à gérer un catalogue d’articles.

---

## 🛠️ Technologies utilisées

* Java 17
* Spring Boot 3.5.10
* MySQL
* Gradle

---

## ⚙️ Installation et Configuration

1. **Base de données** : créer une base de donné MySQL, par défaut `store`.
2. **Configuration** : modifier `src/main/resources/application.properties` :

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/store
spring.datasource.username=root
spring.datasource.password=root
```

3. **Lancement** : exécuter la classe `.\gradlew bootRun` depuis votre terminal depuis \store\store.

---

## 🚪 Routes API et Codes de Réponse

Toutes les routes commencent par **`/articles`**. Les réponses sont encapsulées dans la classe `Response<T>` :

```json
{
  "code": "202",
  "message": "Message métier traduit selon la langue",
  "data": { ... }
}
```

`GET /articles`
Récupérer la liste de tous les articles
* Code succès : 202
* Code erreur : aucun

`GET /articles/{id}`
Récupérer un article par son ID
* Code succès : 202
* Code erreur : 703 (article non trouvé)

`POST /articles`
Créer un nouvel article
* Code succès : 202
* Code erreur : aucun

`POST /articles (avec ID)`
Mettre à jour un article existant
* Code succès : 203
* Code erreur : aucun

`DELETE /articles/{id}`
Supprimer un article par son ID
* Code succès : 202
* Code erreur : 703 (article non trouvé)

> Les messages sont traduits automatiquement selon la langue configurée (`fr` par défaut, `en` possible via `LocaleHelper`).


