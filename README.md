<div align="center">

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:0B1120,50:0D9488,100:2DD4BF&height=250&section=header&text=VITALIS&fontSize=90&fontColor=FFFFFF&animation=fadeIn&fontAlignY=38&desc=Smarter%20Management.%20Better%20Care.&descAlignY=60&descSize=20" width="100%"/>

<a href="https://git.io/typing-svg">
<img src="https://readme-typing-svg.demolab.com?font=Fira+Code&weight=600&size=23&duration=3000&pause=1000&color=0D9488&center=true&vCenter=true&width=850&height=55&lines=NEXT-GENERATION+HOSPITAL+MANAGEMENT;ENGINEERED+WITH+JAVA+%26+JAVAFX;SMARTER+MANAGEMENT.+BETTER+CARE.;WHERE+OBJECT-ORIENTED+DESIGN+MEETS+HEALTHCARE" alt="Typing SVG"/>
</a>

<br/>

<img src="https://img.shields.io/badge/Java-25-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white"/>
<img src="https://img.shields.io/badge/JavaFX-27-0D9488?style=for-the-badge"/>
<img src="https://img.shields.io/badge/OOP-Final%20Project-6366F1?style=for-the-badge"/>
<img src="https://img.shields.io/badge/Platform-Desktop-0078D4?style=for-the-badge&logo=windows&logoColor=white"/>

<br/>

<img src="https://img.shields.io/badge/Core%20Tests-52%2F52%20Passed-22C55E?style=flat-square"/>
<img src="https://img.shields.io/badge/Architecture-Layered-0D9488?style=flat-square"/>
<img src="https://img.shields.io/badge/Storage-File%20Based-F59E0B?style=flat-square"/>
<img src="https://img.shields.io/badge/Theme-Light%20%26%20Dark-6366F1?style=flat-square"/>
<img src="https://img.shields.io/badge/Version-1.0-0D9488?style=flat-square"/>
<img src="https://img.shields.io/badge/Status-GUI%20Testing-F59E0B?style=flat-square"/>

<br/><br/>

**A modern hospital management desktop application built with Java, JavaFX and the power of Object-Oriented Programming.**

<br/>

