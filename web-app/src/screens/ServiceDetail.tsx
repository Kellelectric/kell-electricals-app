import { useNavigate } from "react-router-dom";
import { Button, Eyebrow, Screen } from "../components/Kell";

const scope = [
  "Load analysis and consumption audit",
  "System sizing (panels, battery bank, inverter capacity)",
  "Hybrid inverter and battery installation",
  "Grid/solar/generator integration",
  "Commissioning and performance testing",
];

export default function ServiceDetail() {
  const navigate = useNavigate();

  return (
    <Screen scrollable>
      <Eyebrow>Energy &amp; Solar</Eyebrow>
      <h2 style={{ margin: "0 0 10px", fontWeight: 400 }}>Solar &amp; Inverter Systems</h2>
      <p className="kell-muted-70" style={{ fontSize: 13, margin: "0 0 22px" }}>
        Load-analyzed solar and hybrid inverter systems sized for Nigeria's grid reality, not a generic
        panel count.
      </p>

      <h6 style={{ margin: "0 0 10px" }}>Scope</h6>
      <ul style={{ margin: "0 0 26px", paddingLeft: 18, fontSize: 13, opacity: 0.75, lineHeight: 1.7 }}>
        {scope.map((item) => (
          <li key={item}>{item}</li>
        ))}
      </ul>

      <Button block onClick={() => navigate("/schedule")}>
        Book this service
      </Button>
    </Screen>
  );
}
