<h1 align="center">Parcel Tracking & Delivery Management System</h1>

<p align="center">
  <img src="https://img.shields.io/badge/Java-25-orange" alt="Java 25">
  <img src="https://img.shields.io/badge/Spring%20Boot-4.2.0-6DB33F" alt="Spring Boot 4.2.0">
  <img src="https://img.shields.io/badge/Thymeleaf-Server--side-005F0F" alt="Thymeleaf">
  <img src="https://img.shields.io/badge/MySQL-8.0-4479A1" alt="MySQL 8.0">
  <img src="https://img.shields.io/badge/Maven-Wrapper-C71A36" alt="Maven Wrapper">
  <img src="https://img.shields.io/badge/License-MIT-yellow.svg" alt="MIT License">
</p>

A web-based Parcel Tracking and Delivery Management System built with Java and Spring Boot. Post office staff can register parcels and record each status change as a parcel moves through the delivery lifecycle, and customers can track a parcel using its tracking ID.

## Overview

| Item | Details |
|------|---------|
| Domain | Sri Lanka Postal Department: parcel tracking and delivery |
| Entities | PostOffice, Parcel, ParcelHistory |
| Key operation | Record a parcel status change (creates a history entry and updates the current status) |
| Customer feature | Track a parcel by tracking ID, with full journey history |
| Optional features | QR code generation and scanning, user authentication |

### Business Rules

| Rule | Description |
|------|-------------|
| Positive weight | Parcel weight must be a positive number |
| Unique tracking ID | Each parcel has a unique tracking ID (e.g. PCL12345) |
| Valid offices | A parcel cannot reference a non-existent post office |
| Required fields | Names, contact numbers, weight, category and office selections are validated |
| Status history | Every status change creates a new history record |

## Features

- Add, update and list post offices, showing whether each is active or inactive
- Register parcels with sender, receiver, weight, category, origin and destination offices
- Generate a unique tracking ID for each parcel
- Update parcel details such as contact details, delivery address and weight
- Record status changes through the delivery lifecycle, with timestamp, location and remarks
- Customer tracking page: search by tracking ID and view current status and full history
- Dashboard: parcel count per status, active post office count and the 10 most recent updates
- Clear message when a tracking ID cannot be found
- Optional: QR code generation for each parcel, and QR scanning to retrieve parcel details
- Optional: user authentication (not required by the brief)

## Parcel Status Lifecycle

```
Registered → At Origin Post Office → In Transit → At Destination Post Office → Out for Delivery → Delivered
```

Exception statuses, used when normal delivery cannot continue:

- Delivery Attempt Failed
- On Hold
- Returned to Origin

## Tech Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 25 | Programming language |
| Spring Boot | 4.2.0 | Application framework |
| Spring MVC | (managed by Spring Boot) | Handles web requests and routing |
| Thymeleaf | (managed by Spring Boot) | Server-side HTML templates for the user interface |
| Spring Data JPA / Hibernate | (managed by Spring Boot) | Database access and entity mapping |
| MySQL | 8.0+ | Relational database |
| Bean Validation | (managed by Spring Boot) | Input validation on forms |
| ZXing | [version TBD] | QR code generation (optional feature) |
| Spring Security | (managed by Spring Boot) | Authentication (optional feature) |
| Maven Wrapper | (`mvnw`) | Builds and runs the project without a separate Maven install |
| JUnit 5 | (managed by Spring Boot) | Test framework |
| Mockito | (managed by Spring Boot) | Fake collaborators for service tests |
| Git / GitHub | — | Version control |

## Project Structure

```
parcel-tracking-system/
├── src/
│   ├── main/
│   │   ├── java/com/chathurangak/parceltracker/
│   │   │   ├── controller/     # Web controllers (HTTP requests, views)
│   │   │   ├── service/        # Business rules, status lifecycle, history
│   │   │   ├── repository/     # Spring Data JPA repositories
│   │   │   ├── model/          # Entities (PostOffice, Parcel, ParcelHistory) and enums
│   │   │   ├── dto/            # Form and request objects
│   │   │   ├── exception/      # Custom exceptions and @ControllerAdvice handler
│   │   │   └── config/         # Configuration, DataLoader, security (optional)
│   │   └── resources/
│   │       ├── templates/      # Thymeleaf views
│   │       ├── static/         # CSS and JavaScript
│   │       └── application.properties
│   └── test/java/...           # JUnit 5 and Mockito tests
├── docs/                       # UML diagrams and screenshots
├── pom.xml
└── README.md
```

