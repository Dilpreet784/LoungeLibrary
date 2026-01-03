# 📚 LoungeLibrary – JavaFX Library Management System

LoungeLibrary is a JavaFX-based desktop application that provides a complete digital library experience for both **Admin** and **Users**, supporting book management, reading, offline access, and personalized features.

---

## 🚀 Features

### 👨‍💼 Admin Features
- Add, update, and delete books
- Manage book details (title, author, genre, year)
- View complete book catalog

### 👤 User Features
- User authentication (Login & Signup)
- Browse all available books
- Add books to **My Books**
- Read books inside the application
- **Resume Reading** from last page
- **Offline Reading** (Download books locally)
- Bookmarks & Highlights
- Ratings, Reviews, and Recommendations

---

## 🛠️ Tech Stack

- **Language:** Java  
- **UI Framework:** JavaFX  
- **Database:** MySQL  
- **Connectivity:** JDBC  
- **Architecture:** MVC (Model–View–Controller)

---

## 📂 Project Structure

LoungeLibrary/

-app/ # JavaFX UI screens

-controller/ # Business logic & DB operations

-model/ # Entity classes

-util/ # Database utilities

-offline_books/ # Downloaded books for offline reading

-README.md

## ▶️ How to Run the Project

1. Clone the repository:
   bash
   git clone https://github.com/your-username/LoungeLibrary.git
2. Open the project in Eclipse / IntelliJ
3. Configure MySQL Database:
 -Create database lounge_library
 -Import required tables (users, books, my_books, reviews, bookmarks)
4. Update database credentials in:
util/DBUtil.java
5. Run:
-Main.java (Landing Screen)
-Choose Admin or User

📌 Application Flow

Landing Screen

   ↓
   
Admin Login → Admin Dashboard

   ↓
   
User Login → User Dashboard → Read / Download / Review

🔮 Future Enhancements

PDF-based book reading

Advanced recommendation algorithm

Search & filter books

Cloud sync for offline data

UI/UX improvements

👨‍💻 Author

Dilpreet Kaur

Java Developer | JavaFX | MySQL

📧 Email: kdilpreet130@gmail.com

🔗 GitHub: https://github.com/Dilpreet784

⭐ If you find this project useful, feel free to star the repository!