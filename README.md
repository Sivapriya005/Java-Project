# Medicine Expiry Alert System

A console-based Java application that helps users manage medicines and track their expiry dates. It classifies each medicine as **Expired**, **Near-expiry** or **Valid**.

## Features
- User registration and login
- Separate dashboards for Home, Hospital and Medical users
- Add, view, update and delete medicines (CRUD operations)
- Expiry status detection: Expired, Near-expiry, Valid
- Secure database queries using PreparedStatement

## Tech Stack
- Core Java (OOP, Collections, Exception Handling)
- JDBC
- MySQL
- Eclipse IDE

## Project Structure
- `Userloginpage.java` - main menu, registration and login
- `UserDashboard.java` - redirects users based on user type
- `HomeDashboard.java` - dashboard for home users
- `HospitalDashboard.java` - dashboard for hospital users
- `MedicalDashboard.java` - dashboard for medical shop users
- `Organizationdashboard.java` - organization details
- `ExpiryAlert.java` - expiry status checking

## How to Run
1. Install Java (JDK) and MySQL.
2. Create the database and tables in MySQL.
3. Add the MySQL JDBC driver to the project.
4. Update the database URL, username and password in `Userloginpage.java`.
5. Run `Userloginpage.java`.

## Author
**Siva Priya**
B.Voc Software Development | Aspiring Java Full Stack Developer
