import axios from "axios";

const Api = axios.create({
  baseURL: "http://localhost:8080/", // Ganti dengan URL API backend Anda
  timeout: 10000, // Timeout request dalam milidetik
  headers: {
    "Content-Type": "application/json",
  },
});

export default Api;