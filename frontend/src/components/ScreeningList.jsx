import ScreeningCard from "./ScreeningCard";

export default function ScreeningList({ screenings }) {
    if (!screenings || screenings.length === 0) {
        return <p>No screenings available.</p>;
    }

    return (
        <div>
            {screenings.map((s) => (
                <ScreeningCard key={s.id} screening={s} />
            ))}
        </div>
    );
}
