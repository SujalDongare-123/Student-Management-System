# 📚 Student Management System

A comprehensive web-based **Student Management System** built with **Spring Boot MVC** and **MySQL**. This application provides a complete CRUD interface for managing student records with an intuitive user interface.

---

## 🎯 Overview

The Student Management System is a full-stack Java web application that allows educational institutions to efficiently manage student data. It demonstrates professional software development practices using the **MVC (Model-View-Controller)** architecture pattern and **Spring Boot** framework.

### Key Highlights:
- ✅ Complete CRUD operations (Create, Read, Update, Delete)
- ✅ Responsive web interface using Thymeleaf templates
- ✅ MySQL database integration with JPA/Hibernate ORM
- ✅ RESTful controller endpoints
- ✅ Input validation and error handling
- ✅ Professional UI with action buttons (Edit/Delete)
- ✅ Real-time data persistence

---

## 🏗️ Architecture & Tech Stack

### Backend Technologies:
- **Framework**: Spring Boot 3.5.16
- **Language**: Java 21
- **Database**: MySQL
- **ORM**: Hibernate (via Spring Data JPA)
- **Build Tool**: Maven
- **Template Engine**: Thymeleaf

### Design Pattern:
```
Client (Browser) → Controller → Service Layer → Repository → Database (MySQL)
                                    ↓
                            Entity/Model Classes
```

---

## 📋 Project Structure

```
Day_34_StudentManagementSystem_MVCProject/
├── src/main/java/com/sujal/
│   ├── controller/
│   │   └── StudentController.java       # Handles all HTTP requests
│   ├── entity/
│   │   └── Student.java                 # JPA Entity with validations
│   ├── repository/
│   │   └── StudentRepository.java       # Database operations interface
│   ├── service/
│   │   ├── StudentService.java          # Business logic interface
│   │   └── StudentServiceImpl.java       # Service implementation
│   └── Day34StudentManagementSystemMvcProjectApplication.java
│
├── src/main/resources/
│   ├── templates/
│   │   ├── home.html                    # Landing page
│   │   ├── addStudent.html              # Form for add/edit student
│   │   └── studentList.html             # Student list with actions
│   ├── application.properties           # Configuration file
│   └── banner.txt
│
├── pom.xml                              # Maven dependencies
└── mvnw / mvnw.cmd                      # Maven wrapper scripts
```

---

## 🚀 Features

### 1. **Home Page**
   - Navigation hub with quick access to all functions
   - Two main buttons: "Add Student" and "View Student"

### 2. **Add/Edit Student**
   - Form with fields:
     - **Name**: Student full name (max 50 characters)
     - **Email**: Unique email validation
     - **Course**: Course enrollment (e.g., Java, Networking, AWS)
     - **City**: City location
   - Save button with form submission

### 3. **View Student List**
   - Tabular display of all students
   - Columns: ID, Name, Email, Course, City, Actions
   - Edit button: Modify existing student records
   - Delete button: Remove student with confirmation dialog

### 4. **Delete Confirmation**
   - Confirmation dialog to prevent accidental deletions
   - OK/Cancel buttons for user safety

---

## 💾 Database Schema

### Student Table
```sql
CREATE TABLE students (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(50) NOT NULL,
  email VARCHAR(100) NOT NULL UNIQUE,
  course VARCHAR(50) NOT NULL,
  city VARCHAR(50) NOT NULL
);
```

### Entity Constraints:
- ✓ Email is **UNIQUE** (prevents duplicates)
- ✓ All fields are **NOT NULL** (mandatory)
- ✓ ID auto-generated with IDENTITY strategy
- ✓ Proper column constraints for data integrity

---

## 📸 Screenshots

