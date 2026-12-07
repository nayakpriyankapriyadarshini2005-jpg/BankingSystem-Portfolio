
import { useEffect, useState, useRef } from "react";
import { useNavigate } from "react-router-dom";

function Dashboard() {
  const navigate = useNavigate();
  const accountNumber = localStorage.getItem("accountNumber");

  const [account, setAccount] = useState(null);
  const [message, setMessage] = useState("");
  const [depositAmount, setDepositAmount] = useState("");
  const [withdrawAmount, setWithdrawAmount] = useState("");
  const [receiverAccount, setReceiverAccount] = useState("");
  const [transferAmount, setTransferAmount] = useState("");
  const [transactions, setTransactions] = useState([]);

  // ---------------- SECTION REFERENCES ----------------

  const accountRef = useRef(null);
  const depositRef = useRef(null);
  const withdrawRef = useRef(null);
  const transferRef = useRef(null);
  const transactionRef = useRef(null);

  // ---------------- SCROLL FUNCTION ----------------

  const scrollToSection = (sectionRef) => {
    sectionRef.current?.scrollIntoView({
      behavior: "smooth",
      block: "start",
    });
  };

  // ---------------- FETCH ACCOUNT ----------------

  const fetchAccount = async () => {
    try {
      const response = await fetch(
        `http://localhost:8080/accounts/${accountNumber}`
      );

      const data = await response.json();

      if (response.ok) {
        setAccount(Array.isArray(data) ? data[0] : data);
      } else {
        setMessage("Account details not found.");
      }
    } catch {
      setMessage("Unable to connect to the server.");
    }
  };

  useEffect(() => {
    if (!accountNumber) {
      navigate("/login");
      return;
    }

    const loadAccount = async () => {
      await fetchAccount();
    };

    loadAccount();
  }, [accountNumber, navigate]);

  // ---------------- DEPOSIT ----------------

  const handleDeposit = async () => {
    if (!depositAmount || Number(depositAmount) <= 0) {
      setMessage("Enter a valid deposit amount.");
      return;
    }

    try {
      const response = await fetch(
        `http://localhost:8080/accounts/${accountNumber}/deposit`,
        {
          method: "POST",
          headers: {
            "Content-Type": "application/json",
          },
          body: JSON.stringify({
            amount: Number(depositAmount),
          }),
        }
      );

      const data = await response.text();
      setMessage(data);

      if (response.ok) {
        setDepositAmount("");
        await fetchAccount();
      }
    } catch {
      setMessage("Unable to connect to the server.");
    }
  };

  // ---------------- WITHDRAW ----------------

  const handleWithdraw = async () => {
    if (!withdrawAmount || Number(withdrawAmount) <= 0) {
      setMessage("Enter a valid withdrawal amount.");
      return;
    }

    try {
      const response = await fetch(
        `http://localhost:8080/accounts/${accountNumber}/withdraw`,
        {
          method: "POST",
          headers: {
            "Content-Type": "application/json",
          },
          body: JSON.stringify({
            amount: Number(withdrawAmount),
          }),
        }
      );

      const data = await response.text();
      setMessage(data);

      if (response.ok) {
        setWithdrawAmount("");
        await fetchAccount();
      }
    } catch {
      setMessage("Unable to connect to the server.");
    }
  };

  // ---------------- TRANSFER ----------------

  const handleTransfer = async (e) => {
    e.preventDefault();

    if (!receiverAccount || !transferAmount) {
      setMessage("Please enter receiver account number and amount.");
      return;
    }

    try {
      const response = await fetch("http://localhost:8080/transfer", {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify({
          senderAccountNumber: Number(accountNumber),
          receiverAccountNumber: Number(receiverAccount),
          amount: Number(transferAmount),
        }),
      });

      const data = await response.text();
      setMessage(data);

      if (response.ok) {
        setReceiverAccount("");
        setTransferAmount("");
        await fetchAccount();
      }
    } catch {
      setMessage("Unable to connect to the server.");
    }
  };

  // ---------------- TRANSACTION HISTORY ----------------

  const fetchTransactions = async () => {
    try {
      const response = await fetch(
        `http://localhost:8080/accounts/${accountNumber}/transactions`
      );

      if (!response.ok) {
        setMessage("Unable to fetch transaction history.");
        return;
      }

      const data = await response.json();
      setTransactions(data);
      setMessage("");
    } catch {
      setMessage("Unable to connect to the server.");
    }
  };

  // ---------------- DELETE ACCOUNT ----------------

  const handleDeleteAccount = async () => {
    const confirmDelete = window.confirm(
      "Are you sure you want to delete your account?"
    );

    if (!confirmDelete) {
      return;
    }

    try {
      const response = await fetch(
        `http://localhost:8080/accounts/${accountNumber}`,
        {
          method: "DELETE",
        }
      );

      const data = await response.text();
      setMessage(data);

      if (response.ok && data === "Account deleted successfully!") {
        localStorage.removeItem("accountNumber");
        navigate("/");
      }
    } catch {
      setMessage("Unable to connect to the server.");
    }
  };

  // ---------------- LOGOUT ----------------

  const handleLogout = () => {
    localStorage.removeItem("accountNumber");
    navigate("/");
  };

  // ---------------- JSX ----------------

  return (
    <div className="dashboard">

      <h1>Banking Dashboard</h1>

      {/* ACCOUNT DETAILS */}

      {account && (
        <div className="account-card" ref={accountRef}>
          <h2>Account Details</h2>

          <p>
            <strong>Account Number:</strong> {account.account_number}
          </p>

          <p>
            <strong>Account Holder:</strong> {account.account_holder_name}
          </p>

          <h2>Balance: ₹{account.balance}</h2>
        </div>
      )}

      {/* MESSAGE */}

      {message && <p>{message}</p>}

      {/* DEPOSIT */}

      <div className="deposit-section" ref={depositRef}>
        <h2>Deposit Money</h2>

        <input
          type="number"
          placeholder="Enter amount"
          value={depositAmount}
          onChange={(e) => setDepositAmount(e.target.value)}
        />

        <button onClick={handleDeposit}>Deposit Money</button>
      </div>

      {/* WITHDRAW */}

      <div className="withdraw-section" ref={withdrawRef}>
        <h2>Withdraw Money</h2>

        <input
          type="number"
          placeholder="Enter amount"
          value={withdrawAmount}
          onChange={(e) => setWithdrawAmount(e.target.value)}
        />

        <button onClick={handleWithdraw}>Withdraw Money</button>
      </div>

      {/* TRANSFER */}

      <div className="transfer-section" ref={transferRef}>
        <h2>Transfer Money</h2>

        <input
          type="number"
          placeholder="Receiver Account Number"
          value={receiverAccount}
          onChange={(e) => setReceiverAccount(e.target.value)}
        />

        <input
          type="number"
          placeholder="Enter Transfer Amount"
          value={transferAmount}
          onChange={(e) => setTransferAmount(e.target.value)}
        />

        <button onClick={handleTransfer}>Transfer Money</button>
      </div>

      {/* TRANSACTION HISTORY */}

      <div className="transaction-section" ref={transactionRef}>
        <h2>Transaction History</h2>

        <button onClick={fetchTransactions}>
          View Transactions
        </button>

        {transactions.length > 0 ? (
          <table>
            <thead>
              <tr>
                <th>ID</th>
                <th>Type</th>
                <th>Amount</th>
                <th>Description</th>
                <th>Date</th>
              </tr>
            </thead>

            <tbody>
              {transactions.map((transaction) => (
                <tr key={transaction.id}>
                  <td>{transaction.id}</td>
                  <td>{transaction.transaction_type}</td>
                  <td>₹{transaction.amount}</td>
                  <td>{transaction.description}</td>
                  <td>{transaction.transaction_date}</td>
                </tr>
              ))}
            </tbody>
          </table>
        ) : (
          <p>No transactions to display.</p>
        )}
      </div>

      {/* DASHBOARD BUTTONS */}

      <div className="dashboard-container">

        <button onClick={() => scrollToSection(accountRef)}>
          Account Details
        </button>

        <button onClick={() => scrollToSection(accountRef)}>
          Balance
        </button>

        <button onClick={() => scrollToSection(depositRef)}>
          Deposit
        </button>

        <button onClick={() => scrollToSection(withdrawRef)}>
          Withdraw
        </button>

        <button onClick={() => scrollToSection(transferRef)}>
          Transfer
        </button>

        <button onClick={() => scrollToSection(transactionRef)}>
          Transaction History
        </button>

        <button onClick={handleDeleteAccount}>
          Delete Account
        </button>

        <button onClick={handleLogout}>
          Logout
        </button>

      </div>
    </div>
  );
}

export default Dashboard;
