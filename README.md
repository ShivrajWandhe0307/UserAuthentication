# User Authentication using Spring Boot + JWT + PostgreSQL

This project is a complete implementation of **User Authentication** using:

* Spring Boot
* Spring Security
* JWT (JSON Web Token)
* PostgreSQL
* Docker support
* Deployment on Render

---

## 🚀 Live API URL (Render Deployment)

Base URL:
**[https://userauthentication-2l41.onrender.com](https://userauthentication-2l41.onrender.com)**

---

## 📌 Features

* User Registration
* User Login
* JWT Token Generation
* JWT Token Validation
* Secured API Endpoints
* PostgreSQL Database Integration
* Spring Security 6 Implementation
* Dockerfile included for deployment

---

## 🛠 Technologies Used

| Technology  | Version   |
| ----------- | --------- |
| Java        | 17        |
| Spring Boot | 3.3.5     |
| PostgreSQL  | 15        |
| JWT         | 0.11.5    |
| Docker      | Supported |

---

## 📂 Project Structure

```
src/
 ├── main/
 │   ├── java/com/example/JwtSecurityProject
 │   └── resources/application.properties
 Dockerfile
 pom.xml
```

---

## 🐳 Docker Support

Build Docker image:

```
docker build -t jwt-security-project .
```

Run container:

```
docker run -p 8081:8080 jwt-security-project
```

---

## 🔗 API Endpoints

### **User Register**

```
POST /user/register
```

### **User Login**

```
POST /user/login
```

### **Protected Route**

```
GET /user
GET /user/{id}
DELETE /user/{id}
Authorization: Bearer <token>
```

---

## 🛢 Database (PostgreSQL)

This project is configured to work with external PostgreSQL such as Render:

```
spring.datasource.url=jdbc:postgresql://<host>:5432/<database>
spring.datasource.username=<username>
spring.datasource.password=<password>
```

---

## 🚀 Deployment on Render

This project uses **Dockerfile deployment**.

Steps:

1. Push code to GitHub
2. Connect GitHub → Render
3. Render detects Dockerfile
4. Add required environment variables
5. Deploy

---

## 🙌 Author

**Shivraj Wandhe**
