# Student Management System

A simple HTML/CSS/JavaScript student CRUD website made for Selenium WebDriver practice.

## Run
1. Extract the ZIP file.
2. Open `index.html` in Chrome or Firefox.
3. No server, framework, database, or installation is required.

## Features
- View seeded student records
- Add a student
- Edit a student
- Delete a student
- Search by name, email, course, or status
- Required-field, email, age, and duplicate-email validation
- Summary counts for total, active, and inactive students
- Browser `localStorage` persistence

## Selenium-friendly selectors
Stable IDs and `data-testid` attributes are provided. Examples:
- `id=studentName` or `data-testid=student-name`
- `id=studentEmail` or `data-testid=student-email`
- `id=studentCourse` or `data-testid=student-course`
- `id=studentAge` or `data-testid=student-age`
- `id=studentStatus` or `data-testid=student-status`
- `id=submitButton` or `data-testid=save-student`
- `id=searchInput` or `data-testid=search-students`
- `id=studentTableBody` or `data-testid=student-table-body`
- `data-testid=total-students`
- `data-testid=active-students`
- `data-testid=inactive-students`
- `data-testid=form-message`

Each table row has `data-student-id="<id>"`. Row action buttons have `data-action="edit"` / `data-action="delete"` and `data-id="<id>"`.

## Testing notes
- Three sample students are loaded on first use.
- Records persist in localStorage. To start each test with the original sample data, clear the site's localStorage before the test (or use a fresh browser profile).
- The app uses browser storage only; it does not have a backend or user login.
