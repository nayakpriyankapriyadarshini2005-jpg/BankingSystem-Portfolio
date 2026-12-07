import { useState } from "react";
import { useNavigate } from "react-router-dom";

function Login() {

  const navigate = useNavigate();
  const [accountNumber, setAccountNumber] = useState("");
  const [pin, setPin] = useState("");
  const [message, setMessage] = useState("");

  const handleLogin = async (e) => {
    e.preventDefault();
    if (!/^\d{1,8}$/.test(pin)) {
  setMessage("PIN must contain 1 to 8 digits.");
  return;
}

    try {

      const response = await fetch(
        "http://localhost:8080/login",
        {
          method: "POST",
          headers: {
            "Content-Type": "application/json"
          },
          body: JSON.stringify({
            accountNumber: Number(accountNumber),
            pin: Number(pin)
          })
        }
      );

      const data = await response.text();

if (response.ok && data === "Login successful!") {

  localStorage.setItem(
    "accountNumber",
    accountNumber
  );

  navigate("/dashboard");
  return;
}

// Display backend error messages
setMessage(data);

} catch {

  setMessage(
    "Unable to connect to the server."
  );

}
};

  return (
    <div className="form-page">

      <h1>Login</h1>

      <form onSubmit={handleLogin}>

        <input
          type="number"
          placeholder="Account Number"
          value={accountNumber}
          onChange={(e) =>
            setAccountNumber(e.target.value)
          }
        />

        <input
  type="password"
  placeholder="Enter 8-digit PIN"
  value={pin}
  maxLength={8}
  inputMode="numeric"
  onChange={(e) => {
    if (/^\d*$/.test(e.target.value)) {
      setPin(e.target.value);
    }
  }}
/>
        <button type="submit">
          Login
        </button>

      </form>

      {message && (
        <p>{message}</p>
      )}

    </div>
  );
}

export default Login;