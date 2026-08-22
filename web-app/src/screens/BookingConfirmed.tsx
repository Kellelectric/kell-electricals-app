import { useNavigate } from "react-router-dom";
import { Avatar, Button, Card, CardKicker, Screen } from "../components/Kell";

export default function BookingConfirmed() {
  const navigate = useNavigate();

  return (
    <Screen centered>
      <div
        style={{
          width: 56,
          height: 56,
          borderRadius: "50%",
          border: "1px solid var(--color-accent)",
          display: "flex",
          alignItems: "center",
          justifyContent: "center",
          margin: "40px 0 22px",
          color: "var(--color-accent)",
          fontFamily: "var(--font-heading)",
          fontSize: 26,
        }}
      >
        ✓
      </div>
      <h2 style={{ margin: "0 0 8px", fontWeight: 400 }}>Booking confirmed</h2>
      <p className="kell-muted-65" style={{ fontSize: 13, margin: "0 0 28px" }}>
        Solar &amp; Inverter Systems · Thu 27, 11:00–13:00
      </p>

      <Card style={{ width: "100%", textAlign: "left", marginBottom: 26 }}>
        <CardKicker>Your technician</CardKicker>
        <div style={{ display: "flex", alignItems: "center", gap: 12, marginTop: 4 }}>
          <Avatar size={44} />
          <div>
            <p className="card-title" style={{ fontSize: 15, margin: 0, fontWeight: 400 }}>
              Chinedu Okafor
            </p>
            <p className="kell-muted-60" style={{ fontSize: 12, margin: "2px 0 0" }}>
              Solar &amp; Power Systems · 6 yrs
            </p>
          </div>
        </div>
      </Card>

      <Button block onClick={() => navigate("/home")}>
        View booking
      </Button>
      <Button variant="ghost" onClick={() => navigate("/home")} style={{ marginTop: 8 }}>
        Back to home
      </Button>
    </Screen>
  );
}
