import { useState } from "react";

function CreateAccount() {

  const [accountNumber, setAccountNumber] = useState("");
  const [accountHolderName, setAccountHolderName] = useState("");
  const [pin, setPin] = useState("");
  const [balance, setBalance] = useState("");
  const [message, setMessage] = useState("");

  const handleCreateAccount = async (e) => {
    e.preventDefault();
   if (!/^\d{1,8}$/.test(pin)) {
  setMessage("PIN must contain 1 to 8 digits.");
  return;
}

    try {

      const response = await fetch(
        "http://localhost:8080/accounts",
        {
          method: "POST",
          headers: {
            "Content-Type": "application/json"
          },
          body: JSON.stringify({
            accountNumber: Number(accountNumber),
            accountHolderName: accountHolderName,
            pin: Number(pin),
            balance: Number(balance)
          })
        }
      );

      const data = await response.text();

      setMessage(data);

    } catch {

      setMessage(
        "Unable to connect to the server."
      );

    }
  };

  return (
    <div className="form-page">

      <h1>Create Account</h1>

      <form onSubmit={handleCreateAccount}>

        <input
          type="number"
          placeholder="Account Number"
          value={accountNumber}
          onChange={(e) =>
            setAccountNumber(e.target.value)
          }
        />

        <input
          type="text"
          placeholder="Account Holder Name"
          value={accountHolderName}
          onChange={(e) =>
            setAccountHolderName(e.target.value)
          }
        />

        <input
  type="password"
  placeholder="Enter PIN (1-8 digits)"
  value={pin}
  maxLength={8}
  inputMode="numeric"
  onChange={(e) => {
    if (/^\d*$/.test(e.target.value)) {
      setPin(e.target.value);
    }
  }}
/>

        <input
          type="number"
          placeholder="Initial Balance"
          value={balance}
          onChange={(e) =>
            setBalance(e.target.value)
          }
        />

        <button type="submit">
          Create Account
        </button>

      </form>

      {message && (
        <p>{message}</p>
      )}

    </div>
  );
}

export default CreateAccount;