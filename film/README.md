# RecomApp - Application de Recommandations

Une application Spring Boot pour gérer des utilisateurs, des médias (livres/films), des avis et des recommandations.

## 🚀 Fonctionnalités

- **Gestion des Utilisateurs** : CRUD complet pour les utilisateurs
- **Gestion des Médias** : CRUD pour les livres et films
- **Système d'Avis** : Les utilisateurs peuvent noter et commenter les médias
- **Recommandations** : Algorithme de recommandation basé sur les préférences utilisateur

## 🏗️ Architecture

```
src/main/java/ma/emsi/film/
├── domain/
│   ├── entity/          # Entités JPA
│   └── dto/             # Data Transfer Objects
├── repository/          # Repositories JPA
├── service/             # Interfaces et implémentations des services
├── controller/          # Controllers REST
└── config/              # Configuration Spring
```

## 📊 Entités

### User
- `id` : Long
- `username` : String (unique)
- `email` : String (unique)
- `password` : String

### Media
- `id` : Long
- `title` : String
- `type` : String ("Book" ou "Movie")
- `genre` : String
- `description` : String

### Review
- `id` : Long
- `rating` : Double
- `comment` : String
- `userId` : Long
- `mediaId` : Long

### Recommendation
- `id` : Long
- `userId` : Long
- `recommendedMedia` : List<Media>

## 🔗 Endpoints API

### Users
- `GET /users` - Récupérer tous les utilisateurs
- `GET /users/{id}` - Récupérer un utilisateur par ID
- `POST /users` - Créer un nouvel utilisateur
- `PUT /users/{id}` - Mettre à jour un utilisateur
- `DELETE /users/{id}` - Supprimer un utilisateur

### Media
- `GET /media` - Récupérer tous les médias
- `GET /media/{id}` - Récupérer un média par ID
- `POST /media` - Créer un nouveau média
- `PUT /media/{id}` - Mettre à jour un média
- `DELETE /media/{id}` - Supprimer un média

### Reviews
- `GET /reviews/media/{mediaId}` - Récupérer les avis d'un média
- `GET /reviews/user/{userId}` - Récupérer les avis d'un utilisateur
- `POST /reviews` - Créer un nouvel avis

### Recommendations
- `GET /recommendations/{userId}` - Récupérer les recommandations pour un utilisateur

## 🛠️ Technologies

- **Spring Boot 3.5.6**
- **Spring Data JPA**
- **H2 Database** (développement)
- **MySQL** (production)
- **Lombok**
- **ModelMapper**
- **Maven**

## 🚀 Démarrage

1. Cloner le projet
2. Exécuter `mvn clean install`
3. Lancer l'application avec `mvn spring-boot:run`
4. Accéder à l'application sur `http://localhost:8080`
5. Console H2 disponible sur `http://localhost:8080/h2-console`

## 📝 Configuration

La configuration de base de données se trouve dans `src/main/resources/application.properties` :
- H2 en mémoire pour le développement
- MySQL configuré pour la production (commenté)

## 🔧 Exemples d'utilisation

### Créer un utilisateur
```bash
curl -X POST http://localhost:8080/users \
  -H "Content-Type: application/json" \
  -d '{"username": "john_doe", "email": "john@example.com"}'
```

### Créer un média
```bash
curl -X POST http://localhost:8080/media \
  -H "Content-Type: application/json" \
  -d '{"title": "Inception", "type": "Movie", "genre": "Sci-Fi", "description": "A mind-bending thriller"}'
```

### Créer un avis
```bash
curl -X POST http://localhost:8080/reviews \
  -H "Content-Type: application/json" \
  -d '{"rating": 4.5, "comment": "Excellent film!", "userId": 1, "mediaId": 1}'
```

### Obtenir des recommandations
```bash
curl http://localhost:8080/recommendations/1
```
