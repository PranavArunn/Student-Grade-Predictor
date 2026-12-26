# Student Grade Predictor

Predicts a student’s grade (A, B, C, D or F) from study hours, attendance and class participation. A Weka J48 decision tree is trained in Java and served through a Spring Boot REST API.

## Project structure

```
student-grade-predictor/
├── grade-trainer/   # trains, evaluates and saves the model
├── grade-api/       # Spring Boot API that loads the saved model
└── README.md
```

## Tech stack

Java 17, Maven, Weka 3.8.7, Spring Boot

## Dataset

`student_performance.csv` has 1,000,000 rows. It is not included in this repository.

| Column | Used as |
|---|---|
| weekly_self_study_hours | input |
| attendance_percentage | input |
| class_participation | input |
| grade | value to predict |
| student_id | removed |
| total_score | removed, because the grade is derived from it |

## How to run

### 1. Train the model

1. Put `student_performance.csv` in `grade-trainer/`.
2. Run `org.example.Studentpredictor` with `grade-trainer/` as the working directory. Add the VM option `-Xmx2g` if you run out of memory.
3. Copy the generated `student-model.bin` to `grade-api/src/main/resources/`.

### 2. Start the API

```bash
cd grade-api
mvn spring-boot:run
```

### 3. Request a prediction

`POST http://localhost:8080/predict`

```json
{ "studyHours": 15, "attendance": 85, "participation": 6 }
```

Example response:

```json
{ "grade": "A" }
```

## Results

10-fold cross-validation on a random sample of 10,000 rows, using default J48 settings:

- Accuracy: **68.23%** (always guessing A scores about 54%)
- Recall: A 88%, B 47%, C 42%, D 44%, F 0%

## Limitations

- F grades are rare (57 in the sample), and the model did not identify any of them.
- Most errors are between neighbouring grades.

## Future improvements

- Handle the imbalance between grades
- Compare J48 with other classifiers
- Add Docker and a CI/CD pipeline

---

Made by Pranav Arun
