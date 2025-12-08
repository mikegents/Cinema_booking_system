// src/components/Layout.jsx
import { NavLink, Outlet } from "react-router-dom";
import "./Layout.css"; // optional

export default function Layout() {
    return (
        <div className="app-layout">
            <header className="app-header">
                <h1>Cinema Booking System</h1>
            </header>

            <nav className="tabs">
                <NavLink
                    to="/movies"
                    className={({ isActive }) => (isActive ? "tab active" : "tab")}
                >
                    Movies
                </NavLink>
                <NavLink
                    to="/screenings"
                    className={({ isActive }) => (isActive ? "tab active" : "tab")}
                >
                    Screenings
                </NavLink>
            </nav>

            <main className="app-content">
                <Outlet />
            </main>
        </div>
    );
}
