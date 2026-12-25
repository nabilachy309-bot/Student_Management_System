# Student Management System — Java GUI

A Java 17 desktop application based on the existing Student Management System project. The assignment-ready launch path uses Java Swing and Java Object Serialization. The earlier MySQL windows/classes are retained in the source as legacy project material; `Main` now launches the serialization-based GUI so the required three `.dat` files are used.

## Assignment features

- Three record forms: Student, Course, and Enrollment.
- Three serializable entity classes: `Student`, `Course`, and link entity `Enrollment`.
- `java.util.Date` fields with a Swing date picker control (`JSpinner` using `SpinnerDateModel` and a `yyyy-MM-dd` date editor).
- `EnrollmentStatus` enum with `JRadioButton` options grouped using `ButtonGroup`.
- `JTable` data display on all three forms.
- `JMenuBar` navigation to all forms.
- Object serialization using `ObjectOutputStream` and `ObjectInputStream`.
- Three separate files: `data/students.dat`, `data/courses.dat`, and `data/enrollments.dat`.

## Run

Requirements: JDK 17 or newer. Open the project in NetBeans/IntelliJ, or compile from the project root:

```bash
javac -encoding UTF-8 -d out src/main/java/*.java
java -cp out Main
```

The `data` folder and `.dat` files are created automatically after saving records. Add at least one student and one course before creating an enrollment.

## Forms and navigation

Use **Records → Student Management**, **Records → Course Management**, and **Records → Enrollment Management**. Each form supports adding and deleting selected records and displays saved data in a JTable.

## Diagrams and report

See `Project_Description_ERD_Class_Diagram.pdf` for the project description, ERD, and UML class diagram. Editable Mermaid diagrams are also included in `docs/diagrams.md`.

## Serialization note

The assignment's required file storage is implemented by `FileStore.java`. Each entity collection is serialized independently. The old MySQL classes are retained for reference, but they are not used by the new `Main` launch flow.
