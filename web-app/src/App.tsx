import { Navigate, Route, Routes } from "react-router-dom";
import BookingConfirmed from "./screens/BookingConfirmed";
import ClientSignIn from "./screens/ClientSignIn";
import CreateAccount from "./screens/CreateAccount";
import Home from "./screens/Home";
import JobDetail from "./screens/JobDetail";
import JobQueue from "./screens/JobQueue";
import RoleSelect from "./screens/RoleSelect";
import Schedule from "./screens/Schedule";
import ServiceDetail from "./screens/ServiceDetail";
import Splash from "./screens/Splash";
import TechnicianSignIn from "./screens/TechnicianSignIn";
import VerifyOtp from "./screens/VerifyOtp";

export default function App() {
  return (
    <div className="kell-app">
      <Routes>
        <Route path="/" element={<Splash />} />
        <Route path="/role" element={<RoleSelect />} />
        <Route path="/client-sign-in" element={<ClientSignIn />} />
        <Route path="/create-account" element={<CreateAccount />} />
        <Route path="/verify-otp" element={<VerifyOtp />} />
        <Route path="/technician-sign-in" element={<TechnicianSignIn />} />
        <Route path="/home" element={<Home />} />
        <Route path="/service-detail" element={<ServiceDetail />} />
        <Route path="/schedule" element={<Schedule />} />
        <Route path="/booking-confirmed" element={<BookingConfirmed />} />
        <Route path="/job-queue" element={<JobQueue />} />
        <Route path="/job-detail" element={<JobDetail />} />
        <Route path="*" element={<Navigate to="/" replace />} />
      </Routes>
    </div>
  );
}
