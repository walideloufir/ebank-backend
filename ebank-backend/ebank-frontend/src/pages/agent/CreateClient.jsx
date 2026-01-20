import { useState } from "react";
import Navbar from "../../components/Navbar";
import Card from "../../components/Card";
import Input from "../../components/Input";
import Button from "../../components/Button";
import { createClient } from "../../api/agent";

export default function CreateClient() {
    const [form, setForm] = useState({
        identityNumber: "",
        firstName: "",
        lastName: "",
        birthDate: "",
        email: "",
        postalAddress: ""
    });

    const [result, setResult] = useState(null);
    const [err, setErr] = useState("");
    const [loading, setLoading] = useState(false);

    function onChange(k, v) {
        setForm((p) => ({ ...p, [k]: v }));
    }

    async function onSubmit(e) {
        e.preventDefault();
        setErr("");
        setResult(null);
        setLoading(true);
        try {
            const res = await createClient(form);
            setResult(res); // contient generatedLogin + generatedPassword
        } catch (e2) {
            setErr(e2?.response?.data?.message || "Erreur création client");
        } finally {
            setLoading(false);
        }
    }

    return (
        <div className="min-h-screen bg-brand-black">
            <Navbar
                title="Agent"
                links={[
                    { to: "/agent/create-client", label: "Créer client" },
                    { to: "/agent/create-account", label: "Créer compte" }
                ]}
            />

            <div className="max-w-3xl mx-auto p-4">
                <Card>
                    <h2 className="text-xl font-bold text-brand-black">
                        <span className="text-brand-orange">Créer un client</span>
                    </h2>

                    <form onSubmit={onSubmit} className="mt-4 grid grid-cols-1 md:grid-cols-2 gap-3">
                        <div>
                            <label className="text-sm font-semibold text-brand-black">Identité</label>
                            <Input value={form.identityNumber} onChange={(e) => onChange("identityNumber", e.target.value)} />
                        </div>
                        <div>
                            <label className="text-sm font-semibold text-brand-black">Date anniversaire</label>
                            <Input type="date" value={form.birthDate} onChange={(e) => onChange("birthDate", e.target.value)} />
                        </div>

                        <div>
                            <label className="text-sm font-semibold text-brand-black">Prénom</label>
                            <Input value={form.firstName} onChange={(e) => onChange("firstName", e.target.value)} />
                        </div>
                        <div>
                            <label className="text-sm font-semibold text-brand-black">Nom</label>
                            <Input value={form.lastName} onChange={(e) => onChange("lastName", e.target.value)} />
                        </div>

                        <div className="md:col-span-2">
                            <label className="text-sm font-semibold text-brand-black">Email</label>
                            <Input value={form.email} onChange={(e) => onChange("email", e.target.value)} />
                        </div>

                        <div className="md:col-span-2">
                            <label className="text-sm font-semibold text-brand-black">Adresse postale</label>
                            <Input value={form.postalAddress} onChange={(e) => onChange("postalAddress", e.target.value)} />
                        </div>

                        {err && (
                            <div className="md:col-span-2 rounded-xl bg-red-50 border border-red-200 p-3 text-sm text-red-700">
                                {err}
                            </div>
                        )}

                        <div className="md:col-span-2">
                            <Button className="w-full" disabled={loading}>
                                {loading ? "Création..." : "Créer"}
                            </Button>
                        </div>
                    </form>
                </Card>

                {result && (
                    <Card className="mt-4 border-brand-orange/40">
                        <h3 className="font-bold text-brand-black">Client créé ✅</h3>
                        <div className="mt-2 text-sm text-brand-brown">
                            <div><b>ID:</b> {result.id}</div>
                            <div><b>Identité:</b> {result.identityNumber}</div>
                            <div><b>Email:</b> {result.email}</div>
                        </div>

                        <div className="mt-4 rounded-xl bg-brand-black text-brand-white p-4">
                            <div className="font-semibold text-brand-orange">Identifiants générés (DEV/TEST)</div>
                            <div className="mt-2 text-sm">
                                <div><b>Login:</b> {result.generatedLogin}</div>
                                <div><b>Password:</b> {result.generatedPassword}</div>
                            </div>
                        </div>
                    </Card>
                )}
            </div>
        </div>
    );
}
