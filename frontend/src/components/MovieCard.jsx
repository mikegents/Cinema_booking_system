export default function MovieCard({ movie }) {
    return (
        <div className="movie-card">
            <h2>{movie.title}</h2>
            <p>Genre: {movie.genre}</p>
            <p>Duration: {movie.duration} min</p>
            <p>Rating: {movie.rating}</p>
        </div>
    );
}
