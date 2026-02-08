# 🎬 Movie Ticket Booking Application

A full-stack Movie Ticket Booking System built using Spring Boot (Backend) and React (Frontend).
Users can view movies, select shows, choose seats, and book tickets.

---

## 🛠 Tech Stack

Backend:
- Java 8
- Spring Boot
- Spring Data JPA
- Hibernate
- Maven

Frontend:
- React 16
- JavaScript
- HTML
- CSS
- npm

---

## 📂 Project Structure

movie-ticket-booking/
│── backend/        # Spring Boot application
│── frontend/       # React application
│── README.md

---

## ⚙️ Prerequisites

Make sure the following are already installed:
- Java 8 or above
- Maven
- Node.js (includes npm)

No additional tools or downloads are required.

---

## ▶️ How to Run the Project

### 1️⃣ Run Backend (Spring Boot)

Open terminal and run:

cd backend
mvn spring-boot:run

Backend will start at:
http://localhost:8080

---

### 2️⃣ Run Frontend (React)

Open a new terminal and run:

cd frontend
npm install
npm start

Frontend will start at:
http://localhost:3000

---

## 🔗 Application URLs

Backend API : http://localhost:8080  
Frontend UI : http://localhost:3000

---

## 📌 Features

- View movies and show timings
- Select seats
- Book movie tickets
- REST APIs using Spring Boot
- React UI integrated with backend

---

## 🧪 Sample API Endpoints

GET /movies  
GET /shows/{movieId}  
POST /bookTicket  

---

## 🧑‍💻 Author

Rajini Ch  
Backend Developer – Java & Spring Boot

---

## 💬 Interview Ready Description

I developed a Movie Ticket Booking application using Spring Boot for backend services and React for frontend UI.
The application exposes REST APIs, uses JPA for data persistence, and integrates frontend with backend.
The project is maintained in GitHub with proper documentation and version control.

---

## 📎 Notes

- Start backend before frontend
- Database configuration can be changed in application.properties
- .gitignore is used to avoid committing build files
