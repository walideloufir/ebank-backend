import { http } from "./http";

// UC4 – Dashboard
export async function getDashboard(params = {}) {
    const { data } = await http.get("/api/client/dashboard", { params });
    return data;
}

// UC5 – Virement
export async function transfer(payload) {
    const { data } = await http.post("/api/client/transfers", payload);
    return data;
}
