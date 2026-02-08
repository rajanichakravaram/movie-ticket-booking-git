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

## 📥 How to Download and Run This Project (ZIP Method)

This section is for users who want to download the project as a ZIP file and run it without using Git.

---

### 1️⃣ Download Project as ZIP

1. Open this GitHub repository in your browser
2. Click the green **Code** button
3. Select **Download ZIP**
4. Save the ZIP file on your computer

---

### 2️⃣ Extract the ZIP File

1. Right-click the downloaded ZIP file
2. Click **Extract All**
3. Choose a location (for example: Documents)
4. Click **Extract**

After extraction, you will see a folder named:

movie-ticket-booking/

This folder is your project root.

---

### 3️⃣ Open Terminal / Command Prompt

#### On Windows:
1. Open the extracted project folder
2. Hold **Shift + Right Click**
3. Select **Open Command Prompt here** or **Open PowerShell here**

---

## ▶️ How to Run the Project

### 4️⃣ Run Backend (Spring Boot)

In the terminal, run:

cd backend
mvn spring-boot:run

Backend will start at:
http://localhost:8080

Keep this terminal open.

---

### 5️⃣ Run Frontend (React)

Open a new terminal window in the same project root folder and run:

cd frontend
npm install
npm start

Frontend will start at:
http://localhost:3000

---

### 6️⃣ Access the Application

Open your browser and go to:

http://localhost:3000

The Movie Ticket Booking application is now running.

---

## ⚙️ Prerequisites

Make sure the following are already installed:
- Java 8 or above
- Maven
- Node.js (includes npm)

No additional tools or downloads are required.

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

## 📎 Notes

- Start backend before frontend
- npm install is required only for first-time setup
- Database configuration can be updated in application.properties
- node_modules and build files are ignored using .gitignore
