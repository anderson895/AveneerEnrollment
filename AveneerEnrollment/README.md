# Aveneer Senior High School - Enrollment System

NetBeans Java JFrame/JForm GUI Builder project gamit ang MySQL (phpMyAdmin) at Java OOP.

## Mga Feature
- Login at Sign Up para sa **Admin** at **Student**
- Admin Dashboard:
  - **CRUD** ng student enrollment records (Add / View / Update / Archive / Search)
  - **Archive section** (soft delete) - hindi basta nawawala ang records
  - **Permanent Delete** allowed lang sa Archive section
  - View ng subjects per Strand / Grade / Semester
- Student Dashboard:
  - View own enrollment info (read-only)
  - View subjects ng kanyang strand / grade
- Strands: **STEM, ABM, HUMSS, ICT** (walang GAS)
- Enrollee types: New Enrollee, Continuing, Transferee
- Light pink theme + logo support
- OOP: Abstraction (`User`), Encapsulation (private + getters/setters), Inheritance (`Admin`/`Student` extend `User`), Polymorphism (`welcomeMessage()` / `getRole()` overrides)

## Project structure

```
AveneerEnrollment/
├── build.xml
├── manifest.mf
├── nbproject/                 (NetBeans Ant project files)
├── database/
│   └── aveneer_db.sql        (import sa phpMyAdmin)
└── src/enrollment/
    ├── Main.java
    ├── db/DBConnection.java
    ├── model/
    │   ├── User.java         (abstract)
    │   ├── Admin.java        (extends User)
    │   ├── Student.java      (extends User)
    │   └── Subject.java
    ├── dao/
    │   ├── UserDAO.java
    │   ├── StudentDAO.java
    │   └── SubjectDAO.java
    └── ui/
        ├── Theme.java
        ├── LoginFrame.java + .form
        ├── SignUpFrame.java + .form
        ├── AdminDashboard.java + .form
        ├── StudentDashboard.java + .form
        ├── EnrollmentManagerFrame.java + .form
        ├── ArchiveFrame.java + .form
        ├── SubjectsFrame.java + .form
        └── ViewInfoFrame.java + .form
```

## Setup Instructions

### 1. Database (phpMyAdmin)
1. I-start ang **XAMPP** (Apache + MySQL).
2. Buksan ang `http://localhost/phpmyadmin`.
3. Click **Import** -> piliin ang `database/aveneer_db.sql` -> **Go**.
4. Mabubuo ang database `aveneer_db` na may tables `users`, `students`, `subjects` at pre-loaded subjects.
5. Default admin account: **username=`admin`, password=`admin123`**.

### 2. NetBeans
1. Buksan ang NetBeans -> **File > Open Project** -> piliin ang folder na `AveneerEnrollment`.
2. Right-click project -> **Properties > Libraries > Add Library** -> piliin ang **MySQL JDBC Driver** (kung wala, i-download mo `mysql-connector-j-x.x.x.jar` at idagdag sa Compile-time libraries).
3. **Run** the project (F6) - maglulunsad ng Login window.

### 3. Logo
Naka-set ang logo path sa:
```
C:\Users\Desktop\Downloads\projects\ShamilleElviñaAmongan\logo.jpg
```
Kung mag-iiba ng path, edit `src/enrollment/ui/Theme.java` line `LOGO_PATH`.

## Test Flow

1. Run project -> Login screen.
2. Click **Sign Up** -> mag-register as Student or Admin.
3. Login as Admin (`admin` / `admin123`).
4. **Manage Enrollment** -> Add students (CRUD).
5. Select isang record -> **Archive** (soft delete).
6. Sa Admin Dashboard, **Archive** -> tingnan archived records, **Restore** o **Permanently Delete**.
7. Logout, login bilang Student -> **View My Info**, **View My Subjects**.

## Tala
- Lahat ng frames may katulad na `.form` na bukas-able sa NetBeans GUI Builder (Design tab).
- Kapag nag-edit sa Design tab at nag-rebuild ang NetBeans, may chance ma-overwrite ang custom code - i-back up muna kung kakapalitan ng layout.
