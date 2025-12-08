// src/components/ScreeningCard.jsx
import React from "react";

export default function ScreeningCard({ screening, onEdit, onDelete }) {
    return (
        <div className="screening-card">
            <h3>{screening.movie?.title}</h3>
            <p>
                <strong>Start Time:</strong> {screening.startTime}
            </p>
            <p>
                <strong>Screen:</strong> {screening.screenNumber}
            </p>
            <p>
                <strong>Available Seats:</strong> {screening.availableSeats}
            </p>
            <p>
                <strong>Price:</strong> ${screening.price}
            </p>

            {/* Edit and Delete Buttons */}
            <div className="actions">
                <button onClick={() => onEdit(screening)}>Edit</button>
                <button onClick={() => onDelete(screening.id)}>Delete</button>
            </div>
        </div>
    );
}
