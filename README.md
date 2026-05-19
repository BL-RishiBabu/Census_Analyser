# 📊 Indian States Census Analyser Problem

![BridgeLabz](https://img.shields.io/badge/BridgeLabz-Employability_Delivered-blue?style=for-the-badge)

Welcome to the **Indian States Census Analyser** project. This repository focuses on parsing, validating, and analyzing Indian state census and state code data using robust Java principles.

## 🎯 Project Emphasis
This project places a strong emphasis on the following concepts and tools:
- **OpenCSV**: For efficient CSV file parsing.
- **JSON**: For data interchange and formatting.
- **Generics**: To create reusable and type-safe code.
- **Sort and Search**: Implementing algorithms for data manipulation.

---

## 📜 Development Rules & Hygiene
To maintain high code quality and streamline collaboration, please adhere to the following rules:

- ✅ **Main Branch**: Start with a welcome message in the `main` branch.
- ✅ **Branching Strategy**:
  - Every Use Case (UC) must be in its corresponding UC branch.
  - Every refactor must have its own dedicated branch.
- ✅ **Commits**: Every Test Case (TC) should have its own individual commit.
- ✅ **Coding Standards**:
  - Follow standard programming hygiene.
  - Maintain proper and consistent naming conventions.
  - Ensure consistent indentation.
  - Strictly follow the **DRY (Don't Repeat Yourself)** principle and continuously refactor code.
- ✅ **Workflow on UC Completion**:
  1. Merge Local Branch with Local Master.
  2. Push to Remote Branch.
  3. Merge Local Master with Local Branch.
  4. Push Local Master to Remote Master.

---

## 🚀 Use Cases and Test Cases

### 🧑‍💼 UC 1: Load Indian States Census Information
**Goal**: Ability for the analyser to load the Indian States Census Information from a CSV file.
- Create a `StateCensusAnalyser` class to load the State Census CSV Data.
- Create a `CSVStateCensus` class to model the CSV Data.
- Use `Iterator` to load the data.
- Check with `StateCensusAnalyser` to ensure the number of records matches.

#### Test Cases for UC 1
| Test Case | Description | Type | Expected Outcome |
| :---: | :--- | :---: | :--- |
| **TC 1.1** | Given the States Census CSV file, check to ensure the number of records matches. | 🟢 Happy | Records are successfully checked. |
| **TC 1.2** | Given the State Census CSV file, if incorrect, return a custom exception. | 🔴 Sad | Verifies if the exception is raised. |
| **TC 1.3** | Given the State Census CSV file, when correct but type is incorrect, return a custom exception. | 🔴 Sad | Verifies if the exception is raised for incorrect type. |
| **TC 1.4** | Given the State Census CSV file, when correct but delimiter is incorrect, return a custom exception. | 🔴 Sad | Verifies if the exception is raised for incorrect delimiter. |
| **TC 1.5** | Given the State Census CSV file, when correct but CSV header is incorrect, return a custom exception. | 🔴 Sad | Verifies if the exception is raised for incorrect header. |

---

### 🧑‍💼 UC 2: Load Indian States Code Information
**Goal**: Ability for the analyser to load the Indian States Code Information from a CSV file.
- Create a `CSVStates` class to load the CSV Data.
- Use `Iterator` to load the data.
- Check with `StateCensusAnalyser` to ensure the number of records matches.

#### Test Cases for UC 2
| Test Case | Description | Type | Expected Outcome |
| :---: | :--- | :---: | :--- |
| **Repeat TC** | Like UC 1, repeat all the 5 Test Cases for UC 2. | 🔄 All | Repeat all the Happy and Sad Test Cases for the State Code CSV. |

---

## 🙏 Thank You
*Developed as part of the BridgeLabz Fellowship Program.*