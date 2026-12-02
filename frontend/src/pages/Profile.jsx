import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import api from "../services/api";

function Profile() {
    const [message, setMessage] = useState("");
    const navigate = useNavigate();

    useEffect(() => {
        const loadProfile = async () => {
            try {
                const response = await api.get("/api/profile");
                setMessage(response.data);
            } catch (error) {
                console.error(error);
                localStorage.removeItem("token");
                navigate("/login");
            }
        };
        loadProfile();
    }, [navigate]);

    const logout = () => {
        localStorage.removeItem("token");
        navigate("/login");
    };

    return (
        <div>
            <h2>Profil</h2>
            <p>{message}</p>
            <button onClick={logout}>Déconnexion</button>
        </div>
    );
}

export default Profile;