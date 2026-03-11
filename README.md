# 🏢 TARUMT Job Matching Portal

A console-based **Job Matching Portal** built in Java as a **Data Structure and Algorithms** assignment. The application matches job seekers with job postings based on skills, experience, location, and preferences — powered entirely by a custom **Double Linked List** ADT.

---

## ✨ Features

| Module | Description |
|---|---|
| **Job Management** | Create, view, update, and delete job postings with required skills, location, job type, and salary |
| **Applicant Management** | Register and manage applicants with their qualifications, skills (with proficiency levels), and preferences |
| **Job Application** | Applicants can apply for jobs; applications are tracked with status (Pending / Accepted / Rejected) |
| **Matching Engine** | Automatically matches applicants to jobs using a weighted scoring algorithm based on skills, experience, and location |
| **Fuzzy Search** | Search for jobs and applicants with approximate keyword matching using a custom distance-based scoring system |

---

## 🏗️ Project Architecture

The project follows a **layered architecture** with clear separation of concerns:

```
src/main/java/
├── adt/                    # Abstract Data Type
│   ├── ListInterface.java       # Generic list interface
│   └── DoubleLinkedList.java    # Custom double linked list implementation
├── entity/                 # Data Models
│   ├── Applicant.java           # Applicant entity
│   ├── Job.java                 # Job posting entity
│   ├── JobApplication.java      # Job application entity
│   └── Skill.java               # Skill with proficiency level
├── boundary/               # User Interface (Console)
│   ├── ApplicantUI.java         # Applicant menu & display
│   ├── JobUI.java               # Job menu & display
│   ├── JobApplicationUI.java    # Application management UI
│   ├── MatchUI.java             # Matching results display
│   └── SearchUI.java            # Search interface
├── control/                # Business Logic & Controllers
│   ├── main.java                # Application entry point
│   ├── ApplicantController.java # Applicant CRUD operations
│   ├── ApplicantMainManager.java
│   ├── JobController.java       # Job CRUD operations
│   ├── JobMainManager.java
│   ├── JobApplicationController.java
│   ├── MatchMainManager.java
│   └── MatchingEngineController.java  # Skill-based matching algorithm
├── dao/                    # Data Access / Initialization
│   ├── ApplicantInitializer.java    # Sample applicant data
│   └── JobInitializer.java          # Sample job data
└── utility/                # Helper Utilities
    ├── ClearScreenUtil.java
    ├── ConsoleColors.java
    ├── FuzzySearchUtil.java     # Fuzzy keyword matching
    ├── SystemPauseUtil.java
    ├── ValidateScanner.java     # Input validation
    └── ValidationUtils.java
```

---

## 🔧 Data Structures & Algorithms

### Custom Double Linked List (`DoubleLinkedList<T>`)

A fully generic, bidirectional linked list implementing `ListInterface<T>` with:

- **CRUD operations** — `add`, `remove`, `replace`, `getEntry`
- **Index-based access** — optimized traversal from nearest end
- **Merge Sort** — in-place sorting with custom `Comparator` (ascending/descending)
- **Filter** — functional filtering via `Predicate<T>`
- **Iterator** — standard Java `Iterator` support
- **Sublisting** — extract sub-ranges of the list

### Matching Algorithm

The `MatchingEngineController` scores applicant-job compatibility using:

| Factor | Score |
|---|---|
| Matching skill (min proficiency) | `+proficiency` per skill |
| Missing required skill | `-2.0` per skill |
| Sufficient experience | `+10.0` |
| Location match | `+5.0` |

### Fuzzy Search

`FuzzySearchUtil` provides approximate string matching:

| Match Type | Score |
|---|---|
| Exact match | 100 |
| Starts with keyword | 90 |
| Contains keyword | 75 |
| Edit distance ≤ 2 | 60 |
| Edit distance ≤ 3 | 50 |

---

## 🚀 Getting Started

### Prerequisites

- **Java JDK 21** or later
- **Apache Maven** 3.x
- A terminal / command prompt

### Build & Run

```bash
# Clone the repository
git clone https://github.com/chankahjun2004-max/Data-Structure-and-Algorithms-assignment.git
cd Data-Structure-and-Algorithms-assignment

# Navigate to the project
cd "Data structure and algorithm assignment"

# Build the project
mvn clean compile

# Run the application
mvn exec:java -Dexec.mainClass="com.mycompany.assignmentrevision.ASSIGNMENTREVISION"
```

Or open the project in **NetBeans IDE** and run directly.

---

## 📸 Main Menu

```
----------------------------------------------------
|        TARUMT Job Matching Portal                |
----------------------------------------------------
|  1. Job Operation                                |
|  2. Applicant Operation                          |
|  3. Search Operation                             |
|  4. Matching Operation                           |
|  0. Quit                                         |
----------------------------------------------------
```

---

## 🛠️ Tech Stack

- **Language:** Java 21
- **Build Tool:** Apache Maven
- **IDE:** NetBeans
- **Data Structure:** Custom Double Linked List (no `java.util.List` used for core data)

---

## 👤 Author

**Chan Kah Jun**

---

## 📄 License

This project is developed as part of a university assignment at **Tunku Abdul Rahman University of Management and Technology (TARUMT)**.