[Overview](#-overview) •
[Features](#-core-features) •
[Architecture](#-system-architecture) •
[Installation](#-getting-started) •
[Developer](#-meet-the-developer)

</div>

---

## 🩺 Overview

**VITALIS** is a modern, object-oriented Hospital Management System designed to simplify hospital administration, organize medical records, manage hospital resources and provide meaningful operational insights through an intuitive desktop interface.

Developed as a final semester project for the **Object-Oriented Programming Lab**, VITALIS transforms fundamental programming concepts into a practical healthcare management application.

Unlike traditional console-based academic projects, VITALIS combines structured Java programming with a modern JavaFX graphical interface, reusable components, persistent file storage and dynamic reporting.

<div align="center">

### Our Vision

*Technology should simplify healthcare management, not complicate it.*

**One system. Connected records. Smarter management.**

</div>

---

## 📊 Project at a Glance

<div align="center">

<table>
<tr>
<td align="center" width="180">
<h1>06</h1>
<b>Management Pages</b>
</td>
<td align="center" width="180">
<h1>02</h1>
<b>Patient Categories</b>
</td>
<td align="center" width="180">
<h1>02</h1>
<b>Visual Themes</b>
</td>
<td align="center" width="180">
<h1>52</h1>
<b>Passed Core Tests</b>
</td>
</tr>
<tr>
<td align="center">
<h1>02</h1>
<b>Core Interfaces</b>
</td>
<td align="center">
<h1>10</h1>
<b>Beds Per Ward</b>
</td>
<td align="center">
<h1>05</h1>
<b>Emergency Levels</b>
</td>
<td align="center">
<h1>04</h1>
<b>Data Storage Files</b>
</td>
</tr>
</table>

<sub>These figures represent application capabilities and core test results, not live hospital records.</sub>

</div>

---

## ✨ Core Features

| Module | Functionality |
|:---|:---|
| 📊 **Smart Dashboard** | Dynamic hospital statistics, quick actions and resource visualization |
| 👤 **Patient Management** | Register, update, delete and search patient records |
| 🩺 **Doctor Management** | Manage doctors, specializations and supervised wards |
| 🏥 **Ward Management** | Create wards and assign supervising doctors |
| 🛏️ **Admission Management** | Admit and discharge registered patients |
| 🚨 **Emergency Management** | Five emergency levels with calculated treatment priorities |
| 🔍 **Centralized Search** | Search by patient ID, illness or doctor ID |
| 📈 **Reports & Analytics** | Emergency reports, occupancy reports and resource summaries |
| 💾 **Persistent Storage** | Save records to local files and restore them on startup |
| 🌗 **Dual Themes** | Switch between light and dark interfaces |
| 🛡️ **Data Validation** | Prevent invalid records, duplicate IDs and invalid admissions |
| 🧭 **Modern Navigation** | Animated collapsible sidebar with six management pages |

---

## 🖥️ Application Modules

### 01 — Smart Dashboard

The central command center of VITALIS.

- Total registered patients
- Total registered doctors
- Hospital ward statistics
- Available bed information
- Patient category distribution
- Hospital occupancy visualization
- Emergency patient overview
- Quick navigation actions

### 02 — Patient Management

A dedicated workspace for organizing patient records.

- Regular and emergency patient registration
- Unique patient identification
- Patient name, age and illness management
- Emergency level selection
- Treatment priority calculation
- Record modification and deletion
- Interactive patient table
- Live record searching

### 03 — Doctor Management

Manage medical professionals and their responsibilities.

- Doctor registration
- Medical specialization management
- Unique doctor identification
- Doctor record updates
- Assigned ward information
- Doctor ID searching
- Protection against deleting active ward supervisors

### 04 — Ward Management

A centralized hospital resource management module.

- Unique ward creation
- Supervising doctor assignment
- Supervisor reassignment
- Patient admission and discharge
- Maximum capacity of ten patients per ward
- Occupied and available bed counts
- Dynamic occupancy progress bars
- Admitted patient records
- Duplicate admission prevention

### 05 — Search Records

Retrieve hospital information from one unified interface.

- Search by patient ID
- Search by illness
- Search by doctor ID
- Categorized search results
- Detailed patient information
- Patient admission status
- Doctor supervision details

### 06 — Reports & Analytics

Transform hospital records into operational insights.

- Emergency patient priority report
- Emergency level distribution chart
- Ward occupancy report
- Hospital bed utilization chart
- Resource availability summary
- Highest-priority patient ordering
- Dynamic report refreshing

---

## 🚨 Patient Classification

VITALIS uses inheritance and runtime polymorphism to represent different categories of patients.

<div align="center">

| Category | Description | Treatment Priority |
|:---:|:---|:---:|
| 🟢 **Regular Patient** | Standard registered patient | 1 |
| 🔴 **Emergency Patient** | Patient assigned an emergency level | 2–6 |

</div>

### Emergency Priority Model

| Emergency Level | Classification | System Priority |
|:---:|:---|:---:|
| 🟢 Level 1 | Minimal | 2 |
| 🔵 Level 2 | Low | 3 |
| 🟡 Level 3 | Moderate | 4 |
| 🟠 Level 4 | High | 5 |
| 🔴 Level 5 | Critical | 6 |

Emergency patients are displayed in descending order of calculated treatment priority.

> This priority model is designed for academic demonstration of runtime polymorphism. It is not a clinically validated medical triage system.

---

## 🏥 Hospital Business Rules

VITALIS enforces hospital management constraints through its business logic layer.

| Rule | Constraint |
|:---|:---|
| Patient identification | Every patient must have a unique ID |
| Doctor identification | Every doctor must have a unique ID |
| Ward identification | Every ward must have a unique number |
| Ward supervision | Every ward must have exactly one supervising doctor |
| Doctor responsibility | A doctor may supervise multiple wards |
| Ward capacity | Maximum ten patients per ward |
| Patient admission | A patient may occupy only one ward at a time |
| Emergency level | Must be between 1 and 5 |
| Patient age | Must be between 0 and 120 |
| Doctor deletion | Supervising doctors cannot be deleted until reassigned |
| Patient discharge | Removes admission without deleting the patient record |

### Ward Occupancy Indicators

| Occupancy | Indicator |
|:---:|:---|
| 0–69% | 🟢 Available |
| 70–89% | 🟡 Near Capacity |
| 90–99% | 🔴 High Occupancy |
| 100% | 🔴 Full |

These rules are supported by the underlying hospital and ward classes, rather than relying entirely on the graphical interface.

---

## 🏗️ System Architecture

VITALIS follows a layered architecture that separates the graphical interface, business rules, domain models, repositories and file persistence.

```mermaid
flowchart TD

    A["VITALIS Application"] --> B["Main.java"]

    B --> C["JavaFX Presentation Layer"]

    C --> D1["Dashboard"]
    C --> D2["Patient Management"]
    C --> D3["Doctor Management"]
    C --> D4["Ward Management"]
    C --> D5["Search Records"]
    C --> D6["Reports and Analytics"]

    D1 --> E["Hospital Service"]
    D2 --> E
    D3 --> E
    D4 --> E
    D5 --> E
    D6 --> E

    E --> F["Generic HospitalRepository"]
    E --> G["Domain Models"]
    E --> H["Validation"]

    F --> G

    G --> I["Patient"]
    G --> J["Doctor"]
    G --> K["Ward"]

    I --> L["RegularPatient"]
    I --> M["EmergencyPatient"]

    B --> N["FileManager"]

    D2 --> N
    D3 --> N
    D4 --> N

    N --> E

    N --> O["Local Data Files"]

    classDef primary fill:#0D9488,color:#FFFFFF,stroke:#2DD4BF
    classDef secondary fill:#1E293B,color:#FFFFFF,stroke:#64748B
    classDef model fill:#0F766E,color:#FFFFFF,stroke:#2DD4BF

    class A,B,E primary
    class C,D1,D2,D3,D4,D5,D6,F,H,N,O secondary
    class G,I,J,K,L,M model
```

### Architectural Layers

| Layer | Responsibility |
|:---|:---|
| Application | Application startup and page integration |
| Presentation | JavaFX layouts, controls and user interaction |
| Service | Hospital operations and business rules |
| Model | Patient, Doctor and Ward objects |
| Repository | Generic record management |
| Persistence | Reading and writing local data files |
| Utility | Input validation |
| Testing | Verification of core application behavior |

---

## 🧬 Object-Oriented Design

VITALIS is built around the fundamental principles of Object-Oriented Programming.

| OOP Concept | Implementation |
|:---|:---|
| **Encapsulation** | Private attributes with controlled access through constructors, getters and setters |
| **Inheritance** | `RegularPatient` and `EmergencyPatient` extend `Patient` |
| **Abstraction** | Abstract `Patient` class defines common patient behavior |
| **Polymorphism** | Overridden patient detail and treatment priority methods |
| **Interfaces** | `Searchable` and `Recordable` define reusable contracts |
| **Association** | Ward and supervising Doctor relationships |
| **Aggregation** | Wards contain independently existing Patient objects |
| **Composition** | Hospital creates and owns its repository objects |
| **Generics** | `HospitalRepository<T extends Searchable>` |
| **Collections** | `ArrayList<T>` manages dynamic records |
| **Exception Handling** | Handles invalid input and file operation errors |
| **Event-Driven Programming** | JavaFX buttons, listeners and navigation events |

### Runtime Polymorphism

```java
Patient regular = new RegularPatient(
    "P001", "Sample Patient", 25, "Fever"
);

Patient emergency = new EmergencyPatient(
    "P002", "Sample Emergency Patient", 30, "Injury", 5
);

System.out.println(regular.calculateTreatmentPriority());
System.out.println(emergency.calculateTreatmentPriority());
```

**Output:**

```text
1
6
```

The same method executes different implementations according to the actual patient object.

### Generic Repository

```java
HospitalRepository<Patient> patients =
    new HospitalRepository<>();

HospitalRepository<Doctor> doctors =
    new HospitalRepository<>();
```

A single reusable repository implementation manages different object types while maintaining compile-time type safety.

---

## 📐 Core Class Diagram

```mermaid
classDiagram

    class Searchable {
        <<interface>>
        +search(String keyword) boolean
    }

    class Recordable {
        <<interface>>
        +toRecord() String
    }

    class Patient {
        <<abstract>>
        -String patientId
        -String name
        -int age
        -String illness
        +displayPatientDetails() String
        +calculateTreatmentPriority() int
        +search(String keyword) boolean
    }

    class RegularPatient {
        +displayPatientDetails() String
        +calculateTreatmentPriority() int
        +toRecord() String
    }

    class EmergencyPatient {
        -int emergencyLevel
        +getEmergencyLevel() int
        +setEmergencyLevel(int level)
        +displayPatientDetails() String
        +calculateTreatmentPriority() int
        +toRecord() String
    }

    class Doctor {
        -String doctorId
        -String name
        -String specialization
        +displayDoctorDetails() String
        +search(String keyword) boolean
        +toRecord() String
    }

    class Ward {
        -String wardNumber
        -Doctor supervisingDoctor
        -ArrayList patients
        -int MAX_CAPACITY
        +admitPatient(Patient patient) boolean
        +dischargePatient(String patientId) boolean
        +getPatientCount() int
        +getAvailableBeds() int
        +getOccupancyPercentage() double
        +isFull() boolean
    }

    class HospitalRepository~T~ {
        -ArrayList records
        +add(T record)
        +remove(T record) boolean
        +search(String keyword) ArrayList
        +getAll() ArrayList
        +displayAll()
        +count() int
    }

    class Hospital {
        +addPatient(Patient patient) boolean
        +addDoctor(Doctor doctor) boolean
        +addWard(String wardNumber, String doctorId) boolean
        +admitPatient(String patientId, String wardNumber) boolean
        +dischargePatient(String patientId, String wardNumber) boolean
        +getHospitalOccupancy() double
    }

    class FileManager {
        +saveAll(Hospital hospital)
        +loadAll(Hospital hospital) ArrayList
    }

    Patient <|-- RegularPatient
    Patient <|-- EmergencyPatient

    Searchable <|.. Patient
    Recordable <|.. Patient
    Searchable <|.. Doctor
    Recordable <|.. Doctor

    Hospital "1" *-- "2" HospitalRepository
    Hospital "1" o-- "0..*" Ward

    Ward "0..*" --> "1" Doctor : supervised by
    Ward "0..1" o-- "0..10" Patient : admits

    HospitalRepository ..> Searchable : type bound
    FileManager ..> Hospital : saves and loads
```

> This diagram summarizes the core domain architecture. The complete submission UML will include additional classes and methods.

---

## 🔄 Patient Management Workflow

```mermaid
flowchart TD

    A["Register Patient"] --> B{"Valid Information?"}

    B -->|No| C["Display Validation Error"]
    C --> A

    B -->|Yes| D{"Patient Category"}

    D -->|Regular| E["Create RegularPatient"]
    D -->|Emergency| F["Select Emergency Level"]

    F --> G["Create EmergencyPatient"]

    E --> H["Add to Hospital Repository"]
    G --> H

    H --> I["Save Patient Record"]

    I --> J{"Admission Required?"}

    J -->|No| K["Patient Remains Registered"]

    J -->|Yes| L["Select Hospital Ward"]

    L --> M{"Available Bed and No Existing Admission?"}

    M -->|No| N["Display Admission Error"]
    N --> L

    M -->|Yes| O["Admit Patient"]

    O --> P["Update Ward Occupancy"]

    P --> Q["Save Admission Records"]

    Q --> R["Update Dashboard and Reports"]

    R --> S["Discharge Patient"]

    S --> T["Release Hospital Bed"]

    T --> U["Preserve Patient Record"]

    classDef success fill:#0D9488,color:#FFFFFF,stroke:#2DD4BF
    classDef error fill:#DC2626,color:#FFFFFF,stroke:#F87171
    classDef decision fill:#1E293B,color:#FFFFFF,stroke:#64748B

    class A,H,I,O,P,Q,R,S,T,U success
    class C,N error
    class B,D,J,M decision
```

---

## 🌗 User Interface Design

VITALIS is designed to provide a clean, modern and consistent desktop experience.

<div align="center">

<table>
<tr>
<td align="center" width="350">
<h2>☀️ Light Mode</h2>
<p>Clean surfaces, soft backgrounds and professional teal accents.</p>
</td>
<td align="center" width="350">
<h2>🌙 Dark Mode</h2>
<p>Deep navy surfaces, comfortable contrast and modern teal highlights.</p>
</td>
</tr>
</table>

</div>

### Design System

| Color | Hex Code | Purpose |
|:---|:---:|:---|
| Medical Teal | `#0D9488` | Primary brand color |
| Aqua Teal | `#2DD4BF` | Dark mode accent |
| Midnight Navy | `#0B1120` | Dark background |
| Slate | `#1E293B` | Dark interface cards |
| Cloud White | `#F4F7FB` | Light background |
| Emerald | `#22C55E` | Successful operations |
| Amber | `#F59E0B` | Warning indicators |
| Medical Red | `#EF4444` | Emergency and error indicators |

### Interface Components

- Collapsible animated sidebar
- Dynamic statistics cards
- Interactive data tables
- Styled registration forms
- Occupancy progress indicators
- Bar charts and pie charts
- Status badges
- Confirmation dialogs
- Live search fields
- Smooth page entrance animations

---

## 📸 Application Showcase

Application screenshots will be added after the complete JavaFX interface has been launched and visually verified.

| Screen | Preview Status |
|:---|:---:|
| Dashboard — Light Mode | Coming Soon |
| Dashboard — Dark Mode | Coming Soon |
| Patient Management | Coming Soon |
| Doctor Management | Coming Soon |
| Ward Management | Coming Soon |
| Search Records | Coming Soon |
| Reports & Analytics | Coming Soon |

---

## 💾 Data Persistence

VITALIS uses Java file handling instead of an external database.

Hospital records are stored locally using structured text files.

| File | Stored Information |
|:---|:---|
| `patients.txt` | Regular and emergency patient records |
| `doctors.txt` | Doctor information and specializations |
| `wards.txt` | Ward numbers and supervising doctor IDs |
| `admissions.txt` | Patient-to-ward admission relationships |

### Persistence Workflow

```mermaid
flowchart LR

    A["User Operation"] --> B["Hospital Service"]
    B --> C["In-Memory Records"]
    C --> D["FileManager"]
    D --> E["Local Text Files"]

    E --> F["Application Restart"]
    F --> G["Load Records"]
    G --> C

    classDef teal fill:#0D9488,color:#FFFFFF,stroke:#2DD4BF
    classDef dark fill:#1E293B,color:#FFFFFF,stroke:#64748B

    class A,B,D,G teal
    class C,E,F dark
```

### Storage Characteristics

- Automatic saving after successful record changes
- Automatic loading during application startup
- Restoration of ward and admission relationships
- Missing-file handling
- Invalid-record reporting
- File operation exception handling
- No external database installation required

Generated hospital records are excluded from Git version control.

> VITALIS is an academic prototype. Use fictional records only. It does not implement production-grade medical data encryption, authentication or regulatory compliance.

---

## 🛠️ Technologies Used

<div align="center">

<img src="https://skillicons.dev/icons?i=java,vscode,git,github,css&theme=dark" alt="Technology Stack"/>

<br/><br/>

<img src="https://img.shields.io/badge/JavaFX-Graphical%20Interface-0D9488?style=for-the-badge"/>
<img src="https://img.shields.io/badge/Java%20I%2FO-Persistence-F59E0B?style=for-the-badge"/>
<img src="https://img.shields.io/badge/Java%20Collections-Data%20Management-6366F1?style=for-the-badge"/>
<img src="https://img.shields.io/badge/CSS-Theme%20Engine-1572B6?style=for-the-badge&logo=css3&logoColor=white"/>

</div>

| Technology | Purpose |
|:---|:---|
| Java | Core application programming |
| JavaFX | Desktop graphical user interface |
| CSS | Light and dark theme styling |
| Java Collections | Dynamic record management |
| Java File I/O | Local data persistence |
| Visual Studio Code | Development environment |
| Git | Version control |
| GitHub | Source code hosting |
| Mermaid | Architecture and workflow diagrams |

---

## 📂 Project Structure

```text
VITALIS/
│
├── src/
│   │
│   ├── app/
│   │   └── Main.java
│   │
│   ├── gui/
│   │   ├── Dashboard.java
│   │   ├── PatientView.java
│   │   ├── DoctorView.java
│   │   ├── WardView.java
│   │   ├── SearchView.java
│   │   ├── ReportsView.java
│   │   ├── Navigation.java
│   │   └── ThemeManager.java
│   │
│   ├── interfaces/
│   │   ├── Searchable.java
│   │   └── Recordable.java
│   │
│   ├── models/
│   │   ├── Patient.java
│   │   ├── RegularPatient.java
│   │   ├── EmergencyPatient.java
│   │   ├── Doctor.java
│   │   └── Ward.java
│   │
│   ├── repository/
│   │   └── HospitalRepository.java
│   │
│   ├── services/
│   │   └── Hospital.java
│   │
│   ├── storage/
│   │   └── FileManager.java
│   │
│   ├── utils/
│   │   └── Validation.java
│   │
│   └── tests/
│       └── HospitalTest.java
│
├── resources/
│   └── css/
│       ├── light.css
│       └── dark.css
│
├── data/                       # Generated locally
│   ├── patients.txt
│   ├── doctors.txt
│   ├── wards.txt
│   └── admissions.txt
│
├── .gitignore
└── README.md
```

Local IDE settings, compiled classes and generated hospital records are excluded from version control.

---

## 🚀 Getting Started

### Prerequisites

Before running VITALIS, ensure that the following are installed:

| Requirement | Development Version |
|:---|:---|
| Java Development Kit | JDK 25 |
| JavaFX SDK | JavaFX 27 |
| Visual Studio Code | Recommended |
| Extension Pack for Java | Recommended |
| Git | Required for cloning |

Use a JDK compatible with the installed JavaFX SDK.

### Step 1 — Clone the Repository

```bash
git clone https://github.com/wajidullahsafi994-ai/-VITALIS.git VITALIS
cd VITALIS
```

### Step 2 — Configure JavaFX

Download and extract a compatible JavaFX SDK.

For example:

```text
D:\javafx-sdk-27.0.1.1\
```

Set the JavaFX library path according to your installation.

### Step 3 — Compile the Application

Open PowerShell in the project directory.

Ensure that `java` and `javac` point to JDK 25.

```powershell
java -version
javac -version
```

Set the JavaFX SDK path:

```powershell
$fx = "D:\javafx-sdk-27.0.1.1\lib"
```

Compile the Java source files:

```powershell
$sources = Get-ChildItem -Path src -Recurse -Filter *.java |
    ForEach-Object { $_.FullName }

javac --module-path "$fx" --add-modules javafx.controls -d bin $sources
```

Copy the CSS resources:

```powershell
Copy-Item -Path resources\css -Destination bin -Recurse -Force
```

### Step 4 — Launch VITALIS

```powershell
java --module-path "$fx" --add-modules javafx.controls --enable-native-access=javafx.graphics -cp bin app.Main
```

The application will open the hospital dashboard and load any available local records.

---

## 🧪 Testing & Quality Assurance

VITALIS includes a dedicated core testing class:

```text
src/tests/HospitalTest.java
```

<div align="center">

<img src="https://img.shields.io/badge/Total%20Tests-52-0D9488?style=for-the-badge"/>
<img src="https://img.shields.io/badge/Passed-52-22C55E?style=for-the-badge"/>
<img src="https://img.shields.io/badge/Failed-0-EF4444?style=for-the-badge"/>

</div>

### Core Test Results

| Test Category | Tests Passed |
|:---|:---:|
| Patient Management | 9/9 |
| Runtime Polymorphism | 6/6 |
| Doctor Management | 6/6 |
| Ward Management | 5/5 |
| Patient Admission | 8/8 |
| Capacity Enforcement | 5/5 |
| Hospital Reports | 7/7 |
| File Handling | 6/6 |
| **Total** | **52/52** |

### Core Test Success Rate

```text
██████████████████████████████ 100%
```

### Run Core Tests

After compiling the application:

```powershell
New-Item -ItemType Directory -Force bin\test-run
Push-Location bin\test-run
java -cp .. tests.HospitalTest
Pop-Location
```

The isolated test directory prevents test-generated records from interfering with normal application data.

> The 52 passed tests cover core application logic. Full GUI integration, visual verification and additional error-recovery testing are separate ongoing activities.

---

## 📋 Development Roadmap

| Development Milestone | Status |
|:---|:---:|
| Project Planning | ✅ Completed |
| Package Architecture | ✅ Completed |
| GitHub Integration | ✅ Completed |
| OOP Domain Models | ✅ Completed |
| Interfaces and Generics | ✅ Completed |
| Hospital Business Logic | ✅ Completed |
| File Persistence | ✅ Completed |
| Core Unit-Style Testing | ✅ 52/52 Passed |
| JavaFX GUI Implementation | ✅ Code Completed |
| Application Integration | 🧪 Verification Pending |
| Complete GUI Testing | 🧪 In Progress |
| UI Refinement | ⏳ Planned |
| Complete UML Documentation | ⏳ Planned |
| Final Project Report | ⏳ Planned |
| Final Demonstration | ⏳ Planned |

---

## 🔮 Future Enhancements

Potential improvements beyond the current academic project scope:

- Role-based authentication
- Administrator and receptionist accounts
- Appointment scheduling
- Medical billing
- Prescription management
- Database integration
- Encrypted patient records
- PDF report generation
- Historical analytics
- Automated data backups
- Multi-hospital management

These enhancements are not part of the current implementation.

---

## 🎓 Academic Information

<div align="center">

| Information | Details |
|:---|:---|
| **Project Name** | VITALIS |
| **Project Type** | Hospital Management System |
| **Course** | Object-Oriented Programming Lab |
| **Program** | Bachelor of Computer Science |
| **Semester** | Third Semester |
| **Institution** | COMSATS University Islamabad |
| **Project Category** | Final Semester Project |
| **Programming Language** | Java |
| **GUI Framework** | JavaFX |
| **Development Year** | 2026 |

</div>

---

## 👨‍💻 Meet the Developer

<div align="center">

<img src="https://github.com/wajidullahsafi994-ai.png?size=200" width="150" alt="Wajidullah Safi"/>

<h2>Wajidullah Safi</h2>

<code>FA25-BCS-120</code>

<br/><br/>

**Computer Science Student**

**COMSATS University Islamabad**

*Passionate about software engineering, artificial intelligence, modern application development and solving real-world problems through technology.*

<br/>

<a href="https://github.com/wajidullahsafi994-ai">
<img src="https://img.shields.io/badge/GitHub-Wajidullah%20Safi-181717?style=for-the-badge&logo=github&logoColor=white"/>
</a>

<a href="https://github.com/wajidullahsafi994-ai/-VITALIS">
<img src="https://img.shields.io/badge/Repository-VITALIS-0D9488?style=for-the-badge&logo=github&logoColor=white"/>
</a>

</div>

---

## 💡 Project Philosophy

<div align="center">

> **Good software is not just about writing code.**
>
> **It is about designing meaningful solutions to real-world problems.**

VITALIS represents the practical application of object-oriented thinking, structured programming and modern interface design.

Every class has a purpose.  
Every relationship has meaning.  
Every feature contributes to a connected system.

</div>

---

## ⚠️ Disclaimer

VITALIS is an educational software project developed to demonstrate Object-Oriented Programming and JavaFX application development.

It is not intended for clinical use, medical decision-making or the storage of real patient information.

---

## ⭐ Support the Project

<div align="center">

If you appreciate the project, consider giving the repository a star.

<img src="https://img.shields.io/github/stars/wajidullahsafi994-ai/-VITALIS?style=for-the-badge&logo=github&color=0D9488"/>
<img src="https://img.shields.io/github/forks/wajidullahsafi994-ai/-VITALIS?style=for-the-badge&logo=github&color=6366F1"/>
<img src="https://img.shields.io/github/last-commit/wajidullahsafi994-ai/-VITALIS?style=for-the-badge&color=0D9488"/>

<br/><br/>

<img src="https://readme-typing-svg.demolab.com?font=Fira+Code&size=20&pause=1000&color=0D9488&center=true&vCenter=true&width=750&lines=ENGINEERED+WITH+PURPOSE.;DESIGNED+WITH+PRECISION.;BUILT+FOR+SMARTER+HEALTHCARE+MANAGEMENT." alt="Closing Message"/>

<br/>

**VITALIS**

*Smarter Management. Better Care.*

<br/>

<sub>Designed and developed by Wajidullah Safi | COMSATS University Islamabad</sub>

<br/>

<sub>Built with ☕ Java, 💚 JavaFX and a passion for innovation.</sub>

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:0B1120,50:0D9488,100:2DD4BF&height=140&section=footer" width="100%"/>

</div>
