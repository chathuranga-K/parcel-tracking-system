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

### Business Rules

| Rule | Description |
|------|-------------|
| Positive weight | Parcel weight is required and must be greater than 0 |
| Unique tracking ID | Each parcel gets a generated tracking ID (e.g. PCL1A2B3C) |
| Valid offices | Origin, destination and current locations must be existing post offices |
| Required fields | Sender and receiver names and addresses, weight, category and office selections are validated |
| Contact number format | Post office contact numbers must be 10 digits starting with 0 |
| Protected offices | A post office cannot be deleted while parcels are linked to it |
| Allowed status changes | A parcel can only move to the next status allowed by its current status |
| Status history | Every status change creates a new history record |

## Features

- Add, update, activate/deactivate and list post offices
- Register parcels with sender, receiver, weight, category, origin and destination offices
- Generate a unique tracking ID for each parcel
- Edit parcel details: sender, receiver, weight and category
- Record status changes through the delivery lifecycle, with timestamp, location and remarks
- Customer tracking page: search by tracking ID and view current status and full history
- Dashboard: parcel count per status, active post office count and the 10 most recent updates
- Clear messages for validation errors and for a tracking ID that cannot be found

### Future Improvements

- QR code generation for each parcel, and QR scanning to retrieve parcel details
- Staff login and user authentication

## Parcel Status Lifecycle

```
Registered → Accepted at Post Office → In Transit → Arrived at Destination → Out for Delivery → Delivered
```

Exception statuses, used when normal delivery cannot continue:

- Delivery Failed
- On Hold
- Returned to Sender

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
| Bootstrap | 6.0.0-alpha.1 | Styling for the user interface |
| Maven Wrapper | (`mvnw`) | Builds and runs the project without a separate Maven install |
| Git / GitHub | — | Version control |

## Project Structure

```
parcel-tracking-system/
├── src/
│   ├── main/
│   │   ├── java/io/github/chathuranga_K/parcel_tracking_system/
│   │   │   ├── controller/     # DashboardController, ParcelController,
│   │   │   │                   # ParcelTrackingController, PostOfficeController
│   │   │   ├── enums/          # Category, ParcelStatus
│   │   │   ├── model/          # Parcel, ParcelHistory, PostOffice
│   │   │   ├── repository/     # Spring Data JPA repositories
│   │   │   ├── service/        # Business rules, status lifecycle, history
│   │   │   └── ParcelTrackingSystemApplication.java
│   │   └── resources/
│   │       ├── static/
│   │       │   ├── css/        # form.css, heading.css
│   │       │   └── js/
│   │       ├── templates/
│   │       │   ├── dashboard/      # index.html
│   │       │   ├── parcels/        # index, form, editForm, status, history
│   │       │   ├── post-offices/   # index, form, editForm
│   │       │   └── track/          # search, result
│   │       └── application.properties
│   └── test/
├── pom.xml
├── mvnw
├── mvnw.cmd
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
CREATE DATABASE postal_tracking;
```

### 3. Configure the Database Connection

Edit `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/postal_tracking
spring.datasource.username=your_mysql_user
spring.datasource.password=your_mysql_password
spring.jpa.hibernate.ddl-auto=update
spring.thymeleaf.cache=false
```

Replace `your_mysql_user` and `your_mysql_password` with your own MySQL login. Do not commit a real password to GitHub. Tables are created automatically on first start-up.

### 4. Run the Application

```bash
./mvnw spring-boot:run
```

On Windows, use `mvnw.cmd spring-boot:run`.

Once the application has started, open:

```
http://localhost:8080/dashboard
```

### Run the Tests

```bash
./mvnw test
```

On Windows, use `mvnw.cmd test`.

## Pages

| Page | URL | Description |
|------|-----|-------------|
| Dashboard | `/dashboard` | Parcel counts by status, active office count, recent updates |
| Post offices | `/post-offices` | List, add and update post offices |
| Parcels | `/parcels` | List and register parcels |
| Edit parcel | `/parcels/{id}/edit` | Update sender, receiver, weight and category |
| Parcel history | `/parcels/{id}/history` | Full status history of a parcel |
| Record status | `/parcels/{id}/status` | Record a new status change with location and remarks |
| Track parcel | `/track/search` | Customer tracking by tracking ID |

## Architecture

The application follows a layered MVC structure:

- **Controller** handles HTTP requests and returns Thymeleaf views. It contains no business rules.
- **Service** holds the business rules: validation, the status lifecycle and history recording.
- **Repository** handles data access through Spring Data JPA.
- **Model** contains the JPA entities and the status enums.

Controllers depend on services, and services depend on repositories.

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