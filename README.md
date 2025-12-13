# **Loopin — Connect. Share. Loop.**
---

## ⭐ About Loopin
**Loopin** is a modern **Java-based social media desktop application** built entirely using **pure Java Swing**, without any external front-end frameworks.  
The goal of this project is to demonstrate how a **feature-rich, visually polished, database-driven application** can be developed using core Java concepts.

Unlike typical student projects limited to console output or basic UI windows, Loopin delivers a **real social media–style experience** with clean UI, modular architecture, and MySQL integration.

Loopin focuses on helping users:
- **Connect** with people  
- **Share** updates and posts  
- **Loop** the conversation through a continuous feed

![Loopin Banner](./assets/Screenshot%202025-12-10%20161043.png)

This project demonstrates the entire flow of a real platform — login, profile, posting, feeds, alerts, UI components, and database connectivity.

## 🖼 Screenshot  

```markdown
![App Screenshot](./assets/Screenshot%202025-12-10%20160518.png)

## 🔍 What Loopin Represents

Loopin goes beyond basic Java applications by offering:

- A **complete authentication system**
- **Custom-built UI components**
- A **modular MVC-style architecture**
- Reusable utility and helper classes
- A **modern, polished Swing UI**

It proves that **Java Swing**, when designed properly, can feel interactive, clean, and professional.

---

## 🔥 Features

### 🌐 User Features
- **Create Account** – Sign up with user details
- **Login System** – Secure authentication via MySQL
- **Home Feed** – Displays posts of the logged-in user
- **Post Creation** – Create and publish text posts
- **Profile Section**
  - Profile picture support
  - Display name
  - Logout functionality

---

### 🎨 UI / UX Features
- Clean and minimalistic layout
- Custom **rounded text areas**
- Custom **JButtons with hover effects**
- **Gradient headers and panels**
- Custom alert pop-ups
- Smooth interactive components
- Proper spacing, padding, and alignment

---

### 🗄 Database Features
- MySQL integration using  
  **`mysql-connector-j-9.5.0.jar`**
- Tables:
  - `users`
  - `posts`
- JDBC-based database handling
- Queries for:
  - Login & signup
  - Post creation
  - Data retrieval
  - Profile updates
- Reusable database connection handler

---

## 🧩 Project Structure (MVC-style)

Loopin
│
├── src/
│ ├── Main.java → Entry point
│ ├── View/ → UI screens & custom components
│ ├── Controller/ → Business logic & actions
│ ├── Model/ → Database models & queries
│ ├── Utils/ → Constants, themes, helpers
│
├── lib/
│ └── mysql-connector-j-9.5.0.jar
│
├── assets/
│ └── screenshot.png
│
└── README.md

markdown
Copy code

This structure ensures the application is:

- Clean
- Maintainable
- Scalable
- Easy to extend

---

## 🧪 How Loopin Works Internally

### 1️⃣ Startup
- `Main.java` launches
- Database connection is initialized
- Login screen is displayed

### 2️⃣ Login / Signup
- User credentials are validated using MySQL
- Successful login loads the Home screen

### 3️⃣ Home Screen
- Displays user posts
- Allows new post creation
- Handles navigation

### 4️⃣ Profile Section
- Shows profile image and name
- Logout functionality

### 5️⃣ Architecture Flow
User Action → Controller → Model → View

yaml
Copy code

This clean separation keeps UI, logic, and database layers independent.

---

## ⚙ Requirements

- **Java 17+**
- **MySQL Server**
- **MySQL Workbench** (optional)
- IDE: VS Code / IntelliJ / Eclipse

---

## 🛠 How to Compile & Run

Only **two commands** are required.

### 1️⃣ Compile
```bash
javac -cp "lib/mysql-connector-j-9.5.0.jar" (Get-ChildItem -Recurse -Filter *.java | ForEach-Object { $_.FullName })
2️⃣ Run
bash
Copy code
java -cp "lib/mysql-connector-j-9.5.0.jar;." Main
🖼 Screenshot

🔮 Future Enhancements
Image-based posts

Friend requests

Messaging system

Emoji reactions

Profile editing

Dark mode

🏁 Final Note
Loopin is a complete demonstration of how pure Java can be used to build a real-world, database-backed social media application with a modern UI.

Loopin — Connect. Share. Loop.

💻 Tech Stack
Frontend: Java Swing
Backend: Java JDBC
Database: MySQL
UI Styling: Custom graphics, gradients, rounded components
Jar: mysql-connector-j-9.5.0.jar

🧑‍💻 Developer
Made with ❤️ by Ruusheka
Focused on building clean, interactive Java UI projects.


