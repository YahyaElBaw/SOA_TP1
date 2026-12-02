# TP1 SOA — Service Web REST & Clients (Java Spring Boot & PHP)

Atelier SOA (L3 MDW — ISET) portant sur la création d'un service Web REST de gestion d'utilisateurs avec **Spring Boot / Spring Data JPA / MySQL** et sa consommation par un client Web **Thymeleaf** et un client **PHP**.

## Architecture du projet

- **`restdemo/`** (`isetjb.soa:UsersAPI`, port `8099`) : Fournisseur du service REST CRUD connecté à la base MySQL `restdemo`.
- **`restclientdemo/`** (`isetjb.soa:UsersFrontEnd`, port `8090`) : Application Web front-end utilisant `RestTemplate` (`UtilisateurProxy`) et des vues Thymeleaf.
- **`client_php/`** (`client.php`) : Script client PHP consommant l'API REST via `cURL` (exécutable en CLI ou via Apache/XAMPP).

## Endpoints REST exposés (`http://localhost:8099/utilisateurs`)

| Méthode | Chemin | Description |
| :--- | :--- | :--- |
| `GET` | `/utilisateurs` | Liste tous les utilisateurs |
| `GET` | `/utilisateurs/{login}` | Retourne un utilisateur par son `login` |
| `POST` | `/utilisateurs` | Crée un nouvel utilisateur (corps JSON) |
| `PUT` | `/utilisateurs` | Met à jour un utilisateur existant (corps JSON) |
| `DELETE` | `/utilisateurs/{login}` | Supprime un utilisateur |

## Prérequis & Exécution

- Java 17, Maven 3.9+
- MySQL (XAMPP sur `localhost:3306`, utilisateur `root`, mot de passe vide, base créée automatiquement via `createDatabaseIfNotExist=true`)
- PHP 8+ avec extension `curl`

### Démarrer le fournisseur REST (`restdemo`)
```bash
cd restdemo
mvn spring-boot:run
```

### Démarrer le client Web Thymeleaf (`restclientdemo`)
```bash
cd restclientdemo
mvn spring-boot:run
```
Accès navigateur : `http://localhost:8090/`

### Tester le client PHP
```bash
php client_php/client.php
```
