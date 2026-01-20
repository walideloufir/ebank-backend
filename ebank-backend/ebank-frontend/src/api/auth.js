import { http } from "./http";

export async function login(login, password) {
    const { data } = await http.post("/api/auth/login", { login, password });
    return data; // { token, role } ou { token:null, role:"message" } selon ton backend
}
