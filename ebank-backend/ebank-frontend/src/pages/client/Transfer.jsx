import { useEffect, useState } from "react";
import Navbar from "../../components/Navbar";
import Card from "../../components/Card";
import Input from "../../components/Input";
import Button from "../../components/Button";
import { getDashboard, transfer } from "../../api/client";
import { useNavigate } from "react-router-dom";

export default function Transfer() {
    const nav = useNavigate();
    const [accounts, setAccounts] = useState([]);
    const [sourceAccountId, setSourceAccountId] = useState(null);
    const [sourceRib, setSourceRib] = useState("");
    const [destinationRib, setDestinationRib] = useState("");
    const [amount, setAmount] = useState("");
    const [motif, setMotif] = useState("");
    const [err, setErr] = useState("");
    const [ok, setOk] = useState("");
    const [loading, setLoading] = useState(false);

    async function init() {
        setErr("");
        try {
            const dash = await getDashboard({ page: 0, size: 10 });
            setAccounts(dash.accounts);
            setSourceAccountId(dash.selectedAccountId);
            setSourceRib(dash.rib);
        } catch (e) {
            setErr(e?.response?.data?.message || "Erreur chargement comptes");
        }
    }

    useEffect(() => {
        init();
    }, []);

    function onSelectAccount(id) {
        setSourceAccountId(id);
        const acc = accounts.find((a) => a.id === id);
        setSourceRib(acc ? acc.rib : "");
    }

    async function onSubmit(e) {
        e.preventDefault();
        setErr("");
        setOk("");
        setLoading(true);

        try {
            await transfer({
                sourceAccountId,
                destinationRib,
                amount: Number(amount),
                motif
            });
            setOk("Virement effectué ✅");
            setTimeout(() => nav("/client/dashboard"), 600);
        } catch (e2) {
            setErr(e2?.response?.data?.message || "Erreur virement");
        } finally {
            setLoading(false);
        }
    }

    return (
        <div className="min-h-screen bg-brand-black">
            <Navbar
                title="Client"
                links={[
                    { to: "/client/dashboard", label: "Dashboard" },
                    { to: "/client/transfer", label: "Virement" }
                ]}
            />

            <div className="max-w-3xl mx-auto p-4">
                <Card>
                    <h2 className="text-xl font-bold text-brand-black">
                        <span className="text-brand-orange">Nouveau virement</span>
                    </h2>

                    <form onSubmit={onSubmit} className="mt-4 space-y-3">
                        <div>
                            <label className="text-sm font-semibold text-brand-black">Compte source</label>
                            <select
                                className="mt-1 w-full rounded-xl border border-brand-brown/30 px-3 py-2"
                                value={sourceAccountId ?? ""}
                                onChange={(e) => onSelectAccount(Number(e.target.value))}
                            >
                                {accounts.map((a) => (
                                    <option key={a.id} value={a.id}>{a.rib}</option>
                                ))}
                            </select>
                            <div className="mt-1 text-xs text-brand-brown">
                                RIB source (affiché) : <span className="font-semibold">{sourceRib}</span>
                            </div>
                        </div>

                        <div>
                            <label className="text-sm font-semibold text-brand-black">RIB destinataire</label>
                            <Input value={destinationRib} onChange={(e) => setDestinationRib(e.target.value)} />
                        </div>

                        <div>
                            <label className="text-sm font-semibold text-brand-black">Montant</label>
                            <Input value={amount} onChange={(e) => setAmount(e.target.value)} placeholder="ex: 50" />
                        </div>

                        <div>
                            <label className="text-sm font-semibold text-brand-black">Motif</label>
                            <Input value={motif} onChange={(e) => setMotif(e.target.value)} />
                        </div>

                        {err && (
                            <div className="rounded-xl bg-red-50 border border-red-200 p-3 text-sm text-red-700">{err}</div>
                        )}
                        {ok && (
                            <div className="rounded-xl bg-green-50 border border-green-200 p-3 text-sm text-green-800">{ok}</div>
                        )}

                        <Button className="w-full" disabled={loading}>
                            {loading ? "Envoi..." : "Valider le virement"}
                        </Button>


                    </form>
                </Card>
            </div>
        </div>
    );
}
