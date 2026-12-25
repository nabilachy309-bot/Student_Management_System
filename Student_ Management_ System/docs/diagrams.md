# ERD

```mermaid
erDiagram
    STUDENT ||--o{ ENROLLMENT : makes
    COURSE  ||--o{ ENROLLMENT : contains
    STUDENT {
      int studentId PK
      string name
      string email
      string phone
      Date dateOfBirth
    }
    COURSE {
      int courseId PK
      string courseName
      double credit
      string department
    }
    ENROLLMENT {
      int enrollmentId PK
      int studentId FK
      int courseId FK
      Date enrollmentDate
      EnrollmentStatus status
    }
```

# UML Class Diagram

```mermaid
classDiagram
    class Student {
      -int studentId
      -String name
      -String email
      -String phone
      -Date dateOfBirth
      +getStudentId() int
      +getName() String
      +getDateOfBirth() Date
    }
    class Course {
      -int courseId
      -String courseName
      -double credit
      -String department
      +getCourseId() int
      +getCourseName() String
    }
    class Enrollment {
      -int enrollmentId
      -int studentId
      -int courseId
      -Date enrollmentDate
      -EnrollmentStatus status
      +getEnrollmentId() int
      +getStatus() EnrollmentStatus
    }
    class EnrollmentStatus {
      <<enumeration>>
      ACTIVE
      COMPLETED
      CANCELLED
    }
    Student "1" <-- "0..*" Enrollment : studentId
    Course "1" <-- "0..*" Enrollment : courseId
    Enrollment --> EnrollmentStatus
```
