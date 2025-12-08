// src/App.jsx
import { Routes, Route, Navigate } from "react-router-dom";
import Layout from "./components/Layout";
import MoviePage from "./components/MoviePage";
import ScreeningPage from "./components/ScreeningPage";
import MovieDetails from "./components/MovieDetails.jsx"; // your existing details page

export default function App() {
    return (
        <Routes>
            <Route path="/" element={<Layout />}>
                <Route index element={<Navigate to="/movies" replace />} />
                <Route path="movies" element={<MoviePage />} />
                <Route path="screenings" element={<ScreeningPage />} />
                <Route path="movies/:id" element={<MovieDetails />} />
            </Route>
        </Routes>
    );
}
