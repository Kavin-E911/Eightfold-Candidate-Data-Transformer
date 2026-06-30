# 🚀 Eightfold Candidate Data Transformer

A simple Java-based Candidate Data Transformer that combines information from multiple sources into a single, standardized candidate profile.

This project was developed as part of the **Eightfold AI Internship Assignment**.

---

# 📌 Project Overview

Recruiter information is often available in different formats.

For this assignment, each candidate has information stored in two different sources:

- **Structured Source** → Recruiter CSV
- **Unstructured Source** → Resume TXT

The application reads both sources, merges the information, normalizes the data, calculates confidence, records provenance, and finally generates clean JSON output.

---

# 🎯 Objective

The objective of this project is to demonstrate a simple data transformation pipeline that can:

- Read candidate information from multiple sources
- Merge the information into one profile
- Normalize important fields
- Remove duplicate skills
- Calculate confidence score
- Track data provenance
- Generate schema-valid JSON output
- Allow users to customize the output using a CLI

---

# 🛠 Tech Stack

| Technology | Purpose |
|------------|---------|
| Java 21 | Core Programming Language |
| Spring Boot | Project Structure |
| Maven | Dependency Management & Build Tool |
| Jackson | JSON Generation |
| VS Code | Development Environment |

---

# 📂 Project Structure

```
Eightfold-Candidate-Transformer
│
├── config/
│
├── input/
│   ├── candidate1/
│   │     ├── recruiter.csv
│   │     └── resume.txt
│   │
│   ├── candidate2/
│   │     ├── recruiter.csv
│   │     └── resume.txt
│   │
│   └── candidate3/
│         ├── recruiter.csv
│         └── resume.txt
│
├── output/
│     candidate1_default.json
│     candidate1_custom.json
│     candidate2_default.json
│     candidate2_custom.json
│     candidate3_default.json
│     candidate3_custom.json
│
├── src/
│   └── main/
│       ├── java/
│       │
│       ├── cli/
│       ├── model/
│       ├── parser/
│       ├── service/
│       └── util/
│
├── resources/
│
├── pom.xml
│
└── README.md
```

---

# 📁 Folder Explanation

## input/

Contains the sample candidate data.

Each candidate contains:

- recruiter.csv (Structured Data)
- resume.txt (Unstructured Data)

---

## parser/

Responsible for reading input files.

### CsvParser

Reads recruiter.csv and converts it into a Candidate object.

### TextParser

Reads resume.txt and extracts:

- Skills
- Education
- Experience

---

## model/

Contains all project models.

- Candidate
- Skill
- Education
- Experience
- Provenance

These classes represent the canonical candidate profile.

---

## service/

Contains the business logic.

### MergeService

Combines CSV and TXT information into one candidate.

### NormalizationService

Standardizes:

- Email
- Phone Number
- Skills

### ConfidenceService

Calculates confidence score for the merged profile.

### ProvenanceService

Tracks the source of every field.

Example:

```
Email → CSV

Skills → TXT
```

### OutputService

Creates JSON output files.

---

## cli/

Contains the Command Line Interface.

This class controls the complete application workflow.

---

## output/

Stores generated JSON files.

Two outputs are created.

Default Output

Contains all fields.

Custom Output

Contains only the fields selected by the user.

---

# ⚙ Application Workflow

```
User

↓

Select Candidate

↓

Read recruiter.csv

↓

Read resume.txt

↓

CSV Parser

↓

TXT Parser

↓

Merge Data

↓

Normalize Data

↓

Calculate Confidence

↓

Track Provenance

↓

Generate Default JSON

↓

Generate Custom JSON

↓

Save Output
```

---

# ✨ Features

✔ Read structured CSV files

✔ Read unstructured resume text files

✔ Merge candidate information

✔ Normalize email addresses

✔ Normalize phone numbers

✔ Normalize skills

✔ Remove duplicate skills

✔ Calculate confidence score

✔ Track provenance

✔ Generate JSON output

✔ Support custom output fields

✔ Handle missing values

---

# 📥 Sample Input

### recruiter.csv

```csv
CandidateId,FullName,Email,Phone,Location,CurrentCompany,JobTitle
C001,Kavin E,EKAVIN65@GMAIL.COM,9750010881,Tirupur,Prodigy Infotech,Web Developer Intern
```

### resume.txt

```
Skills:
Java, Python, React.js, SQL

Education:
KPR Institute of Engineering and Technology,
Bachelor of Engineering in Computer Science and Engineering,
2027

Experience:
Prodigy Infotech,
Web Developer Intern,
Jan 2025,
Feb 2025
```

---

# 📤 Sample Output

```json
{
  "candidateId": "C001",
  "name": "Kavin E",
  "email": "ekavin65@gmail.com",
  "phone": "+919750010881",
  "skills": [
    {
      "name": "Java"
    },
    {
      "name": "Python"
    }
  ],
  "confidence": 0.95
}
```

---

# ▶ How to Run

## Clone Repository

```bash
git clone <repository-url>
```

---

## Move to Project Folder

```bash
cd Eightfold-Candidate-Transformer
```

---

## Build Project

```bash
mvn clean install
```

---

## Run Application

```bash
mvn spring-boot:run
```

---

# 🖥 CLI Example

```
====================================

Candidate Data Transformer

====================================

Select Candidate

1 Candidate 1

2 Candidate 2

3 Candidate 3

Select required fields

1 Name

2 Email

3 Phone

4 Skills

5 Education

6 Experience

Include Confidence?

Y/N

Missing Values

1 Null

2 Omit
```

---

# 📌 Assumptions

- One recruiter CSV per candidate
- One resume TXT per candidate
- CSV contains structured recruiter information
- Resume contains candidate details in a readable format
- Skills are comma-separated
- Phone numbers are normalized to +91 format
- Email addresses are converted to lowercase

---

# 🚀 Future Improvements

- PDF Resume Parsing
- OCR Support
- Database Integration
- REST API
- Web Interface
- AI-based Resume Parsing
- Skill Matching
- Candidate Ranking

---

# 👨‍💻 Author

**Kavin E**

Developed as part of the **Eightfold AI Internship Assignment**.

---

# 📄 License

This project is intended for educational and internship evaluation purposes.