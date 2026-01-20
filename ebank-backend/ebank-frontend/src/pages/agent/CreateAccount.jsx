import { useState } from "react";
import Navbar from "../../components/Navbar";
import Card from "../../components/Card";
import Input from "../../components/Input";
import Button from "../../components/Button";
import { createAccount } from "../../api/agent";

export default function CreateAccount() {
    const [rib, setRib] = useState("");
    const [identityNumber, setIdentityNumber] = useState("");
    const [res, setRes] = useState(null);
    const [err, setErr] = useState("");
    const [loading, setLoading] = useState(false);

    async function onSubmit(e) {
        e.preventDefault();
        setErr("");
        setRes(null);
        setLoading(true);
        try {
            const data = await createAccount({ rib, identityNumber });
            setRes(data);
        } catch (e2) {
            setErr(e2?.response?.data?.message || "Erreur création compte");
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
                        <span className="text-brand-orange">Créer un compte</span>
                    </h2>

                    <form onSubmit={onSubmit} className="mt-4 space-y-3">
                        <div>
                            <label className="text-sm font-semibold text-brand-black">Identité client</label>
                            <Input value={identityNumber} onChange={(e) => setIdentityNumber(e.target.value)} />
                        </div>

                        <div>
                            <label className="text-sm font-semibold text-brand-black">RIB</label>
                            <Input value={rib} onChange={(e) => setRib(e.target.value)} />
                        </div>

                        {err && (
                            <div className="rounded-xl bg-red-50 border border-red-200 p-3 text-sm text-red-700">{err}</div>
                        )}

                        <Button className="w-full" disabled={loading}>
                            {loading ? "Création..." : "Créer"}
                        </Button>
                    </form>
                </Card>

                {res && (
                    <Card className="mt-4">
                        <h3 className="font-bold text-brand-black">Compte créé ✅</h3>
                        <div className="mt-2 text-sm text-brand-brown">
                            <div><b>ID:</b> {res.id}</div>
                            <div><b>RIB:</b> {res.rib}</div>
                            <div><b>Status:</b> {res.status}</div>
                            <div><b>Solde:</b> {String(res.balance)}</div>
                            <div><b>Client:</b> {res.clientIdentityNumber}</div>
                        </div>
                    </Card>
                )}
            </div>
        </div>
    );
}
