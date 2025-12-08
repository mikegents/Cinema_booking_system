import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";

const API = import.meta.env.VITE_API_URL;

export default function MovieList() {
    const [movies, setMovies] = useState([]);
    const navigate = useNavigate();

    useEffect(() => {
        fetch(`${API}/movies`)
            .then(res => res.json())
            .then(data => setMovies(data));
    }, []);

    return (
        <div>
            <h1>Movies</h1>
            {movies.map(m => (
                <div
                    key={m.id}
                    onClick={() => navigate(`/movies/${m.id}`)}
                    style={{ cursor: "pointer" }}
                >
                    <h2>{m.title}</h2>
                </div>
            ))}
        </div>
    );
}
