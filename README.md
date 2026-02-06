# Pharmacy Inventory Management System

A comprehensive desktop application for managing pharmacy operations, including inventory, sales, suppliers, and reporting. Built with JavaFX and MySQL, following the MVC architecture.

## 🚀 Features

-   **User Authentication**: Secure login system with role-based access (Admin/Staff).
-   **Inventory Management**: Add, update, and delete medicines; track stock levels and expiry dates.
-   **Sales & Billing**: Process sales, generate invoices, and handle transactions.
-   **Supplier Management**: Manage supplier details and link them to medicine stock.
-   **Reporting**: Generate sales and inventory reports using JasperReports.
-   **Modern UI**: Clean and responsive user interface built with JavaFX and CSS.

## 🛠️ Tech Stack

-   **Language**: Java 17
-   **Framework**: JavaFX 17
-   **Database**: MySQL 8.0
-   **Reporting**: JasperReports 6.20
-   **Build Tool**: Maven

## 📋 Prerequisites

Ensure you have the following installed on your system:

-   [Java Development Kit (JDK) 17](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html) or higher.
-   [Maven](https://maven.apache.org/download.cgi) (for dependency management and building).
-   [MySQL Server](https://dev.mysql.com/downloads/mysql/) (e.g., via XAMPP or WAMP).
-   An IDE (IntelliJ IDEA, Eclipse, or NetBeans).

## ⚙️ Installation & Setup

1.  **Clone the Repository**
    ```bash
    git clone https://github.com/your-username/pharmacy-system.git
    cd pharmacy-system
    ```

2.  **Database Setup**
    -   Open your MySQL client (e.g., phpMyAdmin, MySQL Workbench).
    -   Create a new database named `pharmacy_db` (or let the script do it).
    -   Import the `database/schema.sql` file to create the necessary tables and default data.
    -   *Default Credentials*:
        -   **Username**: `admin`
        -   **Password**: `admin123`

3.  **Configure Database Connection**
    -   Open `src/com/pharmacy/util/DBConnection.java`.
    -   Update the following constants if your MySQL configuration differs:
        ```java
        private static final String URL = "jdbc:mysql://localhost:3306/pharmacy_db";
        private static final String USER = "root"; // Update if needed
        private static final String PASSWORD = ""; // Update if needed
        ```

4.  **Build the Project**
    Run the following Maven command to check dependencies and build the project:
    ```bash
    mvn clean install
    ```

## ▶️ How to Run

You can run the application using Maven or directly from your IDE.

**Using Maven:**
```bash
mvn javafx:run
```

**Using IDE:**
-   Locate `src/com/pharmacy/App.java` (or `com.pharmacy.Main`).
-   Right-click and select **Run**.

## 📂 Project Structure

```
d:/icet_final/
├── database/           # Database initialization scripts (schema.sql)
├── src/
│   └── com/pharmacy/
│       ├── controller/ # JavaFX Controllers (logic)
│       ├── dao/        # Data Access Objects (database interaction)
│       ├── model/      # Data conversion models
│       ├── reports/    # JasperReports templates (.jrxml)
│       ├── util/       # Utility classes (DB connection, etc.)
│       └── view/       # FXML files (UI layout)
├── pom.xml             # Maven dependencies and build configuration
└── README.md           # Project documentation
```

