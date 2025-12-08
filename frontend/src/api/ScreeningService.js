// src/api/screeningService.js
import api from "./api";

// Fetch all screenings
export const getAllScreenings = async () => {
    const res = await api.get("/screenings");
    return res.data;
};

// Fetch screenings by movie ID
export const getScreeningsByMovieId = async (movieId) => {
    const res = await api.get(`/screenings/movie/${movieId}`);
    return res.data;
};

// Create a new screening
export const createScreening = async (screening) => {
    const res = await api.post("/screenings", screening);
    return res.data;
};

// Update an existing screening
export const updateScreening = async (id, updatedScreening) => {
    const res = await api.put(`/screenings/${id}`, updatedScreening);
    return res.data;
};

// Delete a screening
export const deleteScreening = async (id) => {
    await api.delete(`/screenings/${id}`);
};
