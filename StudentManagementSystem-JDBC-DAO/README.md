# Student Management System (SMS) — JDBC & DAO Pattern (Java 19)

A runnable console-based university management project for Labs 1–3.

## Requirements
- JDK 19
- PostgreSQL
- IntelliJ IDEA
- Maven 3 (IntelliJ bundled Maven is acceptable)

## Database setup
1. In pgAdmin create database `student_management_db`.
2. Open its Query Tool and execute `sql/schema.sql`.
3. Configure environment variables. PowerShell example for the current terminal:
   ```powershell
   $env:DB_URL="jdbc:postgresql://localhost:5432/student_management_db"
   $env:DB_USER="postgres"
   $env:DB_PASSWORD="YOUR_POSTGRES_PASSWORD"
   ```
   In IntelliJ, set these under Run > Edit Configurations > Environment variables.
   The real password is never stored in the project. Do not commit it.

## Run in IntelliJ
1. Extract ZIP, then File > Open the folder containing `pom.xml`.
2. File > Project Structure > Project: choose JDK 19.0.1 and language level 19.
3. Wait for Maven import. Select Maven tool window > Reload All.
4. Set DB environment variables in Run Configuration.
5. Run `com.sms.Main`.

If `mvn` is not recognized in PowerShell, use IntelliJ's Maven panel. If Maven is installed on PATH:
```powershell
mvn clean compile
mvn exec:java
```

## Console menu
Add/list/update/delete students; add instructors and courses; list courses; enroll a student; update or remove enrollment; view students with their courses using LEFT JOIN.

## Lab mapping
- Lab 1: Person -> Student/Instructor inheritance; UndergraduateStudent and GraduateStudent override GPA calculation; private fields/getters/setters; Course roster uses Set; DAO results use List; generics are used throughout.
- Lab 2: PostgreSQL schema, JDBC connections, PreparedStatement CRUD, StudentDAO/CourseDAO/InstructorDAO/EnrollmentDAO.
- Lab 3: menu-driven console CRUD, student-course LEFT JOIN, input and SQL exception handling.
- Git: commands below create feature branches. Push branches to GitHub and open PRs in the GitHub website.

## GitHub collaboration workflow
```bash
git init
git add .
git commit -m "chore: initialize SMS project"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/student-management-system-jdbc.git
git push -u origin main
git checkout -b feature/student-oop
git add src/main/java/com/sms/model
git commit -m "feat: implement OOP student and course models"
git push -u origin feature/student-oop
```
On GitHub, create a Pull Request from `feature/student-oop` to `main`, review and merge. Repeat with `feature/postgresql-schema`, `feature/jdbc-daos`, and `feature/console-application`. Do not commit `.env` files or passwords.

## Design note
This is an educational capstone, not a production SIS. The GPA override examples demonstrate different polymorphic reporting precision; adjust the calculation rules if your lecturer specifies different grading policies.
