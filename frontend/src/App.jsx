import { Routes, Route, Link, Navigate } from "react-router-dom";
import Login from "./pages/Login";
import Profile from "./pages/Profile";
import ProtectedRoute from "./components/ProtectedRoute";
import Register from "./pages/Register";

function App() {
    return (
        <div>
            <nav>
                <Link to="/register">Inscription</Link>{" | "}
                <Link to="/login">Connexion</Link>{" | "}
                <Link to="/profile">Profil</Link>
            </nav>
            <hr />
            <Routes>
                <Route path="/register" element={<Register />} />
                <Route path="/" element={<Navigate to="/login" />} />
                <Route path="/login" element={<Login />} />
                <Route path="/profile" element={<ProtectedRoute><Profile /></ProtectedRoute>} />
            </Routes>
        </div>
    );
}

export default App;