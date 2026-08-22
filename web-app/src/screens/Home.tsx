import { useNavigate } from "react-router-dom";
import { Avatar, Button, Card, CardKicker, Eyebrow, IconBadge, LinkButton, Screen, Tag } from "../components/Kell";

const services = [
  { code: "SI", name: "Solar & Inverter Systems", flagship: true },
  { code: "PW", name: "Panel Repair & Upgrades" },
  { code: "CC", name: "CCTV & Surveillance" },
];

export default function Home() {
  const navigate = useNavigate();

  return (
    <Screen scrollable>
      <div style={{ display: "flex", alignItems: "center", justifyContent: "space-between", marginBottom: 26 }}>
        <div>
          <Eyebrow style={{ marginBottom: 2 }}>Good afternoon</Eyebrow>
          <h3 style={{ margin: 0, fontWeight: 400 }}>Amaka</h3>
        </div>
        <Avatar size={38} />
      </div>

      <Card accent>
        <CardKicker>24/7 emergency</CardKicker>
        <p className="card-title" style={{ fontSize: 15, fontWeight: 400 }}>
          Sparking, burning smell, total outage?
        </p>
        <LinkButton href="tel:+2348140205895">Call +234 814 020 5895</LinkButton>
      </Card>

      <h5 style={{ margin: "26px 0 12px", fontWeight: 400 }}>Book a service</h5>
      <div className="kell-stack" style={{ gap: 10 }}>
        {services.map((service) => (
          <Card key={service.code} row onClick={() => navigate("/service-detail")}>
            <IconBadge size={34}>{service.code}</IconBadge>
            <span style={{ fontSize: 14, flex: 1 }}>{service.name}</span>
            {service.flagship && <Tag variant="accent">Flagship</Tag>}
          </Card>
        ))}
        <Button variant="ghost">See all 17 services →</Button>
      </div>

      <h5 style={{ margin: "26px 0 12px", fontWeight: 400 }}>Your bookings</h5>
      <Card row>
        <span style={{ fontSize: 13, flex: 1 }}>Panel inspection · Tomorrow, 10:00</span>
        <Tag>Confirmed</Tag>
      </Card>
    </Screen>
  );
}
