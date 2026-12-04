# LearnTrack

LearnTrack is a Core Java console application for managing students, courses, and
enrollments. Data is kept in memory and is lost when the application exits.

## Features

- Add, list, search, update, and deactivate students.
- Add, list, activate, and deactivate courses.
- Enroll students, view their enrollments, and complete or cancel enrollments.

## Compile and run

Install JDK 11 or later and run these commands from the project root in
PowerShell:

In an IDE, mark `src` as the source root and run
`com.airtribe.learntrack.ui.Main`. Choose a numbered menu option and enter the
requested information. IDs are shown when records are created.

Students and courses must be active to create an enrollment, and a student
cannot have two active enrollments in the same course. An active enrollment
can be completed or cancelled; historical enrollments remain visible.
Deactivating a student or course does not change existing enrollments. 

## Class diagram

```mermaid
Project: LearnTrack [ Student & Course Management
System] (Core Java)
Suggested Directory Structure
src/
└── com/
└── airtribe/
└── learntrack/
├── Main.java // Menu & application
entry point
│
├── entity/
│ ├── Person.java
│ ├── Student.java
│ ├── Course.java
│ └── Enrollment.java
│
├── repository/ // Data storage layer
(in-memory)
│ ├── StudentRepository.java
│ ├── CourseRepository.java
│ └── EnrollmentRepository.java
│
├── service/ // Business logic layer
│ ├── StudentService.java
│ ├── CourseService.java
│ └── EnrollmentService.java
│
├── exception/
│ ├── EntityNotFoundException.java
│ └── InvalidInputException.java // optional
│
├── util/
│ ├── IdGenerator.java
│ └── InputValidator.java
│
├── constants/ // Application-wide
constants
│ ├── MenuOptions.java
│ └── AppConstants.java
│
└── enums/ // Fixed values / states
├── EnrollmentStatus.java
└── CourseStatus.java // optional
5. Team Roles & Responsibilities (Example)
Member Responsibility Module(s)
1 Entities, constructors, inheritance, encapsulation entity/
2 Services & business logic, menu flows service/, Main.java
3 Utilities, exceptions, documentation, README, docs util/, exception/,
docs/
```

Enrollments refer to students and courses by ID rather than holding object
references. `Trainer` demonstrates inheritance but is not used by the menus.

## Documentation

See `docs\Setup_Instructions.md`, `docs\JVM_Basics.md`, and
`docs\Design_Notes.md` for more information.
