import { useState } from "react";
import { useNavigate } from "react-router-dom";
import { Button, Eyebrow, Screen, Tag, TextField } from "../components/Kell";

export default function TechnicianSignIn() {
  const navigate = useNavigate();
  const [staffId, setStaffId] = useState("");
  const [pin, setPin] = useState("");

  return (
    <Screen>
      <Eyebrow>Field Technician</Eyebrow>
      <h2 style={{ fontWeight: 400, margin: "0 0 8px" }}>Staff sign in</h2>
      <p className="kell-muted-65" style={{ fontSize: 13, margin: "0 0 30px" }}>
        Use your staff ID and PIN issued by Kell Electricals.
      </p>

      <TextField
        label="Staff ID"
        placeholder="e.g. KE-1042"
        value={staffId}
        onChange={(e) => setStaffId(e.target.value)}
        wrapperStyle={{ marginBottom: 16 }}
      />
      <TextField
        label="PIN"
        type="password"
        placeholder="••••"
        value={pin}
        onChange={(e) => setPin(e.target.value)}
        wrapperStyle={{ marginBottom: 26 }}
      />

      <Button block onClick={() => navigate("/job-queue")}>
        Sign in
      </Button>

      <div className="kell-spacer" />

      <div style={{ paddingTop: 26, textAlign: "center" }}>
        <Tag>Internal use only</Tag>
      </div>
    </Screen>
  );
}
