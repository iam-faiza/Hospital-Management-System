# Hospital Emergency & OPD Management System

A console-based hospital management system written in Java. It handles patient records, outpatient (OPD) token queues, prescription undo, and emergency triage in one menu-driven program.

Each feature uses a data structure chosen for the job it does:

| Feature | Data structure | Why |
|---|---|---|
| Patient records (search, update, delete, sorted list) | Binary Search Tree, keyed by Patient ID | Fast lookup by ID; an in-order walk gives a sorted list |
| OPD tokens (first come, first called) | FIFO queue (linked list) | Patients are served in arrival order |
| Undo last prescription | Stack, limited to the last 5 entries | The most recent prescription is removed first |
| Emergency triage (most severe first) | Max-heap, arrival order as tie-break | The most urgent case is always at the top |

## Features
- Register, search, update, and delete patients (IDs start at 1001 and reuse freed IDs)
- Add medical history notes and prescriptions
- Undo the last prescription (up to the last 5)
- Issue and call OPD tokens in order
- Register emergency cases with severity 1 to 10, treated most severe first
- Hospital dashboard with waiting counts and the next patients to be seen

## Project structure
```
src/
  Main.java              Console menu (entry point)
  HospitalSystem.java    Connects all the data structures
  Patient.java           Patient record
  PatientBST.java        Binary Search Tree of patients
  OpdQueue.java          FIFO queue for OPD tokens
  PrescriptionStack.java Stack of the last 5 prescriptions
  Prescription.java      One prescription entry
  EmergencyHeap.java     Max-heap for emergency triage
test/
  BstTest.java           Unit test for the BST
```

## Requirements
- JDK 17 or newer (the `javac` compiler must be installed, not only the Java runtime)

## Running
```bash
bash run.sh     # Linux / macOS
run.bat         # Windows (double-click)
```

Or manually:
```bash
javac -d bin src/*.java
java -cp bin Main
```

Run the BST test:
```bash
javac -cp bin -d bin test/BstTest.java
java -cp bin BstTest
```

## Limitations
- Data is kept in memory and is lost when the program closes.
- Emergency cases are not linked to registered patient IDs.
- Auto-assigned IDs can make the BST unbalanced, which slows searches as the number of patients grows.
