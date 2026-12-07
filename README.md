# Banking System

A full-stack Banking System application developed using **Java, Spring Boot, MySQL, and React.js**. This project provides a simple and user-friendly interface for managing basic banking operations.

## Features

- Create a new bank account
- Login using account number and PIN
- View account details and balance
- Deposit money
- Withdraw money
- Transfer money between accounts
- View transaction history
- Delete a bank account
- Input validation and error handling

## Technologies Used

**Frontend**
- React.js
- JavaScript
- HTML5
- CSS3
- Vite

**Backend**
- Java
- Spring Boot
- JDBC Template
- Maven

**Database**
- MySQL

**Tools**
- Visual Studio Code
- Git and GitHub

## Project Structure

```text
BankingSystem/
│
├── Backend/
│   └── banking-system/
│       └── banking-system/
│           └── src/
│
├── Frontend/
│   └── ReactJs/
│       └── BankingSystem-Fronted/
│           └── src/
│
├── .gitignore
└── README.md
```

## Setup and Run

### 1. Clone the Repository

```bash
git clone https://github.com/nayakpriyankapriyadarshini2005-jpg/BankingSystem-Portfolio.git
```

### 2. Configure MySQL

- Create a MySQL database for the project.
- Configure the database URL, username, and password in the backend `application.properties` file.
- Use `application-example.properties` as a configuration reference.

### 3. Run the Backend

Open the Spring Boot project directory in the terminal:

```bash
.\mvnw.cmd spring-boot:run
```

The backend runs at:

`http://localhost:8080`

### 4. Run the Frontend

Open the React project directory in another terminal:

```bash
npm install
npm run dev
```

Open the local URL displayed by Vite, usually:

`http://localhost:5173`

## Learning Outcomes

Through this project, I gained practical experience in:

- Full-stack application development
- Connecting React with Spring Boot REST APIs
- Database connectivity using MySQL
- Implementing CRUD operations
- Handling API responses and errors
- Using Git and GitHub for version control

## Author

**Priyanka Priyadarshini Nayak**

GitHub: [nayakpriyankapriyadarshini2005-jpg](https://github.com/nayakpriyankapriyadarshini2005-jpg)
