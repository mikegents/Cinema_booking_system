// src/components/MovieFormModal.jsx
import { useState } from "react";

export default function MovieFormModal({ initialMovie, onSave, onCancel }) {
    const [form, setForm] = useState({
        title: initialMovie?.title ?? "",
        genre: initialMovie?.genre ?? "",
        duration: initialMovie?.duration ?? "",
        rating: initialMovie?.rating ?? "",
        releaseDate: initialMovie?.releaseDate ?? "",
    });

    const handleChange = (e) => {
        const { name, value } = e.target;
        setForm((f) => ({ ...f, [name]: value }));
    };

    const handleSubmit = (e) => {
        e.preventDefault();

        // Convert MM/DD/YYYY or any local input → YYYY-MM-DD
        const normalizedDate = new Date(form.releaseDate).toISOString().split("T")[0];

        onSave({
            ...form,
            duration: Number(form.duration),
            releaseDate: normalizedDate,
        });
    };


    return (
        <div className="modal-backdrop">
            <div className="modal">
                <h3>{initialMovie ? "Edit Movie" : "Add Movie"}</h3>
                <form onSubmit={handleSubmit} className="modal-form">
                    <label>
                        Title
                        <input
                            name="title"
                            value={form.title}
                            onChange={handleChange}
                            required
                        />
                    </label>

                    <label>
                        Genre
                        <input
                            name="genre"
                            value={form.genre}
                            onChange={handleChange}
                            required
                        />
                    </label>

                    <label>
                        Duration (minutes)
                        <input
                            name="duration"
                            type="number"
                            value={form.duration}
                            onChange={handleChange}
                            required
                        />
                    </label>

                    <label>
                        Rating
                        <input
                            name="rating"
                            value={form.rating}
                            onChange={handleChange}
                            required
                        />
                    </label>

                    <label>
                        Release Date
                        <input
                            name="releaseDate"
                            type="date"
                            value={form.releaseDate}
                            onChange={handleChange}
                            required
                        />
                    </label>

                    <div className="modal-actions">
                        <button type="submit">Save</button>
                        <button type="button" onClick={onCancel}>
                            Cancel
                        </button>
                    </div>
                </form>
            </div>
        </div>
    );
}
