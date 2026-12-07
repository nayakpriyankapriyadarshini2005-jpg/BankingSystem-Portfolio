import { BrowserRouter, Routes, Route, Link } from "react-router-dom";
import "./App.css";

import Login from "./pages/Login";
import Dashboard from "./pages/Dashboard";
import CreateAccount from "./pages/CreateAccount";

function Home() {
  return (
    <>
      <main className="hero">

        <div className="hero-content">

          <h1>Welcome to Banking System</h1>

          <p>
            Manage your account, transfer money
            and view your transactions easily.
          </p>

          <div className="buttons">

            <Link to="/login">
              <button>Login</button>
            </Link>

            <Link to="/create-account">
              <button className="secondary">
                Create Account
              </button>
            </Link>

          </div>

        </div>

      </main>
    </>
  );
}

function App() {
  return (
    <BrowserRouter>

      <header className="navbar">

        <h2>Banking System</h2>

        <nav>
          <Link to="/">Home</Link>
          <Link to="/login">Login</Link>
          <Link to="/create-account">
            Create Account
          </Link>
        </nav>

      </header>

      <Routes>

        <Route path="/" element={<Home />} />
        <Route
  path="/dashboard"
  element={<Dashboard />}
/>

        <Route
          path="/login"
          element={<Login />}
        />

        <Route
          path="/create-account"
          element={<CreateAccount />}
        />

      </Routes>

    </BrowserRouter>
  );
}

export default App;