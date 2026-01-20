import { http } from "./http";

// UC2 – Créer client
export async function createClient(payload) {
    const { data } = await http.post("/api/agent/clients", payload);
    return data;
}

// UC3 – Créer compte
export async function createAccount(payload) {
    const { data } = await http.post("/api/agent/accounts", payload);
    return data;
}
