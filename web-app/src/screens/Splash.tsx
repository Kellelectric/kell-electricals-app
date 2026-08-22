import { useNavigate } from "react-router-dom";
import iconMark from "../assets/icon-mark.png";
import { Corner } from "../components/Kell";

export default function Splash() {
  const navigate = useNavigate();
  return (
    <div
      className="kell-screen"
      style={{ padding: 28, position: "relative", overflow: "hidden", cursor: "pointer" }}
      onClick={() => navigate("/role")}
    >
      <Corner style={{ top: 28, left: 28 }}>No. 001</Corner>
      <Corner style={{ top: 28, right: 28 }}>Abuja, NG</Corner>

      <div style={{ flex: 1, display: "flex", flexDirection: "column", justifyContent: "center", paddingTop: 20 }}>
        <img
          src={iconMark}
          alt=""
          style={{ width: 46, marginBottom: 22, opacity: 0.92 }}
        />
        <h1 style={{ fontWeight: 400, fontSize: 34, letterSpacing: "-0.01em", margin: "0 0 6px", maxWidth: 260, lineHeight: 1.05 }}>
          Kell
          <br />
          Electricals
        </h1>
        <div style={{ width: 64, height: 1, background: "var(--color-accent)", margin: "14px 0 16px" }} />
        <p style={{ fontFamily: "var(--font-heading)", fontStyle: "italic", fontSize: 19, fontWeight: 400, margin: "0 0 10px" }}>
          Engineering Trust. Powering Lives.
        </p>
        <p className="kell-muted-55" style={{ fontSize: 12, margin: 0, letterSpacing: "0.03em" }}>
          COREN &amp; NEMSA certified · 15+ years in the field
        </p>
      </div>

      <div style={{ paddingBottom: 8 }}>
        <div style={{ height: 1, background: "var(--color-divider)", borderRadius: 2, overflow: "hidden" }}>
          <div style={{ width: "62%", height: "100%", background: "var(--color-accent)" }} />
        </div>
      </div>
    </div>
  );
}