## Getting Started

### Prerequisites

- JDK 25
- MySQL 8.0 or later
- IntelliJ IDEA (or another Java IDE)
- Git

### 1. Clone the Repository

```bash
git clone https://github.com/chathuranga-K/parcel-tracking-system.git
cd parcel-tracking-system
```

### 2. Create the Database

Log in to MySQL and create an empty database:

```sql
CREATE DATABASE parcel_tracking;
```

### 3. Configure the Database Connection

Edit `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/parcel_tracking
spring.datasource.username=your_mysql_user
spring.datasource.password=your_mysql_password
spring.jpa.hibernate.ddl-auto=update
spring.thymeleaf.cache=false
```

Tables are created automatically on first start-up.

### 4. Run the Application

```bash
./mvnw spring-boot:run
```

On Windows, use `mvnw.cmd spring-boot:run`.

Once the application has started, open:

```
http://localhost:8080
```

### 5. Sample Data

Sample post offices and parcels are loaded at start-up by `DataLoader` (in the `config` package). It only inserts data when the database is empty, so restarting the application does not create duplicates. To reset the data, drop and recreate the `parcel_tracking` database, then restart.

### Run the Tests

```bash
./mvnw test
```

On Windows, use `mvnw.cmd test`.

## Pages

| Page | URL | Description |
|------|-----|-------------|
| Home | `/` | Entry point with a link to the tracking page |
| Dashboard | `/dashboard` | Parcel counts by status, active office count, recent updates |
| Post offices | `/offices` | List, add and update post offices |
| Parcels | `/parcels` | List and register parcels |
| Parcel details | `/parcels/{id}` | Parcel details, update form and full status history |
| Record status | `/parcels/{id}/status` | Record a new status change with location and remarks |
| Track parcel | `/track` | Customer tracking by tracking ID |
| QR scan *(optional)* | `/scan` | Scan a parcel QR code to view and update it |
| Login *(optional)* | `/login` | Staff sign-in |

## Architecture

The application follows a layered MVC structure:

- **Controller** handles HTTP requests and returns Thymeleaf views. It contains no business rules.
- **Service** holds the business rules: validation, the status lifecycle and history recording.
- **Repository** handles data access through Spring Data JPA.
- **Model** contains the JPA entities and the status enum.

Controllers depend on services, and services depend on repositories. Nothing calls upwards.

## Documentation

- Class diagram: [link TBD]
- Sequence diagram (status update): [link TBD]
- Development log: [DEVLOG.md](DEVLOG.md)
- Design notes: [DESIGN-NOTES.md](DESIGN-NOTES.md)
- Testing notes: [TESTING-NOTES.md](TESTING-NOTES.md)

## Known Limitations

- Data is stored in MySQL, so records persist between restarts, but the sample data is only seeded into an empty database.
- QR scanning needs a device with a camera, or a QR image upload as a fallback.
- [Add any further limitations you identify.]

## Licence

This project is licensed under the MIT Licence. See the [LICENSE](LICENSE) file for details.

## Author

GitHub: [@chathuranga-K](https://github.com/chathuranga-K)

<p align="center">
  <a href="https://www.linkedin.com/in/chathurang" target="_blank">
    <img src="https://img.shields.io/badge/LinkedIn-0A66C2?style=for-the-badge&logo=linkedin&logoColor=white" alt="LinkedIn"/>
  </a>
  <a href="https://github.com/chathuranga-K" target="_blank">
    <img src="https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white" alt="GitHub"/>
  </a>
</p>

---

<p align="center">
  Informatics Institute of Technology · Java with Object-Oriented Programming
</p>
