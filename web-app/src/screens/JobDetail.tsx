import { useNavigate } from "react-router-dom";
import { Button, Eyebrow, Note, Screen } from "../components/Kell";

export default function JobDetail() {
  const navigate = useNavigate();

  return (
    <Screen scrollable>
      <Eyebrow>New assignment</Eyebrow>
      <h2 style={{ margin: "0 0 6px", fontWeight: 400 }}>Solar &amp; Inverter Systems</h2>
      <p className="kell-muted-65" style={{ fontSize: 13, margin: "0 0 10px" }}>
        Thu 27 · 11:00–13:00
      </p>
      <Note style={{ marginBottom: 22, display: "block" }}>Logged by dispatch, 09:14</Note>

      <div className="kell-stack" style={{ gap: 14, marginBottom: 26 }}>
        <div>
          <Eyebrow style={{ marginBottom: 4 }}>Client</Eyebrow>
          <p style={{ margin: 0, fontSize: 14 }}>
            Amaka Obi · <a href="tel:+234">+234 803 ··· ····</a>
          </p>
        </div>
        <div>
          <Eyebrow style={{ marginBottom: 4 }}>Address</Eyebrow>
          <p style={{ margin: 0, fontSize: 14 }}>741 Alexandria Crescent, Wuse 2, Abuja</p>
        </div>
        <div>
          <Eyebrow style={{ marginBottom: 4 }}>Client notes</Eyebrow>
          <p style={{ margin: 0, fontSize: 14, opacity: 0.75 }}>Gate code is 4471. Park by the side entrance.</p>
        </div>
        <div>
          <Eyebrow style={{ marginBottom: 4 }}>Scope from office</Eyebrow>
          <p style={{ margin: 0, fontSize: 14, opacity: 0.75 }}>
            Load analysis + hybrid inverter sizing consult. Bring clamp meter and thermal camera.
          </p>
        </div>
      </div>

      <Button block onClick={() => navigate("/job-queue")}>
        Accept job
      </Button>
      <Button variant="secondary" block onClick={() => navigate("/job-queue")} style={{ marginTop: 8 }}>
        Decline &amp; return to queue
      </Button>
    </Screen>
  );
}
