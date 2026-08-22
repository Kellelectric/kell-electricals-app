import { useNavigate } from "react-router-dom";
import { Button, Card, CardKicker, Eyebrow, Screen, Tag } from "../components/Kell";

export default function JobQueue() {
  const navigate = useNavigate();

  return (
    <Screen scrollable>
      <Eyebrow>Chinedu Okafor · Staff ID KE-1042</Eyebrow>
      <h2 style={{ margin: "0 0 22px", fontWeight: 400 }}>Today's jobs</h2>

      <div className="kell-stack" style={{ gap: 12 }}>
        <Card accent>
          <CardKicker>11:00 – 13:00 · New</CardKicker>
          <p className="card-title" style={{ fontSize: 15, fontWeight: 400 }}>
            Solar &amp; Inverter Systems
          </p>
          <p className="card-body">Amaka Obi · 741 Alexandria Crescent, Wuse 2</p>
          <div style={{ display: "flex", gap: 8, marginTop: 4 }}>
            <Button style={{ flex: 1 }}>Accept</Button>
            <Button variant="secondary" style={{ flex: 1 }} onClick={() => navigate("/job-detail")}>
              Details
            </Button>
          </div>
        </Card>
        <Card>
          <CardKicker>14:30 – 15:30</CardKicker>
          <p className="card-title" style={{ fontSize: 15, fontWeight: 400 }}>
            Fault Finding &amp; Diagnostics
          </p>
          <p className="card-body">Musa Bello · Gwarinpa</p>
          <Tag>Accepted</Tag>
        </Card>
        <Card>
          <CardKicker>Tomorrow, 09:00</CardKicker>
          <p className="card-title" style={{ fontSize: 15, fontWeight: 400 }}>
            Preventive Maintenance
          </p>
          <p className="card-body">Guzape Estate · Contract site</p>
          <Tag>Accepted</Tag>
        </Card>
      </div>
    </Screen>
  );
}
