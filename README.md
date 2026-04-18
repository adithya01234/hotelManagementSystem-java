# 🏨 Hotel Management System (Java Console Application)

<p align="center">
  <b>A simple and efficient Hotel Management System built using Core Java</b>
</p>

---

## 📌 Overview

The **Hotel Management System** is a console-based Java application that allows users to manage hotel operations such as room management and bookings.

This project demonstrates **Object-Oriented Programming (OOP), data handling using collections, and user interaction via console input**.

---

## ✨ Features

* 🛏️ Add new rooms dynamically
* 📋 View all available rooms
* 🧑 Book rooms for customers
* ❌ Cancel existing bookings
* 📊 View all bookings
* 🔄 Real-time room availability updates

---

## 🛠️ Tech Stack

* **Language:** Java
* **Concepts Used:**

  * Object-Oriented Programming (OOP)
  * ArrayList (Dynamic Data Storage)
  * User Input Handling (Scanner)

---

## 📂 Project Structure

```id="6c4k9f"
com.hotel/
│
├── Main.java
├── Room.java
├── Booking.java
│
└── README.md
```

---

## 🧠 How It Works

### 🔹 Room Management

* Rooms are stored using `ArrayList<Room>`
* Each room has:

  * Room Number
  * Room Type
  * Availability Status

---

### 🔹 Booking System

* Bookings are stored using `ArrayList<Booking>`
* When a room is booked:

  * It is marked as unavailable
  * Booking is added to the list

---

### 🔹 Cancellation

* Cancelling a booking:

  * Removes booking from list
  * Marks room as available again

---

## 🚀 Getting Started

### 🔹 Prerequisites

* Java JDK 8 or above
* Any IDE (VS Code / IntelliJ / Eclipse)

---

### 🔹 Run the Application

1. Clone the repository:

```id="q7g3l2"
git clone https://github.com/adithya01234/quizGame-java.git
```

2. Open in IDE
3. Run `Main.java`

---

## 💻 Sample Menu

```id="7l2i0q"
===== HOTEL SYSTEM =====
1. Add New Room
2. View Rooms
3. Book Room
4. Cancel Booking
5. Show Booking
6. Exit
```

---

## 🧠 Concepts Demonstrated

* OOP (Encapsulation & Class Design)
* Collections Framework (`ArrayList`)
* Menu-driven program logic
* Basic state management (room availability)

---

## ⚠️ Limitations

* No database (data resets on restart)
* Console-based UI
* No authentication system

---

## 📈 Future Enhancements

* 🗄️ Database integration (MySQL)
* 🎨 GUI using Java Swing / JavaFX
* 🌐 Web version (Spring Boot)
* 🔐 Admin/User roles
* 📊 Billing and invoice system

---

## 🤝 Contribution

Contributions are welcome!
Feel free to fork and submit pull requests.

---

## 👨‍💻 Author

**Ajay Adithya**
📧 [ajayadithya952@gmail.com](mailto:ajayadithya952@gmail.com)
🔗 GitHub: https://github.com/adithya01234

---
