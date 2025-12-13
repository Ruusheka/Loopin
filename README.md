# **Loopin — Connect. Share. Loop.**

![Loopin Banner](./assets/Screenshot%202025-12-10%20161043.png)

---

## ⭐ About Loopin
**Loopin** is a lightweight yet powerful social media platform built using **Java Swing** and **MySQL**.  
It brings together a clean UI, smooth navigation, and modular code architecture designed for real-world learning and portfolio demonstration.

Loopin focuses on helping users:
- **Connect** with people  
- **Share** updates and posts  
- **Loop** the conversation through a continuous feed  

This project demonstrates the entire flow of a real platform — login, profile, posting, feeds, alerts, UI components, and database connectivity.

---

## 📌 Tagline  
### **Connect. Share. Loop.**

---

## 🖼 Screenshot  
*(Replace this with your actual screenshot)*  
```markdown
![App Screenshot](./assets/screenshot.png)
📘 Detailed Project Description
Loopin was built to showcase how a modern social media application can be developed from scratch using pure Java — without external front-end frameworks.

🔍 What Loopin Represents
Many student Java projects rely heavily on console apps or basic Swing windows. Loopin is different. It includes:

A full authentication system

Custom UI components

A modular MVC-style file structure

Reusable utility classes

A polished, modern frontend feel

Loopin is designed for:

Students building portfolio projects

Developers practicing Swing UI

Anyone learning MySQL + Java JDBC

Beginners exploring how social platforms work internally

🔥 Features
🌐 User Features
Create Account – Sign up using basic details

Login System – Secure verification using database

Home Feed – Displays posts added by the logged-in user

Post Creation – Users can write text posts with smooth UI elements

Profile Section

Profile picture support

Display name

Logout button

🎨 UI / UX Features
Clean and minimalistic design

Custom rounded text areas

Custom JButtons with hover effects

Gradient headers and panels

Custom alert pop-ups

Smooth interactive components

Perfect alignment, padding, and spacing

🗄 Database Features
Uses MySQL with mysql-connector-j-9.5.0.jar

Tables:

users

posts

JDBC-based operations

Queries for insert, login, update, and fetch operations

Safe, reusable DB connection handler

🧩 Architecture Overview
css
Copy code
Loopin
│
├── src/
│   ├── Main.java              → Entry point
│   ├── View/                  → All UI forms (custom UI components, screens)
│   ├── Controller/            → Handles button actions, logic flow
│   ├── Model/                 → Database operations, user models, post models
│   ├── Utils/                 → Constants, reusable helpers, custom fonts, theme
│
├── lib/
│   └── mysql-connector-j-9.5.0.jar
│
├── assets/
│   ├── loopin-banner.png
│   └── screenshot.png
│
└── README.md
This structure follows an MVC-like pattern, keeping the code clean, readable, and expandable.

🧪 How the App Works Internally
1️⃣ Startup
Main.java loads → connects to DB → opens Login screen.

2️⃣ Login / Signup
User credentials checked → loads Home screen on success.

3️⃣ Home Screen
Shows user feed

Add new post

Navigate between panels

4️⃣ Profile Section
Display profile image

Option to update

Logout button

5️⃣ Database Flow
Each action → handled by Controller → interacts with Model → updates View
This completely separates UI from logic & database layers.

⚙ Setup & Requirements
Software Requirements
Java 17+

MySQL Server

MySQL Workbench (optional)

VS Code / IntelliJ / Eclipse / Notepad++

🛠 Setup Instructions
Only two commands are required to compile and run.

1️⃣ Compile
bash
Copy code
javac -cp "lib/mysql-connector-j-9.5.0.jar" (Get-ChildItem -Recurse -Filter *.java | ForEach-Object { $_.FullName })
2️⃣ Run
bash
Copy code
java -cp "lib/mysql-connector-j-9.5.0.jar;." Main
🔮 Future Enhancements
These features can be added easily due to the modular structure:

Image posts

Messaging system

Friend requests

Emoji reactions

Profile editing

Dark mode

Notifications

💻 Tech Stack
Frontend: Java Swing
Backend: Java JDBC
Database: MySQL
UI Styling: Custom graphics, gradients, rounded components
Jar: mysql-connector-j-9.5.0.jar

🧑‍💻 Developer
Made with ❤️ by Ruusheka
Focused on building clean, interactive Java UI projects.

