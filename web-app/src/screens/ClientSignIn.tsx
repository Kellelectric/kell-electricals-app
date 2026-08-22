import { useState } from "react";
import { useNavigate } from "react-router-dom";
import { Button, Eyebrow, Screen, TextField } from "../components/Kell";

const IS_PASSWORD_LOGIN = false;

export default function ClientSignIn() {
  const navigate = useNavigate();
  const [phone, setPhone] = useState("");
  const [password, setPassword] = useState("");

  return (
    <Screen>
      <Eyebrow>Client</Eyebrow>
      <h2 style={{ fontWeight: 400, margin: "0 0 8px" }}>Sign in</h2>
      <p className="kell-muted-65" style={{ fontSize: 13, margin: "0 0 30px" }}>
        Use the phone number on your account.
      </p>

      <TextField
        label="Phone number"
        type="tel"
        placeholder="+234 8XX XXX XXXX"
        value={phone}
        onChange={(e) => setPhone(e.target.value)}
        wrapperStyle={{ marginBottom: 16 }}
      />

      {IS_PASSWORD_LOGIN ? (
        <TextField
          label="Password"
          type="password"
          placeholder="••••••••"
          value={password}
          onChange={(e) => setPassword(e.target.value)}
          wrapperStyle={{ marginBottom: 20 }}
        />
      ) : (
        <p className="kell-muted-60" style={{ fontSize: 12, margin: "0 0 20px" }}>
          We'll text a one-time code to this number.
        </p>
      )}

      <Button block onClick={() => navigate("/verify-otp")}>
        {IS_PASSWORD_LOGIN ? "Sign in" : "Send code"}
      </Button>

      <div style={{ textAlign: "center", marginTop: 20, fontSize: 13 }} className="kell-muted-85">
        New to Kell Electricals?{" "}
        <a href="#" onClick={(e) => { e.preventDefault(); navigate("/create-account"); }}>
          Create an account
        </a>
      </div>

      <hr className="hr" />
      <p style={{ textAlign: "center", fontSize: 12 }} className="kell-muted-50">
        Need help? Call <a href="tel:+2348140205895">+234 814 020 5895</a>
      </p>
    </Screen>
  );
}
