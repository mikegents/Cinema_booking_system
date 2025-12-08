// src/components/ScreeningPage.jsx
import { useEffect, useMemo, useState } from "react";
import {
    getAllScreenings,
    createScreening,
    updateScreening,
    deleteScreening,
} from "../api/screeningService";
import ScreeningFormModal from "./ScreeningFormModal";

const PAGE_SIZE = 5;

export default function ScreeningPage() {
    const [screenings, setScreenings] = useState([]);
    const [searchTerm, setSearchTerm] = useState("");
    const [currentPage, setCurrentPage] = useState(1);
    const [isModalOpen, setIsModalOpen] = useState(false);
    const [editingScreening, setEditingScreening] = useState(null);

    useEffect(() => {
        loadScreenings();
    }, []);

    const loadScreenings = async () => {
        const data = await getAllScreenings();
        setScreenings(data);
    };

    const filteredScreenings = useMemo(() => {
        return screenings.filter((s) => {
            const movieTitle = s.movie?.title ?? "";
            return movieTitle.toLowerCase().includes(searchTerm.toLowerCase());
        });
    }, [screenings, searchTerm]);

    const totalPages = Math.max(
        1,
        Math.ceil(filteredScreenings.length / PAGE_SIZE)
    );

    const pageScreenings = useMemo(() => {
        const start = (currentPage - 1) * PAGE_SIZE;
        return filteredScreenings.slice(start, start + PAGE_SIZE);
    }, [filteredScreenings, currentPage]);

    const openAddModal = () => {
        setEditingScreening(null);
        setIsModalOpen(true);
    };

    const openEditModal = (screening) => {
        setEditingScreening(screening);
        setIsModalOpen(true);
    };

    const handleDelete = async (id) => {
        if (!window.confirm("Delete this screening?")) return;
        await deleteScreening(id);
        await loadScreenings();
    };

    const handleSave = async (screeningData) => {
        if (editingScreening) {
            await updateScreening(editingScreening.id, screeningData);
        } else {
            await createScreening(screeningData);
        }
        setIsModalOpen(false);
        await loadScreenings();
    };

    return (
        <div>
            <div className="page-header">
                <h2>Screenings</h2>
                <button onClick={openAddModal}>Add Screening</button>
            </div>

            <div className="toolbar">
                <input
                    type="text"
                    placeholder="Search by movie title..."
                    value={searchTerm}
                    onChange={(e) => {
                        setSearchTerm(e.target.value);
                        setCurrentPage(1);
                    }}
                />
            </div>

            <table className="data-table">
                <thead>
                <tr>
                    <th>Movie</th>
                    <th>Start Time</th>
                    <th>Screen #</th>
                    <th>Available Seats</th>
                    <th>Price</th>
                    <th>Actions</th>
                </tr>
                </thead>
                <tbody>
                {pageScreenings.map((s) => (
                    <tr key={s.id}>
                        <td>{s.movie?.title ?? "Unknown"}</td>
                        <td>{s.startTime}</td>
                        <td>{s.screenNumber}</td>
                        <td>{s.availableSeats}</td>
                        <td>${s.price}</td>
                        <td>
                            <button onClick={() => openEditModal(s)}>Edit</button>
                            <button onClick={() => handleDelete(s.id)}>Delete</button>
                        </td>
                    </tr>
                ))}

                {pageScreenings.length === 0 && (
                    <tr>
                        <td colSpan="6">No screenings found.</td>
                    </tr>
                )}
                </tbody>
            </table>

            <div className="pagination">
                <button
                    disabled={currentPage <= 1}
                    onClick={() => setCurrentPage((p) => p - 1)}
                >
                    Previous
                </button>
                <span>
          Page {currentPage} / {totalPages}
        </span>
                <button
                    disabled={currentPage >= totalPages}
                    onClick={() => setCurrentPage((p) => p + 1)}
                >
                    Next
                </button>
            </div>

            {isModalOpen && (
                <ScreeningFormModal
                    initialScreening={editingScreening}
                    onCancel={() => setIsModalOpen(false)}
                    onSave={handleSave}
                />
            )}
        </div>
    );
}
