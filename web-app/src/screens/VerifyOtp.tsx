import { useNavigate } from "react-router-dom";
import { Button, Eyebrow, OtpBoxes, Screen } from "../components/Kell";

export default function VerifyOtp() {
  const navigate = useNavigate();

  return (
    <Screen centered>
      <Eyebrow style={{ alignSelf: "flex-start" }}>Verify</Eyebrow>
      <h2 style={{ fontWeight: 400, margin: "40px 0 8px" }}>Enter the code</h2>
      <p className="kell-muted-65" style={{ fontSize: 13, margin: "0 0 32px" }}>
        Sent to +234 814 020 5895
      </p>

      <div style={{ marginBottom: 28 }}>
        <OtpBoxes digits={["4", "8", "2", null, null, null]} activeIndex={3} />
      </div>

      <Button block onClick={() => navigate("/home")}>
        Verify and continue
      </Button>
      <p style={{ fontSize: 12, marginTop: 20 }} className="kell-muted-80">
        Didn't get it? <a href="#" onClick={(e) => e.preventDefault()}>Resend in 0:28</a>
      </p>
    </Screen>
  );
}
