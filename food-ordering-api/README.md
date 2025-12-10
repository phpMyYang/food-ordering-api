# 🍔 QuickBite - Online Food Ordering API

A robust RESTful API for a food delivery system built with **Spring Boot**. This system handles user authentication, product management, order processing with inventory checks, and order status updates.

## 🚀 Tech Stack
* **Java 17**
* **Spring Boot 3.x** (Web, Data JPA, Security)
* **MySQL** (Database)
* **Gradle** (Build Tool)

## ✨ Features
* **Authentication:** Secure Registration and Login using BCrypt (Global Exception Handling included).
* **Role-Based Access:** Customer and Admin/Rider roles.
* **Product Management:** CRUD operations for menu items (Add, Update, Delete, View).
* **Order System:**
    * Place orders with multiple items.
    * **Inventory Check:** Automatically prevents ordering if stock is insufficient.
    * **Stock deduction:** Automatically reduces stock upon successful order.
* **Order Status Management:** Flow from `PENDING` -> `PREPARING` -> `ON_DELIVERY` -> `DELIVERED`.
    * **Cancel Logic:** Restores product stock if an order is `CANCELLED`.
* **Error Handling:** Global Exception Handler returns clean JSON error messages (e.g., "Out of Stock").

---

## 🛠️ How to Run (Installation)

### 1. Clone the Repository
```bash
git clone <YOUR_GITHUB_REPO_URL_HERE>
cd food-ordering-api
```

### 2. Configure Database
* Open XAMPP and start Apache & MySQL.
* Go to http://localhost/phpmyadmin.
* Create a new database named: food_delivery_db.
* Open src/main/resources/application.properties and check your credentials:

#### Properties
* spring.datasource.url=jdbc:mysql://localhost:3306/food_delivery_db
* spring.datasource.username=root
* spring.datasource.password=

### 3. Run the Application
* You can run it via IntelliJ or Terminal:
```Bash
./gradlew bootRun
```
---

## 📡 API Documentation (Postman Guide)
### 🔐 Authentication
### 1. Register User
* **URL:** POST /api/auth/register
* **Body:**
    JSON
    {
    "username": "juan_delacruz",
    "password": "password123"
    }

### 2. Login
* **URL:** POST /api/auth/login
* **Body:**
    JSON
    {
    "username": "juan_delacruz",
    "password": "password123"
    }
[//]: # (Note: Since we use Basic Auth for now, use these credentials in the Authorization > Basic Auth tab for protected routes.)

---

### 🍔 Products (Menu)
### 1. Get All Products (Public)
* **URL:** GET /api/products

### 2. Add Product (Protected)
* **URL:** POST /api/products
* **Auth:** Basic Auth
* **Body:**
    JSON
    {
    "name": "Cheesy Bacon Burger",
    "description": "Quarter pounder with cheese",
    "price": 150.00,
    "stock": 50,
    "imageUrl": "[http://image-link.com](http://image-link.com)"
    }

### 3. Update Product
* **URL:** PUT /api/products/{id}
* **Body:** (Same structure as Add Product)

### 4. Delete Product
* **URL:** DELETE /api/products/{id}

---

### 📦 Orders
### 1. Place Order (Protected)
* **URL:** POST /api/orders
* **Auth:** Basic Auth
* **Body:**
    JSON
    {
    "items": [
    {
    "productId": 1,
    "quantity": 2
    }
    ]
    }

### 2. Update Order Status (Rider/Admin)
* **URL:** PATCH /api/orders/{id}/status?status=PREPARING
* **Auth:** Basic Auth
* **Params:** PENDING, PREPARING, ON_DELIVERY, DELIVERED, CANCELLED

[//]: # (Note: Setting status to CANCELLED will automatically restore product stock.)