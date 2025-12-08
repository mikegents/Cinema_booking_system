import { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import api from "../api/api";
import ScreeningList from "./ScreeningList";

export default function MovieDetails() {
    const { id } = useParams();
    const [movie, setMovie] = useState(null);
    const [screenings, setScreenings] = useState([]);

    useEffect(() => {
        api.get(`/movies/${id}`)
            .then((res) => setMovie(res.data))
            .catch(console.error);

        api.get(`/screenings/movie/${id}`)
            .then((res) => {
                console.log("Screenings from API:", res.data);
                setScreenings(res.data);
            })
            .catch(console.error);
    }, [id]);

    if (!movie) return <p>Loading...</p>;

    return (
        <div>
            <h1>{movie.title}</h1>
            <ScreeningList screenings={screenings} />
        </div>
    );
}
