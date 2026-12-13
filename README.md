# EduResults – School Student Results Management System

## 1. Project Overview

EduResults is a web-based School Student Results Management System developed using Java and Spring Boot.

The project is being developed as a practical learning application for **ICT 3103 – Object-Oriented Programming (Java)** at Uganda Martyrs University.

It provides a continuous practical environment for learning Java programming concepts while progressively building a school results management application.

## 2. Technologies Used

- **Java 17** – Main programming language.
- **Spring Boot** – Java web application framework.
- **Spring Web MVC** – Handles web requests and controllers.
- **Thymeleaf** – Connects Java application data to HTML pages.
- **HTML5** – Webpage structure.
- **CSS3** – Frontend styling.
- **JavaScript** – Frontend interactivity.
- **Maven** – Project build and dependency management.
- **Visual Studio Code** – Development environment.
- **Git and GitHub** – Version control and source code management.

## 3. Project Structure

```text
student-results/
│
├── .mvn/
├── mvnw
├── mvnw.cmd
├── pom.xml
│
└── src/
    ├── main/
    │   ├── java/
    │   │   └── com/example/student_results/
    │   │       ├── StudentResultsApplication.java
    │   │       └── HomeController.java
    │   │
    │   └── resources/
    │       ├── templates/
    │       │   └── index.html
    │       ├── static/
    │       │   ├── css/
    │       │   └── js/
    │       └── application.properties
    │
    └── test/
        └── java/
```

## 4. Current Learning and Development Scope

The application is progressively developed alongside the course modules:

| Module | Main Concepts |
|---|---|
| Module 1 | Java fundamentals, data types, variables, operators, control structures, strings, arrays, loops and Vector. |
| Module 2 | Classes, objects, constructors, instance and static variables, access modifiers and encapsulation. |
| Module 3 | Methods, parameters, arguments, method overloading and overriding. |
| Module 4 | Exception handling using try, catch, finally, throw and throws. |
| Module 5 | Inheritance, polymorphism, abstract classes, this and super. |

## 5. Requirements

Before running the project, ensure you have:

- Java Development Kit (JDK 17 or compatible).
- Visual Studio Code.
- Extension Pack for Java.
- Git.
- Internet connection for downloading Maven dependencies.

## 6. Running the Application

### Step 1: Clone the repository

```bash
git clone <repository-url>
```

### Step 2: Open the project

Open the `student-results` folder in Visual Studio Code.

### Step 3: Compile the application

On Windows PowerShell, run:

```powershell
.\mvnw.cmd clean compile
```

### Step 4: Start the application

```powershell
.\mvnw.cmd spring-boot:run
```

### Step 5: Open in a browser

Visit:

```text
http://localhost:8080/
```

The application should display the EduResults homepage.

To stop the application, press `Ctrl + C` in the terminal.

## 7. Development Approach

The project follows a progressive development approach:

1. Begin with fundamental Java programming concepts.
2. Introduce classes and objects to organise application data.
3. Develop reusable methods for processing student results.
4. Introduce exception handling to manage errors.
5. Apply inheritance and polymorphism to extend the system.

The same application is maintained and improved throughout the course.

## 8. Academic Context

**Course:** ICT 3103 – Object-Oriented Programming (Java)  
**Institution:** Uganda Martyrs University  
**Application:** EduResults – School Student Results Management System

