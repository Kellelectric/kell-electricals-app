import { useNavigate } from "react-router-dom";
import { Eyebrow, RoleCard, Screen } from "../components/Kell";

const SHOW_TECHNICIAN_ENTRY = true;

export default function RoleSelect() {
  const navigate = useNavigate();
  return (
    <Screen>
      <Eyebrow>Kell Electricals</Eyebrow>
      <h2 style={{ fontWeight: 400, margin: "0 0 8px" }}>Continue as</h2>
      <p className="kell-muted-65" style={{ fontSize: 13, margin: "0 0 30px" }}>
        Tell us which side of the job you're on.
      </p>

      <div className="kell-stack" style={{ gap: 14 }}>
        <RoleCard
          initial="C"
          title="Client"
          subtitle="Book a service and track your technician"
          onClick={() => navigate("/client-sign-in")}
        />
        {SHOW_TECHNICIAN_ENTRY && (
          <RoleCard
            initial="T"
            title="Field Technician"
            subtitle="View and manage your assigned jobs"
            onClick={() => navigate("/technician-sign-in")}
          />
        )}
      </div>

      <div className="kell-spacer" />

      <div style={{ paddingTop: 26, textAlign: "center" }}>
        <p className="kell-muted-55" style={{ fontSize: 12, margin: "0 0 4px" }}>
          4.8★ from 187 Google reviews
        </p>
        <span className="kell-muted-40" style={{ fontSize: 11 }}>
          RC 1852579 · Abuja, Nigeria
        </span>
      </div>
    </Screen>
  );
}
