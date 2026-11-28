# JWT Spring Security

> **TP 1 — Authentification avec JWT et Spring Security**
> Module : *Sécurité des systèmes distribués* — Master SDIA (ENSET Mohammedia)

Ce projet met en place une **authentification stateless** pour une API REST Spring Boot, à l'aide des **JSON Web Tokens (JWT)** et de **Spring Security**.

---

## Objectifs

- Comprendre le fonctionnement de l'authentification stateless par rapport à l'authentification par session
- Configurer Spring Security avec une `SecurityFilterChain` personnalisée
- Générer un token JWT signé lors de la connexion de l'utilisateur
- Valider le token à chaque requête et protéger les endpoints de l'API
- Mettre en place une autorisation basée sur les rôles (ex. `USER`, `ADMIN`)


## Fonctionnement

```
┌────────┐   1. POST /auth/login (username, password)   ┌────────────┐
│ Client │ ───────────────────────────────────────────▶ │  API       │
│        │ ◀─────────────────────────────────────────── │  Spring    │
│        │   2. Renvoie un JWT signé                    │  Boot      │
│        │                                              │            │
│        │   3. GET /api/... + Authorization: Bearer    │            │
│        │ ───────────────────────────────────────────▶ │  Vérifie   │
│        │ ◀─────────────────────────────────────────── │  le token  │
└────────┘   4. Ressource protégée (si token valide)    └────────────┘
```

1. L'utilisateur envoie ses identifiants à l'endpoint de connexion.
2. L'`AuthenticationManager` les vérifie, puis le serveur renvoie un JWT signé contenant le nom d'utilisateur, les rôles (`scope`) et la date d'expiration.
3. Le client ajoute le token dans l'en-tête `Authorization: Bearer <token>` de chaque requête.
4. Spring Security décode le token et vérifie sa signature et sa date d'expiration. S'il est valide, la requête atteint le contrôleur, sinon, l'API renvoie `401 Unauthorized` (ou `403 Forbidden` si le rôle est insuffisant).



## Structure du projet

```
jwt-sdia/
├── src/
│   ├── main/
│   │   ├── java/.../jwtsdia/
│   │   │   ├── JwtSdiaApplication.java      # Point d'entrée
│   │   │   ├── config/SecurityConfig.java   # SecurityFilterChain, JwtEncoder/Decoder
│   │   │   └── web/                         # Contrôleurs d'authentification et de test
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── pom.xml
├── mvnw / mvnw.cmd
└── README.md
```

---

## Démarrage

### Prérequis
- JDK 17 ou supérieur
- Git

### Lancer l'application

```bash
git clone https://github.com/Taoufik-KEHAL/JWT-Spring-Security.git
cd JWT-Spring-Security
./mvnw spring-boot:run        # Windows : mvnw.cmd spring-boot:run
```

L'API démarre sur `http://localhost:8080`.

---

## Tester l'API

**1. Obtenir un token**

```bash
curl -X POST http://localhost:8080/auth/login \
     -d "username=user1" -d "password=1234"
```

Réponse :

```json
{ "access-token": "eyJhbGciOiJIUzUxMiJ9..." }
```

**2. Appeler un endpoint protégé**

```bash
curl http://localhost:8080/api/profile \
     -H "Authorization: Bearer <votre-token>"
```

**3. Sans token** : l'API renvoie `401 Unauthorized`.

> Adaptez les chemins des endpoints et les utilisateurs de démonstration ci-dessus à ceux définis dans vos contrôleurs et dans `SecurityConfig`.

