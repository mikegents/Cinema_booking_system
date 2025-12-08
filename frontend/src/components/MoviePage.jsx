// src/components/MoviePage.jsx
import { useEffect, useState, useMemo } from "react";
import {
    getAllMovies,
    createMovie,
    updateMovie,
    deleteMovie,
} from "../api/movieService";
import MovieFormModal from "./MovieFormModal.jsx";
import { useNavigate } from "react-router-dom";

const PAGE_SIZE = 5;

export default function MoviePage() {
    const [movies, setMovies] = useState([]);
    const [searchTerm, setSearchTerm] = useState("");
    const [currentPage, setCurrentPage] = useState(1);
    const [isModalOpen, setIsModalOpen] = useState(false);
    const [editingMovie, setEditingMovie] = useState(null);
    const navigate = useNavigate();

    useEffect(() => {
        loadMovies();
    }, []);

    const loadMovies = async () => {
        const data = await getAllMovies();
        setMovies(data);
    };

    const filteredMovies = useMemo(() => {
        return movies.filter((m) =>
            m.title.toLowerCase().includes(searchTerm.toLowerCase())
        );
    }, [movies, searchTerm]);

    const totalPages = Math.max(1, Math.ceil(filteredMovies.length / PAGE_SIZE));

    const pageMovies = useMemo(() => {
        const start = (currentPage - 1) * PAGE_SIZE;
        return filteredMovies.slice(start, start + PAGE_SIZE);
    }, [filteredMovies, currentPage]);

    const openAddModal = () => {
        setEditingMovie(null);
        setIsModalOpen(true);
    };

    const openEditModal = (movie) => {
        setEditingMovie(movie);
        setIsModalOpen(true);
    };

    const handleDelete = async (id) => {
        if (!window.confirm("Delete this movie?")) return;
        await deleteMovie(id);
        await loadMovies();
    };

    const handleSave = async (movieData) => {
        try {
            if (editingMovie) {
                await updateMovie(editingMovie.id, movieData);
            } else {
                await createMovie(movieData);
            }

            setIsModalOpen(false);
            await loadMovies();

        } catch (err) {
            if (err.response?.status === 409) {
                alert(err.response.data);  // Shows: A movie with title 'X' already exists.
            } else {
                alert("Unexpected error while saving movie.");
            }
        }
    };


    const handleRowClick = (movie) => {
        navigate(`/movies/${movie.id}`);
    };

    return (
        <div>
            <div className="page-header">
                <h2>Movies</h2>
                <button onClick={openAddModal}>Add Movie</button>
            </div>

            <div className="toolbar">
                <input
                    type="text"
                    placeholder="Search by title..."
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
                    <th>Title</th>
                    <th>Genre</th>
                    <th>Duration</th>
                    <th>Rating</th>
                    <th>Release Date</th>
                    <th>Actions</th>
                </tr>
                </thead>
                <tbody>
                {pageMovies.map((movie) => (
                    <tr key={movie.id} onClick={() => handleRowClick(movie)}>
                        <td>{movie.title}</td>
                        <td>{movie.genre}</td>
                        <td>{movie.duration} min</td>
                        <td>{movie.rating}</td>
                        <td>{movie.releaseDate}</td>
                        <td>
                            <button
                                onClick={(e) => {
                                    e.stopPropagation();
                                    openEditModal(movie);
                                }}
                            >
                                Edit
                            </button>
                            <button
                                onClick={(e) => {
                                    e.stopPropagation();
                                    handleDelete(movie.id);
                                }}
                            >
                                Delete
                            </button>
                        </td>
                    </tr>
                ))}

                {pageMovies.length === 0 && (
                    <tr>
                        <td colSpan="6">No movies found.</td>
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
                <MovieFormModal
                    initialMovie={editingMovie}
                    onCancel={() => setIsModalOpen(false)}
                    onSave={handleSave}
                />
            )}
        </div>
    );
}
