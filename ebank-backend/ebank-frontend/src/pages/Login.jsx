import { useState } from "react";
import { useNavigate } from "react-router-dom";
import Card from "../components/Card";
import Input from "../components/Input";
import Button from "../components/Button";
import { login as apiLogin } from "../api/auth";

export default function Login() {
    const [userLogin, setUserLogin] = useState("");
    const [password, setPassword] = useState("");
    const [err, setErr] = useState("");
    const [loading, setLoading] = useState(false);
    const nav = useNavigate();

    async function onSubmit(e) {
        e.preventDefault();
        setErr("");
        setLoading(true);

        try {
            const res = await apiLogin(userLogin, password);

            // ton backend renvoie token + role si OK
            if (!res?.token) {
                setErr(res?.message || res?.role || "Login ou mot de passe incorrect");
                return;
            }

            localStorage.setItem("token", res.token);
            localStorage.setItem("role", res.role);

            if (res.role === "ROLE_AGENT_GUICHET") nav("/agent");
            else if (res.role === "ROLE_CLIENT") nav("/client");
            else nav("/login");
        } catch (e2) {
            setErr("Erreur: backend indisponible ou CORS bloqué");
        } finally {
            setLoading(false);
        }
    }

    return (
        <div className="min-h-screen bg-brand-black flex items-center justify-center p-4">
            <div className="w-full max-w-md">
                <Card>
                    <div className="flex items-baseline justify-between">
                        <h1 className="text-2xl font-extrabold text-brand-black">
                            Tarek & Walid <span className="text-brand-orange">Bank</span>
                        </h1>
                        <span className="text-xs text-brand-brown"></span>
                    </div>

                    <p className="mt-2 text-sm text-brand-brown">
                        Connecte-toi pour accéder à ton espace.
                    </p>

                    <form onSubmit={onSubmit} className="mt-6 space-y-3">
                        <div>
                            <label className="text-sm font-semibold text-brand-black">Login</label>
                            <Input
                                value={userLogin}
                                onChange={(e) => setUserLogin(e.target.value)}
                                placeholder="ex: agent / client"
                                autoComplete="username"
                            />
                        </div>

                        <div>
                            <label className="text-sm font-semibold text-brand-black">Mot de passe</label>
                            <Input
                                type="password"
                                value={password}
                                onChange={(e) => setPassword(e.target.value)}
                                placeholder="••••••••"
                                autoComplete="current-password"
                            />
                        </div>

                        {err && (
                            <div className="rounded-xl bg-red-50 border border-red-200 p-3 text-sm text-red-700">
                                {err}
                            </div>
                        )}

                        <Button
                            className="w-full bg-white text-black hover:bg-gray-100"
                            disabled={loading}
                        >
                            {loading ? "Connexion..." : "Se connecter"}
                        </Button>


                    </form>
                </Card>
            </div>
        </div>
    );
}
