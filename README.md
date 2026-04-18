# 🚀 Dynamic Pricing & Inventory Engine for Cloud Kitchen

## 📌 Overview

A backend system designed for a **multi-brand cloud kitchen** to manage menus, shared inventory, and dynamic pricing.
Built using **Spring Boot**, secured with **JWT authentication**, and deployed using **Docker**.

---

## 🧠 Key Features

* 🔐 **Authentication & Authorization**

  * JWT-based authentication
  * Role-based access (Admin, Manager, Customer)

* 🍽️ **Multi-Brand Menu Management**

  * Each brand has its own menu
  * Menu items linked to recipes

* 📦 **Inventory Management**

  * Shared ingredient inventory
  * Reservation-based stock handling (prevents overselling)

* 💰 **Dynamic Pricing Engine**

  * Price changes based on:

    * Demand surge
    * Stock availability
    * Time of day
  * Implemented using **Strategy Pattern**

* ⚡ **RESTful APIs**

  * Clean and scalable API design
  * API documentation using Swagger

* 🐳 **Dockerized Application**

  * Easy deployment using Docker

---

## 🛠️ Tech Stack

* **Backend:** Java, Spring Boot
* **Security:** Spring Security, JWT
* **Database:** MongoDB Atlas
* **Build Tool:** Maven
* **API Docs:** Swagger (OpenAPI)
* **Containerization:** Docker

---

## 📂 Project Structure

```
src/
 ├── controller
 ├── service
 ├── repository
 ├── model
 ├── dto
 ├── security
 └── exception
```

---

## ⚙️ Setup & Run

### 🔹 1. Clone Repository

```bash
git clone https://github.com/ritzraj-23/cloud-kitchen-engine.git
cd cloud-kitchen-engine
```

---

### 🔹 2. Build Project

```bash
mvn clean package
```

---

### 🔹 3. Run using Docker

```bash
docker build -t cloud-kitchen-app .
docker run -p 8080:8080 \
-e MONGO_URI="your_mongodb_uri" \
-e JWT_SECRET="your_secret" \
cloud-kitchen-app
```

---

### 🔹 4. Access API Docs

```
http://localhost:8080/swagger-ui/index.html
```

---

## 🔐 Environment Variables

| Variable   | Description                       |
| ---------- | --------------------------------- |
| MONGO_URI  | MongoDB Atlas connection string   |
| JWT_SECRET | Secret key for JWT authentication |

---

## 📊 Future Improvements

* Add Redis caching
* Add Docker Compose (multi-service setup)
* Add unit & integration tests
* Deploy on cloud (AWS / Render)

---

## 👨‍💻 Author

**Hritik Raj**

* GitHub: https://github.com/ritzraj-23

---
