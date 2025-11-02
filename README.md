# 📚 Projet — Application de gestion de bibliothèque (BiblioApp)

## 🧾 Contexte  
Cette application Spring Boot permet de gérer une bibliothèque simple avec :
- des **livres (Book)**  
- des **membres (Member)**  
- et des **emprunts (Loan)**  

La base de données utilisée est **H2 (en mémoire)**.

---

## 🧩 Entités principales

| Entité | Attributs principaux | Relation |
|--------|----------------------|-----------|
| **Book** | id, title, author, available | OneToMany avec Loan |
| **Member** | id, name, email | OneToMany avec Loan |
| **Loan** | id, loanDate, returnDate, book, member | ManyToOne vers Book & Member |

---

## ⚙️ Endpoints principaux (API REST)

### 📘 BookController
| Méthode | Endpoint | Description |
|----------|-----------|-------------|
| GET | `/api/books` | Liste tous les livres |
| GET | `/api/books/{id}` | Affiche un livre par ID |
| POST | `/api/books` | Ajoute un livre |
| PUT | `/api/books/{id}` | Met à jour un livre |
| DELETE | `/api/books/{id}` | Supprime un livre |

### 👤 MemberController
| Méthode | Endpoint | Description |
|----------|-----------|-------------|
| GET | `/api/members` | Liste tous les membres |
| POST | `/api/members` | Ajoute un membre |

### 🔗 LoanController
| Méthode | Endpoint | Description |
|----------|-----------|-------------|
| GET | `/api/loans` | Liste des emprunts |
| POST | `/api/loans` | Crée un emprunt (book + member) |

---

## 🧠 Instructions d’exécution

1. Ouvrir le projet dans **IntelliJ IDEA**  
2. Lancer la classe `BiblioApplication.java`  
3. L’application démarre sur **http://localhost:8081**  
4. Accéder à la base H2 : [http://localhost:8081/h2-console](http://localhost:8081/h2-console)
   - JDBC URL : `jdbc:h2:mem:testdb`
   - Username : `sa`
   - Password : *(laisser vide)*  
5. Tester les endpoints avec **Postman**

---

## 💻 Exemple de tests Postman

# Ajouter un livre
**POST** `/api/books`
```json
{
  "title": "Le Petit Prince",
  "author": "Antoine de Saint-Exupéry",
  "available": true
}
{
  "name": "Nourel houda Trabelsi",
  "email": "nourelhouda.trabelsi@example.com"
}
 #Créer un emprunt

POST /api/loans

{
  "book": { "id": 1 },
  "member": { "id": 1 },
  "returnDate": "2025-12-01"
}
