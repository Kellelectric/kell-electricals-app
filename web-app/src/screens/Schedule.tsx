import { useState } from "react";
import { useNavigate } from "react-router-dom";
import { Button, Eyebrow, Note, Screen, SegOption, TextAreaField, TextField } from "../components/Kell";

const dates = ["Wed 26", "Thu 27", "Fri 28"];
const timeSlots = ["9:00 – 11:00", "11:00 – 13:00", "14:00 – 16:00", "16:00 – 18:00"];

export default function Schedule() {
  const navigate = useNavigate();
  const [address, setAddress] = useState("741 Alexandria Crescent, Wuse 2");
  const [notes, setNotes] = useState("");
  const [selectedDate, setSelectedDate] = useState("Thu 27");
  const [selectedTime, setSelectedTime] = useState("11:00 – 13:00");

  return (
    <Screen scrollable>
      <Eyebrow>Solar &amp; Inverter Systems</Eyebrow>
      <h2 style={{ margin: "0 0 22px", fontWeight: 400 }}>Pick a time</h2>

      <TextField
        label="Service address"
        value={address}
        onChange={(e) => setAddress(e.target.value)}
        wrapperStyle={{ marginBottom: 18 }}
      />

      <h6 style={{ margin: "0 0 10px" }}>Date</h6>
      <div style={{ display: "flex", gap: 8, marginBottom: 20 }}>
        {dates.map((date) => (
          <SegOption key={date} selected={date === selectedDate} onClick={() => setSelectedDate(date)}>
            {date}
          </SegOption>
        ))}
      </div>

      <h6 style={{ margin: "0 0 10px" }}>Time</h6>
      <div style={{ display: "grid", gridTemplateColumns: "1fr 1fr", gap: 8, marginBottom: 26 }}>
        {timeSlots.map((slot) => (
          <SegOption key={slot} selected={slot === selectedTime} onClick={() => setSelectedTime(slot)}>
            {slot}
          </SegOption>
        ))}
      </div>

      <TextAreaField
        label="Notes for the technician (optional)"
        rows={2}
        placeholder="Gate code, parking, access notes…"
        value={notes}
        onChange={(e) => setNotes(e.target.value)}
        wrapperStyle={{ marginBottom: 10 }}
      />
      <Note style={{ marginBottom: 24, display: "block" }}>— goes straight to dispatch, not just the technician</Note>

      <Button block onClick={() => navigate("/booking-confirmed")}>
        Confirm booking
      </Button>
    </Screen>
  );
}