### 1. Home Page
![Home Page](https://via.placeholder.com/600x300?text=Student+Management+System+Home)
*Landing page with navigation buttons*

### 2. Add Student Form
![Add Student Form](https://via.placeholder.com/600x400?text=Add+Student+Form)
*User-friendly form for student entry with validation*

### 3. Student List View
![Student List](https://via.placeholder.com/900x400?text=Student+List+with+Actions)
*All students displayed in a table with Edit/Delete options*

### 4. Delete Confirmation
![Delete Dialog](https://via.placeholder.com/600x300?text=Delete+Confirmation+Dialog)
*Safety confirmation before removing records*

---

## 🔧 Setup & Installation

### Prerequisites:
- Java 21 or higher
- MySQL Server (running locally or remote)
- Maven 3.8+

### Step 1: Clone the Repository
```bash
git clone https://github.com/SujalDongare-123/Student-Management-System.git
cd Student-Management-System
```

### Step 2: Configure Database
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_management_db
spring.datasource.username=root
spring.datasource.password=your_password
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect
```

### Step 3: Create Database
```sql
CREATE DATABASE student_management_db;
```

### Step 4: Run the Application
```bash
mvn clean install
mvn spring-boot:run
```

Or use the Maven wrapper:
```bash
./mvnw spring-boot:run
```

### Step 5: Access the Application
Open your browser and navigate to:
```
http://localhost:8080
```

---

## 📡 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/` | Home page |
| GET | `/addStudent` | Show add student form |
| POST | `/saveStudent` | Save/Update student |
| GET | `/students` | View all students |
| GET | `/editStudent/{id}` | Edit specific student |
| GET | `/deleteStudent/{id}` | Delete specific student |

---

## 💡 Code Highlights

### StudentController.java
```java
@Controller
public class StudentController {
    
    @Autowired
    private StudentService studentService;
    
    @GetMapping("/students")
    public String viewStudents(Model model) {
        List<Student> studentList = studentService.getAllStudents();
        model.addAttribute("students", studentList);
        return "studentList";
    }
    
    @PostMapping("/saveStudent")
    public String saveStudent(@ModelAttribute Student student) {
        studentService.saveStudent(student);
        return "redirect:/students";
    }
}
```

### Student Entity (JPA)
```java
@Entity
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(nullable = false, unique = true, length = 100)
    private String email;
    
    // Other fields with proper constraints...
}
```

---

## 🛠️ Dependencies Used

```xml
<!-- Spring Boot Web -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
</dependency>

<!-- Spring Data JPA -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-jpa</artifactId>
</dependency>

<!-- Thymeleaf Template Engine -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-thymeleaf</artifactId>
</dependency>

<!-- MySQL Connector -->
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
</dependency>

<!-- Spring Boot DevTools -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-devtools</artifactId>
</dependency>
```

---

## 🎓 Learning Outcomes

This project demonstrates proficiency in:
- ✅ **Spring Boot Framework** - Building enterprise applications
- ✅ **MVC Architecture** - Separation of concerns
- ✅ **JPA/Hibernate** - Object-relational mapping
- ✅ **Thymeleaf** - Server-side template rendering
- ✅ **RESTful Principles** - HTTP method usage
- ✅ **Database Design** - Schema design with constraints
- ✅ **Frontend Development** - HTML, CSS, JavaScript basics
- ✅ **Maven Build Tool** - Project dependencies management

---

## 🚦 Testing

### Manual Testing Workflow:
1. **Create**: Navigate to "Add Student" → Fill form → Click "Save Student"
2. **Read**: Click "View Student" to display all records
3. **Update**: Click "Edit" on any student → Modify data → Save
4. **Delete**: Click "Delete" → Confirm in dialog

### Expected Behavior:
- ✓ Students are saved to MySQL database
- ✓ Duplicate emails are rejected
- ✓ All fields are validated as required
- ✓ Edit operation updates existing records
- ✓ Delete operation removes records with confirmation

---

## 🔐 Best Practices Implemented

1. **Separation of Concerns**: Controller → Service → Repository pattern
2. **Dependency Injection**: Using @Autowired for loose coupling
3. **Database Constraints**: Validation at database level
4. **Exception Handling**: Graceful error management
5. **Code Organization**: Proper package structure
6. **Naming Conventions**: Following Java standards
7. **Configuration Externalization**: Using application.properties

---

## 📝 License

This project is open source and available under the MIT License.

---

## 👤 Author

**Sujal Dongare**
- GitHub: [@SujalDongare-123](https://github.com/SujalDongare-123)
- Email: sujaldongare123@gmail.com

---

## 📞 Support & Contact

For questions or issues, please:
1. Open an issue on GitHub
2. Contact via email
3. Check existing documentation

---

## 🔗 Useful Resources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Data JPA Guide](https://spring.io/projects/spring-data-jpa)
- [Thymeleaf Documentation](https://www.thymeleaf.org/)
- [MySQL Documentation](https://dev.mysql.com/doc/)

---

**⭐ If you find this project helpful, please consider giving it a star on GitHub!**
