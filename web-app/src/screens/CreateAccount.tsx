import { useState } from "react";
import { useNavigate } from "react-router-dom";
import { Button, Eyebrow, Screen, TextField } from "../components/Kell";

export default function CreateAccount() {
  const navigate = useNavigate();
  const [fullName, setFullName] = useState("");
  const [phone, setPhone] = useState("");
  const [email, setEmail] = useState("");
  const [address, setAddress] = useState("");

  return (
    <Screen scrollable>
      <Eyebrow>Client</Eyebrow>
      <h2 style={{ fontWeight: 400, margin: "0 0 8px" }}>Create your account</h2>
      <p className="kell-muted-65" style={{ fontSize: 13, margin: "0 0 26px" }}>
        A few details so we can match the right technician to your job.
      </p>

      <div className="kell-stack" style={{ gap: 14 }}>
        <TextField label="Full name" placeholder="e.g. Amaka Obi" value={fullName} onChange={(e) => setFullName(e.target.value)} />
        <TextField
          label="Phone number"
          type="tel"
          placeholder="+234 8XX XXX XXXX"
          value={phone}
          onChange={(e) => setPhone(e.target.value)}
        />
        <TextField
          label="Email (optional)"
          type="email"
          placeholder="you@email.com"
          value={email}
          onChange={(e) => setEmail(e.target.value)}
        />
        <TextField
          label="Service address"
          placeholder="Street, district, Abuja"
          value={address}
          onChange={(e) => setAddress(e.target.value)}
        />
      </div>

      <p className="kell-muted-50" style={{ fontSize: 11, margin: "20px 0 0" }}>
        By continuing you agree to Kell Electricals' service terms and privacy notice.
      </p>
      <Button block onClick={() => navigate("/verify-otp")}>
        Create account
      </Button>
    </Screen>
  );
}
