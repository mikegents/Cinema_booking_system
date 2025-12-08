// src/components/ScreeningFormModal.jsx
import { useState } from "react";

export default function ScreeningFormModal({
                                               initialScreening,
                                               onSave,
                                               onCancel,
                                           }) {
    const [form, setForm] = useState({
        // assumes backend expects: startTime, screenNumber, availableSeats, price, movieId
        startTime: initialScreening?.startTime ?? "",
        screenNumber: initialScreening?.screenNumber ?? "",
        availableSeats: initialScreening?.availableSeats ?? "",
        price: initialScreening?.price ?? "",
        movieId: initialScreening?.movie?.id ?? "",
    });

    const handleChange = (e) => {
        const { name, value } = e.target;
        setForm((f) => ({ ...f, [name]: value }));
    };

    const handleSubmit = (e) => {
        e.preventDefault();
        onSave({
            ...form,
            screenNumber: Number(form.screenNumber),
            availableSeats: Number(form.availableSeats),
            price: Number(form.price),
            movieId: Number(form.movieId),
        });
    };

    return (
        <div className="modal-backdrop">
            <div className="modal">
                <h3>{initialScreening ? "Edit Screening" : "Add Screening"}</h3>
                <form onSubmit={handleSubmit} className="modal-form">
                    <label>
                        Movie ID
                        <input
                            name="movieId"
                            type="number"
                            value={form.movieId}
                            onChange={handleChange}
                            required
                        />
                    </label>

                    <label>
                        Start Time (ISO format)
                        <input
                            name="startTime"
                            type="datetime-local"
                            value={form.startTime}
                            onChange={handleChange}
                            required
                        />
                    </label>

                    <label>
                        Screen Number
                        <input
                            name="screenNumber"
                            type="number"
                            value={form.screenNumber}
                            onChange={handleChange}
                            required
                        />
                    </label>

                    <label>
                        Available Seats
                        <input
                            name="availableSeats"
                            type="number"
                            value={form.availableSeats}
                            onChange={handleChange}
                            required
                        />
                    </label>

                    <label>
                        Price
                        <input
                            name="price"
                            type="number"
                            step="0.01"
                            value={form.price}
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
