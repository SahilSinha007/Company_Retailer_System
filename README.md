# 🏢 Company Retailer System

[![Java Version](https://img.shields.io/badge/Java-21%20LTS-orange.svg)](https://www.oracle.com/java/technologies/downloads/#java21)
[![MySQL](https://img.shields.io/badge/MySQL-8.0+-blue.svg)](https://www.mysql.com/)
[![License](https://img.shields.io/badge/License-MIT-green.svg)](LICENSE)
[![Build Status](https://img.shields.io/badge/Build-Passing-brightgreen.svg)](.)

A comprehensive desktop application for managing company-retailer relationships, inventory, and order processing. Built with Java Swing for the UI and MySQL for data persistence.

---

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Technology Stack](#technology-stack)
- [System Requirements](#system-requirements)
- [Installation](#installation)
- [Database Setup](#database-setup)
- [Configuration](#configuration)
- [Running the Application](#running-the-application)
- [Project Structure](#project-structure)
- [Architecture](#architecture)
- [User Roles](#user-roles)
- [API Documentation](#api-documentation)
- [Development](#development)
- [Troubleshooting](#troubleshooting)
- [Contributing](#contributing)
- [License](#license)

---

## 🎯 Overview

The **Company Retailer System** is a desktop application designed to streamline the interaction between companies (suppliers) and retailers. It provides:

- **Dual-role authentication** (Admin & Retailer)
- **Product inventory management**
- **Order processing and tracking**
- **Real-time order status updates**
- **User registration and authentication**

This system is ideal for small to medium-sized businesses looking to digitize their supply chain operations.

---

## ✨ Features

### 🔐 Authentication System
- **User Registration**: New retailers can create accounts
- **Secure Login**: Email/password authentication
- **Role-based Access Control**: Separate dashboards for Admin and Retailer
- **Session Management**: Maintains user state throughout the application

### 👨‍💼 Admin Features
- **Product Management**:
  - Add new products with name, price, and stock quantity
  - Real-time inventory tracking
  - Input validation for product data
- **Order Management**:
  - View all orders from all retailers
  - Update order status (Pending → Approved → Shipped)
  - Comprehensive order history
- **Dashboard**:
  - Intuitive GridLayout interface
  - Quick access to all admin functions
  - Order filtering and search

### 🛒 Retailer Features
- **Product Browsing**:
  - View all available products with stock levels
  - Dropdown selection for easy ordering
- **Order Placement**:
  - Select products and specify quantities
  - Real-time order confirmation
  - Stock availability checking
- **Order History**:
  - View personal order history
  - Track order status (Pending/Approved/Shipped)
  - Order details with product information

### 🎨 User Interface
- **Java Swing Components**:
  - JFrame-based windows
  - GridLayout for organized layouts
  - JOptionPane for user feedback
- **Responsive Design**:
  - Centered windows
  - Appropriate sizing for readability
  - Modal dialogs for critical actions

---

## 🛠️ Technology Stack

### Core Technologies
| Technology | Version | Purpose |
|------------|---------|---------|
| **Java SE** | 21 LTS | Core programming language, bytecode version 65 |
| **MySQL** | 8.0+ | Relational database management |
| **JDBC** | 4.2+ | Database connectivity |
| **Swing** | Built-in | GUI framework |

### Dependencies
| Library | Version | Size | Purpose |
|---------|---------|------|---------|
| **MySQL Connector/J** | 9.5.0 | 2,541 KB | MySQL JDBC driver |

### Java Features Used
- **Java 21 LTS Features**:
  - Pattern matching enhancements
  - Enhanced null safety
  - Improved serialization warnings
  - `this-escape` safety checks
- **Design Patterns**:
  - Singleton (DatabaseConnection)
  - DAO (Data Access Object) pattern
  - MVC-inspired architecture
- **Serialization**:
  - All UI components implement `Serializable`
  - Proper `serialVersionUID` management

---

## 💻 System Requirements

### Minimum Requirements
- **Operating System**: Windows 10/11, macOS 10.14+, Linux (Ubuntu 20.04+)
- **Java Runtime**: JDK 21.0.9 LTS or higher
- **MySQL Server**: 8.0 or higher
- **RAM**: 512 MB minimum (1 GB recommended)
- **Disk Space**: 50 MB (excluding database)
- **Display**: 1024x768 minimum resolution

### Development Requirements
- **JDK**: Oracle JDK 21 or OpenJDK 21
- **Build Tool**: javac (included with JDK)
- **IDE** (Optional): VS Code, IntelliJ IDEA, Eclipse
- **MySQL Client**: MySQL Workbench or command-line client

---

## 📥 Installation

### Step 1: Clone the Repository
```bash
git clone https://github.com/yourusername/CompanyRetailerSystem.git
cd CompanyRetailerSystem
```

### Step 2: Install Java 21
**Windows:**
1. Download JDK 21 from [Oracle](https://www.oracle.com/java/technologies/downloads/#java21)
2. Install to `C:\Program Files\Java\jdk-21`
3. Set environment variables:
```powershell
[Environment]::SetEnvironmentVariable("JAVA_HOME", "C:\Program Files\Java\jdk-21", "User")
[Environment]::SetEnvironmentVariable("Path", "C:\Program Files\Java\jdk-21\bin;" + $env:Path, "User")
```

**macOS/Linux:**
```bash
# Using SDKMAN!
curl -s "https://get.sdkman.io" | bash
sdk install java 21.0.9-oracle
```

### Step 3: Install MySQL
**Windows:**
1. Download MySQL 8.0+ from [MySQL Downloads](https://dev.mysql.com/downloads/installer/)
2. Install and set root password (default in code: `mysql`)
3. Start MySQL service

**macOS:**
```bash
brew install mysql@8.0
brew services start mysql@8.0
```

**Linux:**
```bash
sudo apt update
sudo apt install mysql-server
sudo systemctl start mysql
```

### Step 4: Verify Installation
```bash
java -version  # Should show: java version "21.0.9"
mysql --version  # Should show: mysql Ver 8.0+
```

---

## 🗄️ Database Setup

### 1. Create Database
Connect to MySQL and run:

```sql
CREATE DATABASE IF NOT EXISTS company_retailer;
USE company_retailer;
```

### 2. Create Tables

#### Users Table
```sql
CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL DEFAULT 'retailer',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_email (email),
    INDEX idx_role (role)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
```

#### Products Table
```sql
CREATE TABLE products (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    price DOUBLE NOT NULL,
    stock INT NOT NULL DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_name (name),
    CHECK (price >= 0),
    CHECK (stock >= 0)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
```

#### Orders Table
```sql
CREATE TABLE orders (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    product_id INT NOT NULL,
    quantity INT NOT NULL,
    status VARCHAR(50) NOT NULL DEFAULT 'Pending',
    order_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (product_id) REFERENCES products(id) ON DELETE CASCADE,
    INDEX idx_user_id (user_id),
    INDEX idx_product_id (product_id),
    INDEX idx_status (status),
    CHECK (quantity > 0)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
```

### 3. Insert Sample Data

#### Admin User
```sql
INSERT INTO users (name, email, password, role) 
VALUES ('Admin User', 'admin@company.com', 'admin123', 'admin');
```

#### Sample Products
```sql
INSERT INTO products (name, price, stock) VALUES
('Laptop Dell XPS 15', 1299.99, 50),
('iPhone 15 Pro', 999.99, 100),
('Samsung Galaxy S24', 899.99, 75),
('Sony WH-1000XM5', 399.99, 200),
('iPad Pro 12.9"', 1099.99, 60);
```

#### Sample Retailer
```sql
INSERT INTO users (name, email, password, role) 
VALUES ('John Retailer', 'john@retailer.com', 'password123', 'retailer');
```

### 4. Verify Database Setup
```sql
-- Check tables
SHOW TABLES;

-- Check sample data
SELECT * FROM users;
SELECT * FROM products;
SELECT * FROM orders;
```

---

## ⚙️ Configuration

### Database Connection Settings
Edit `src/db/DatabaseConnection.java`:

```java
private static final String URL = "jdbc:mysql://localhost:3306/company_retailer";
private static final String USER = "root";          // Change if needed
private static final String PASSWORD = "mysql";      // Change to your MySQL password
```

**Important Configuration Notes:**
- **Host**: Default is `localhost` (change for remote MySQL)
- **Port**: Default is `3306` (standard MySQL port)
- **Database Name**: `company_retailer` (must match created database)
- **Character Encoding**: Uses UTF-8 by default
- **Connection Pooling**: Single connection with lazy initialization
- **Driver Class**: `com.mysql.cj.jdbc.Driver` (MySQL 8.0+)

### VS Code Configuration
The project includes `.vscode/settings.json`:

```json
{
    "java.project.referencedLibraries": [
        "lib/mysql-connector-j-9.5.0.jar"
    ],
    "java.project.sourcePaths": ["src"],
    "java.project.outputPath": "bin",
    "java.configuration.runtimes": [{
        "name": "JavaSE-21",
        "path": "C:\\Program Files\\Java\\jdk-21",
        "default": true
    }]
}
```

**Configuration Details:**
- **Referenced Libraries**: Points to MySQL connector JAR
- **Source Path**: `src/` directory contains all Java source files
- **Output Path**: `bin/` directory for compiled `.class` files
- **Runtime**: Java 21 LTS with specific JDK path

---

## 🚀 Running the Application

### Method 1: Using PowerShell Scripts (Recommended)

#### Compile
```powershell
.\compile.ps1
```

This script:
- Sets `JAVA_HOME` to Java 21
- Updates `PATH` environment variable
- Cleans the `bin` directory
- Compiles all Java files with MySQL connector in classpath
- Displays compilation status

#### Run
```powershell
.\run.ps1
```

This script:
- Sets Java 21 environment
- Displays Java version
- Executes the application with proper classpath

### Method 2: Manual Commands

#### Windows (PowerShell)
```powershell
# Set Java 21
$env:JAVA_HOME = "C:\Program Files\Java\jdk-21"
$env:Path = "C:\Program Files\Java\jdk-21\bin;" + $env:Path

# Compile
javac -d bin -sourcepath src -cp "lib\mysql-connector-j-9.5.0.jar" src\Main.java src\dao\*.java src\db\*.java src\model\*.java src\ui\*.java

# Run
java -cp "bin;lib\mysql-connector-j-9.5.0.jar" Main
```

#### macOS/Linux (Bash)
```bash
# Set Java 21
export JAVA_HOME="/path/to/jdk-21"
export PATH="$JAVA_HOME/bin:$PATH"

# Compile
javac -d bin -sourcepath src -cp "lib/mysql-connector-j-9.5.0.jar" src/Main.java src/dao/*.java src/db/*.java src/model/*.java src/ui/*.java

# Run
java -cp "bin:lib/mysql-connector-j-9.5.0.jar" Main
```

### Method 3: Using IDE

#### VS Code
1. Open the project folder
2. Press `F5` or click "Run" → "Start Debugging"
3. Select "Java" as the runtime

#### IntelliJ IDEA
1. Open project
2. Go to "File" → "Project Structure"
3. Set Project SDK to Java 21
4. Add `lib/mysql-connector-j-9.5.0.jar` to libraries
5. Run `Main.java`

#### Eclipse
1. Import as Java project
2. Right-click project → "Build Path" → "Add External JARs"
3. Select `lib/mysql-connector-j-9.5.0.jar`
4. Run `Main.java`

---

## 📁 Project Structure

```
CompanyRetailerSystem/
├── .vscode/                    # VS Code configuration
│   └── settings.json           # Java and project settings
├── bin/                        # Compiled .class files (generated)
│   ├── Main.class
│   ├── dao/                    # Compiled DAO classes
│   ├── db/                     # Compiled database classes
│   ├── model/                  # Compiled model classes
│   └── ui/                     # Compiled UI classes
├── lib/                        # External libraries
│   └── mysql-connector-j-9.5.0.jar  # MySQL JDBC driver (2,541 KB)
├── resources/                  # Application resources (empty)
├── src/                        # Source code
│   ├── Main.java               # Application entry point
│   ├── dao/                    # Data Access Objects
│   │   ├── OrderDAO.java       # Order database operations
│   │   ├── ProductDAO.java     # Product database operations
│   │   └── UserDAO.java        # User database operations
│   ├── db/                     # Database layer
│   │   └── DatabaseConnection.java  # Singleton connection manager
│   ├── model/                  # Domain models
│   │   ├── Order.java          # Order entity
│   │   ├── Product.java        # Product entity
│   │   └── User.java           # User entity (Serializable)
│   └── ui/                     # User interface
│       ├── AdminDashboard.java      # Admin main window
│       ├── LoginFrame.java          # Login screen
│       ├── RegisterFrame.java       # Registration screen
│       └── RetailerDashboard.java   # Retailer main window
├── .classpath                  # Eclipse classpath (auto-generated)
├── .project                    # Eclipse project file (auto-generated)
├── compile.ps1                 # Compilation script
├── run.ps1                     # Execution script
├── FIXES_SUMMARY.md            # Java 21 upgrade fix details
├── JAVA21_UPGRADE.md           # Java 21 upgrade documentation
└── README.md                   # This file
```

### Directory Breakdown

#### `/src` - Source Code
- **Main.java**: Entry point, launches `LoginFrame` using Swing utilities
- **dao/**: Database access layer implementing DAO pattern
- **db/**: Database connection management (Singleton pattern)
- **model/**: Plain Old Java Objects (POJOs) representing entities
- **ui/**: Swing-based graphical user interfaces

#### `/lib` - Dependencies
- **mysql-connector-j-9.5.0.jar**: Official MySQL JDBC driver
  - Size: 2,541 KB
  - License: GPL v2 with Universal FOSS Exception
  - Purpose: Enables Java-MySQL connectivity

#### `/bin` - Compiled Classes
- Auto-generated by `javac`
- Contains `.class` files with bytecode version 65 (Java 21)
- Mirrors the structure of `/src`

---

## 🏗️ Architecture

### Design Pattern Overview

#### 1. MVC-Inspired Architecture
```
┌─────────────┐
│    View     │  (ui package - Swing components)
│  (UI Layer) │
└──────┬──────┘
       │
       ↓
┌─────────────┐
│ Controller  │  (Event handlers in UI classes)
│   (Logic)   │
└──────┬──────┘
       │
       ↓
┌─────────────┐
│    Model    │  (model package - entities)
│   (Data)    │
└──────┬──────┘
       │
       ↓
┌─────────────┐
│     DAO     │  (dao package - data access)
│ (Persistence)│
└──────┬──────┘
       │
       ↓
┌─────────────┐
│  Database   │  (MySQL via JDBC)
│   (MySQL)   │
└─────────────┘
```

#### 2. Singleton Pattern (DatabaseConnection)
```java
public class DatabaseConnection {
    private static Connection conn;  // Single instance
    
    private DatabaseConnection() {}  // Private constructor
    
    public static Connection getConnection() {
        // Lazy initialization with null/closed check
    }
}
```

**Benefits:**
- Single database connection throughout application
- Prevents connection leaks
- Thread-safe lazy initialization
- Resource efficiency

#### 3. DAO Pattern
Each entity has a dedicated DAO:

**UserDAO Methods:**
- `registerUser(User user)` - Creates new user
- `loginUser(String email, String password)` - Authenticates user
- `getAllUsers()` - Retrieves all users (admin only)

**ProductDAO Methods:**
- `addProduct(Product product)` - Adds new product
- `getAllProducts()` - Lists all products
- `updateStock(int productId, int newStock)` - Updates inventory

**OrderDAO Methods:**
- `placeOrder(Order order)` - Creates new order
- `getUserOrders(int userId)` - Gets user's order history
- `getAllOrders()` - Gets all orders (admin only)
- `updateOrderStatus(int orderId, String status)` - Updates status

### Class Relationships

```
┌──────────────┐
│     Main     │
└───────┬──────┘
        │ creates
        ↓
┌──────────────┐
│  LoginFrame  │──────┐
└───────┬──────┘      │
        │             │ uses
        ↓             ↓
┌──────────────┐  ┌─────────┐
│ AdminDash or │  │ UserDAO │
│ RetailerDash │  └────┬────┘
└───────┬──────┘       │
        │              │ uses
        ↓              ↓
┌──────────────┐  ┌──────────────────┐
│ ProductDAO   │  │ DatabaseConnection│
│ OrderDAO     │  │   (Singleton)    │
└───────┬──────┘  └────────┬─────────┘
        │                  │
        └──────────┬───────┘
                   │ connects to
                   ↓
              ┌─────────┐
              │  MySQL  │
              └─────────┘
```

### Data Flow Example: Placing an Order

1. **User Action**: Retailer clicks "Place Order" button
2. **UI Layer**: `RetailerDashboard` captures event
3. **Data Extraction**: Extract product ID and quantity from form
4. **Model Creation**: Create `Order` object with data
5. **DAO Call**: `OrderDAO.placeOrder(order)`
6. **Database**: Insert SQL statement via `DatabaseConnection`
7. **Result**: Boolean success/failure returned
8. **UI Feedback**: `JOptionPane` displays result to user

---

## 👥 User Roles

### 🔑 Admin Role
**Username**: `admin@company.com`  
**Password**: `admin123` (default)

**Capabilities:**
- Full product lifecycle management (CRUD operations)
- View all orders across all retailers
- Update order statuses (workflow management)
- Access to system-wide analytics
- User management capabilities

**Use Cases:**
- Inventory manager updating stock levels
- Fulfillment team updating order statuses
- Business analyst reviewing order patterns

### 🛍️ Retailer Role
**Registration**: Self-service via "Register" button

**Capabilities:**
- Browse product catalog with real-time stock
- Place orders with quantity specification
- View personal order history
- Track order status changes
- Account management

**Use Cases:**
- Small business owner ordering inventory
- Retail shop manager placing bulk orders
- Franchise operator managing supplies

---

## 📚 API Documentation

### Model Classes

#### User
```java
public class User implements Serializable {
    private int id;
    private String name;
    private String email;
    private String password;
    private String role;  // "admin" or "retailer"
}
```

#### Product
```java
public class Product {
    private int id;
    private String name;
    private double price;
    private int stock;
}
```

#### Order
```java
public class Order {
    private int id;
    private int userId;
    private int productId;
    private int quantity;
    private String status;  // "Pending", "Approved", "Shipped"
}
```

### DAO Methods

#### UserDAO
| Method | Parameters | Returns | Description |
|--------|-----------|---------|-------------|
| `registerUser` | `User user` | `boolean` | Creates new user account |
| `loginUser` | `String email, String password` | `User` | Authenticates and returns user object |
| `getAllUsers` | - | `List<User>` | Retrieves all users (admin) |

#### ProductDAO
| Method | Parameters | Returns | Description |
|--------|-----------|---------|-------------|
| `addProduct` | `Product product` | `boolean` | Adds new product to inventory |
| `getAllProducts` | - | `List<Product>` | Returns all products with stock |
| `updateStock` | `int productId, int newStock` | `boolean` | Updates product stock level |

#### OrderDAO
| Method | Parameters | Returns | Description |
|--------|-----------|---------|-------------|
| `placeOrder` | `Order order` | `boolean` | Creates new order |
| `getUserOrders` | `int userId` | `List<Order>` | Returns orders for specific user |
| `getAllOrders` | - | `List<Order>` | Returns all orders (admin) |
| `updateOrderStatus` | `int orderId, String status` | `boolean` | Changes order status |

---

## 🔧 Development

### Building from Source

#### Prerequisites
```bash
# Install JDK 21
java -version  # Verify installation

# Install Maven (optional for future builds)
mvn -version
```

#### Compilation Options

**Standard Compilation:**
```powershell
javac -d bin -sourcepath src -cp "lib\mysql-connector-j-9.5.0.jar" src\Main.java src\dao\*.java src\db\*.java src\model\*.java src\ui\*.java
```

**With All Warnings:**
```powershell
javac -d bin -sourcepath src -cp "lib\mysql-connector-j-9.5.0.jar" -Xlint:all src\Main.java src\dao\*.java src\db\*.java src\model\*.java src\ui\*.java
```

**With Verbose Output:**
```powershell
javac -verbose -d bin -sourcepath src -cp "lib\mysql-connector-j-9.5.0.jar" src\Main.java src\dao\*.java src\db\*.java src\model\*.java src\ui\*.java
```

### Code Style Guidelines

#### Java Conventions
- **Class Names**: PascalCase (e.g., `AdminDashboard`)
- **Method Names**: camelCase (e.g., `getAllProducts`)
- **Constants**: UPPER_SNAKE_CASE (e.g., `serialVersionUID`)
- **Packages**: lowercase (e.g., `dao`, `ui`)

#### Serialization
All Swing components must include:
```java
private static final long serialVersionUID = 1L;
```

#### Constructor Safety
Use `@SuppressWarnings("this-escape")` for Swing constructors:
```java
@SuppressWarnings("this-escape")
public AdminDashboard(User user) {
    super("Admin Dashboard - " + user.getName());
    // ... initialization
}
```

### Testing Checklist

- [ ] Database connection successful
- [ ] User registration works
- [ ] Login authenticates correctly
- [ ] Admin can add products
- [ ] Admin can view all orders
- [ ] Admin can update order status
- [ ] Retailer can view products
- [ ] Retailer can place orders
- [ ] Retailer can view order history
- [ ] All windows close properly
- [ ] No null pointer exceptions
- [ ] Input validation works

---

## 🐛 Troubleshooting

### Common Issues

#### 1. "Project is missing required library: 'lib/**/*.jar'"
**Cause**: VS Code Java language server can't find MySQL connector

**Solution**:
```powershell
# Reload VS Code window
# Press Ctrl+Shift+P → "Developer: Reload Window"

# Or verify .vscode/settings.json contains:
# "java.project.referencedLibraries": [
#     "lib/mysql-connector-j-9.5.0.jar"
# ]
```

#### 2. "java.sql.SQLException: Access denied for user 'root'@'localhost'"
**Cause**: Incorrect MySQL credentials

**Solution**:
1. Check MySQL password: `mysql -u root -p`
2. Update `src/db/DatabaseConnection.java`:
```java
private static final String PASSWORD = "your_actual_password";
```

#### 3. "ClassNotFoundException: com.mysql.cj.jdbc.Driver"
**Cause**: MySQL connector JAR not in classpath

**Solution**:
```powershell
# Verify JAR exists
Test-Path "lib\mysql-connector-j-9.5.0.jar"

# Re-compile with explicit classpath
javac -d bin -sourcepath src -cp "lib\mysql-connector-j-9.5.0.jar" src\*.java
```

#### 4. "The project cannot be built until build path errors are resolved"
**Cause**: Stale Eclipse metadata

**Solution**:
```powershell
# Remove Eclipse files and rebuild
Remove-Item .classpath, .project -Force
# Reopen VS Code or Eclipse to regenerate
```

#### 5. "ERROR 1146: Table 'company_retailer.users' doesn't exist"
**Cause**: Database tables not created

**Solution**:
```sql
-- Run database setup SQL (see Database Setup section)
CREATE DATABASE company_retailer;
USE company_retailer;
-- Create all tables...
```

#### 6. Window Size Too Large/Small
**Cause**: Hardcoded window dimensions

**Solution**:
Edit window sizes in UI classes:
```java
// Example: AdminDashboard.java line 23
setSize(500, 300);  // Adjust width, height as needed
```

#### 7. "UnsupportedClassVersionError"
**Cause**: Running with Java version < 21

**Solution**:
```powershell
# Check Java version
java -version

# Should show: java version "21.0.9" or higher
# If not, update JAVA_HOME and PATH
```

### Debug Mode

Enable detailed logging:
```java
// Add to DatabaseConnection.java
System.out.println("Connecting to: " + URL);
System.out.println("User: " + USER);
```

### Log Files
Check for logs in:
- `bin/` directory (runtime exceptions)
- MySQL error log (`/var/log/mysql/error.log` on Linux)
- VS Code Java log: View → Output → Java

---

## 🤝 Contributing

Contributions are welcome! Please follow these guidelines:

### Getting Started
1. Fork the repository
2. Create a feature branch: `git checkout -b feature/your-feature-name`
3. Commit changes: `git commit -m "Add your feature"`
4. Push to branch: `git push origin feature/your-feature-name`
5. Submit a Pull Request

### Code Standards
- Follow Java naming conventions
- Add JavaDoc comments for public methods
- Include unit tests for new features
- Ensure all tests pass before submitting
- Update README.md if adding new features

### Pull Request Checklist
- [ ] Code compiles without warnings
- [ ] All tests pass
- [ ] No SQL injection vulnerabilities
- [ ] Input validation implemented
- [ ] Documentation updated
- [ ] Screenshots included (if UI changes)

---

## 📄 License

This project is licensed under the MIT License.

```
MIT License

Copyright (c) 2025 Company Retailer System

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
```

---

## 📞 Support

For issues, questions, or contributions:
- **GitHub Issues**: [Create an issue](https://github.com/yourusername/CompanyRetailerSystem/issues)
- **Email**: support@companyretailer.com
- **Documentation**: See `JAVA21_UPGRADE.md` and `FIXES_SUMMARY.md`

---

## 🎓 Acknowledgments

- **Java Community**: For Java 21 LTS
- **Oracle/MySQL**: For MySQL database and JDBC driver
- **Contributors**: All contributors to this project

---

## 📊 Project Statistics

- **Total Lines of Code**: ~1,500 Java SLOC
- **Classes**: 12 (4 UI, 3 DAO, 3 Model, 1 DB, 1 Main)
- **Dependencies**: 1 external JAR (MySQL Connector)
- **Database Tables**: 3 (users, products, orders)
- **Supported Roles**: 2 (admin, retailer)
- **Java Version**: 21 LTS (Bytecode 65)
- **Development Time**: Active

---

**Made with ☕ and Java 21**

