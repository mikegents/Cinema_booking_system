import axios from "axios";

const api = axios.create({
    baseURL: "http://localhost:8080", // or your backend URL
});

export default api;
