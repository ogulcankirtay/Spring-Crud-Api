# 🧩 Spring Boot Mock Employee CRUD API

This is a simple **Spring Boot** project demonstrating basic **CRUD operations (Create, Read, Update, Delete)**  
using mock data stored in an in-memory `List<Employee>`.

---

## 🚀 Features
- ✅ Mock data provided via `@Configuration` class (`AppConfig`)
- ✅ RESTful endpoints for `GET`, `POST`, `PUT`, and `DELETE`
- ✅ No database dependency — data resets on application restart
- ✅ Clean and simple structure (Controller, Service, Repository layers)

---
## 📂 Project Structure
src/main/java/com/oglcnkrty/
┣ 📁 config
┃ ┗ AppConfig.java
┣ 📁 controller
┃ ┗ EmployeeController.java
┣ 📁 service
┃ ┗ EmployeeService.java
┣ 📁 repository
┃ ┗ EmployeeRepository.java
┣ 📁 entity
┃ ┗ Employee.java

## 🧠 API Endpoints

| HTTP | Endpoint | Description |
|------|-----------|-------------|
| **GET** | `/rest/api/employee/list` | Get all employees |
| **GET** | `/rest/api/employee/list/{id}` | Get an employee by ID |
| **GET** | `/rest/api/employee/with-params?firstName=Ali&lastName=Veli` | Search employees by first/last name |
| **POST** | `/rest/api/employee/save-employee` | Create a new employee |
| **PUT** | `/rest/api/employee/update-employee/{id}` | Update an existing employee |
| **DELETE** | `/rest/api/employee/delete-employee/{id}` | Delete an employee by ID |

---

🛠️ How to Run

Run the project using Maven:

mvn spring-boot:run


Or run the main class directly from your IDE (IntelliJ, Eclipse, etc.)

The application runs by default on http://localhost:8080
.

### 🔹 Get all employees
```bash
curl -X GET http://localhost:8080/rest/api/employee/list
