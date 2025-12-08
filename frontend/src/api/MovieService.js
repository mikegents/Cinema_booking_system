// src/api/movieService.js
import api from "./api";

export const getAllMovies = async () => {
    const res = await api.get("/movies");
    return res.data;
};

export const createMovie = async (movie) => {
    const res = await api.post("/movies", movie);
    return res.data;
};

export const updateMovie = async (id, movie) => {
    const res = await api.put(`/movies/${id}`, movie);
    return res.data;
};

export const deleteMovie = async (id) => {
    await api.delete(`/movies/${id}`);
};
