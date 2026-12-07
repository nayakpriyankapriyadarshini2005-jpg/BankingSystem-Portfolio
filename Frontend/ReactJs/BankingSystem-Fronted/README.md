<!-- # React + Vite

This template provides a minimal setup to get React working in Vite with HMR and some ESLint rules.

Currently, two official plugins are available:

- [@vitejs/plugin-react](https://github.com/vitejs/vite-plugin-react/blob/main/packages/plugin-react) uses [Oxc](https://oxc.rs)
- [@vitejs/plugin-react-swc](https://github.com/vitejs/vite-plugin-react/blob/main/packages/plugin-react-swc) uses [SWC](https://swc.rs/)

## React Compiler

The React Compiler is not enabled on this template because of its impact on dev & build performances. To add it, see [this documentation](https://react.dev/learn/react-compiler/installation).

## Expanding the ESLint configuration

If you are developing a production application, we recommend using TypeScript with type-aware lint rules enabled. Check out the [TS template](https://github.com/vitejs/vite/tree/main/packages/create-vite/template-react-ts) for information on how to integrate TypeScript and [`typescript-eslint`](https://typescript-eslint.io) in your project. -->


# Banking System Management

A full-stack Banking System Management application developed using React.js, Java Spring Boot, and MySQL. It allows users to create accounts, log in, manage account balances, transfer money, and view transaction history.

## Technologies Used

- **Frontend:** React.js, JavaScript, HTML, CSS
- **Backend:** Java, Spring Boot
- **Database:** MySQL
- **API Communication:** REST APIs
- **Development Tools:** VS Code, MySQL Workbench

## Features

- Create a new bank account
- Login with account number and PIN
- View account details and balance
- Deposit money
- Withdraw money
- Transfer money between accounts
- View transaction history
- Delete an account
- Logout functionality
- Responsive dashboard design
- Login protection after repeated failed attempts

## Project Structure

### Frontend — React.js

```text
BankingSystem-Fronted/
├── public/
├── src/
│   ├── assets/
│   ├── pages/
│   │   ├── CreateAccount.jsx
│   │   ├── Dashboard.jsx
│   │   └── Login.jsx
│   ├── App.css
│   ├── App.jsx
│   ├── index.css
│   └── main.jsx
├── package.json
├── README.md
└── vite.config.js
```

### Backend — Spring Boot

```text
banking-system/
├── src/
│   ├── main/
│   │   ├── java/com/priyanka/bankingsystem/
│   │   │   ├── controller/
│   │   │   ├── dto/
│   │   │   ├── exception/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   └── BankingSystemApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── pom.xml
├── mvnw
└── mvnw.cmd
```
## How to Run the Project

### 1. Start MySQL
- Open MySQL.
- Create and configure the banking database.
- Update the database connection details in the Spring Boot `application.properties` file.

### 2. Run the Backend

Open the Spring Boot project in VS Code and run:

```bash
.\mvnw.cmd spring-boot:run
```

Backend URL: `http://localhost:8080`

### 3. Run the Frontend

Open the React project folder in the terminal:

```bash
npm install
npm run dev
```

Frontend URL: `http://localhost:5173`

## Important Note

This is an educational portfolio project. It is not intended for real banking transactions or production use.

## Future Enhancements

- Improve authentication and security
- Add account profile management
- Improve dashboard UI
- Add more transaction reports

## Developed By

Priyanka Priyadarshini Nayak

BSc ITM Graduate