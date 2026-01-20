import { useEffect, useState } from "react";
import Navbar from "../../components/Navbar";
import Card from "../../components/Card";
import Button from "../../components/Button";
import { getDashboard } from "../../api/client";

export default function Dashboard() {
    const [data, setData] = useState(null);
    const [accountId, setAccountId] = useState(null);
    const [page, setPage] = useState(0);
    const size = 10;
    const [err, setErr] = useState("");

    async function load(next = {}) {
        setErr("");
        try {
            const res = await getDashboard(next);
            setData(res);
            setAccountId(res.selectedAccountId);
            setPage(res.page);
        } catch (e) {
            setErr(e?.response?.data?.message || "Erreur dashboard");
        }
    }

    useEffect(() => {
        load({ page: 0, size });
        // eslint-disable-next-line react-hooks/exhaustive-deps
    }, []);

    async function changeAccount(id) {
        setAccountId(id);
        await load({ accountId: id, page: 0, size });
    }

    async function goPage(p) {
        await load({ accountId, page: p, size });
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

            <div className="max-w-5xl mx-auto p-4 space-y-4">
                {err && (
                    <Card className="border-red-200 bg-red-50">
                        <div className="text-red-700 text-sm">{err}</div>
                    </Card>
                )}

                {!data ? (
                    <div className="text-brand-white/80">Chargement...</div>
                ) : (
                    <>
                        <Card>
                            <div className="flex flex-col md:flex-row md:items-center md:justify-between gap-3">
                                <div>
                                    <div className="text-sm text-brand-brown">Compte sélectionné</div>
                                    <div className="text-lg font-bold text-brand-black">{data.rib}</div>
                                </div>

                                <div className="flex items-center gap-3">
                                    <div className="text-sm text-brand-brown">Solde</div>
                                    <div className="text-2xl font-extrabold text-brand-orange">
                                        {String(data.balance)} MAD
                                    </div>
                                </div>

                                <div className="min-w-[220px]">
                                    <div className="text-sm font-semibold text-brand-black">Changer de compte</div>
                                    <select
                                        className="mt-1 w-full rounded-xl border border-brand-brown/30 px-3 py-2"
                                        value={accountId ?? ""}
                                        onChange={(e) => changeAccount(Number(e.target.value))}
                                    >
                                        {data.accounts.map((a) => (
                                            <option key={a.id} value={a.id}>
                                                {a.rib}
                                            </option>
                                        ))}
                                    </select>
                                </div>
                            </div>
                        </Card>

                        <Card>
                            <div className="flex items-center justify-between">
                                <h2 className="text-lg font-bold text-brand-black">Dernières opérations</h2>
                                <div className="text-xs text-brand-brown">
                                    Total: {data.totalOperations}
                                </div>
                            </div>

                            <div className="mt-3 overflow-x-auto">
                                <table className="w-full text-sm">
                                    <thead>
                                    <tr className="text-left text-brand-brown">
                                        <th className="py-2">Date</th>
                                        <th>Type</th>
                                        <th>Libellé</th>
                                        <th className="text-right">Montant</th>
                                    </tr>
                                    </thead>
                                    <tbody>
                                    {data.operations.length === 0 ? (
                                        <tr>
                                            <td className="py-3 text-brand-brown" colSpan={4}>
                                                Aucune opération.
                                            </td>
                                        </tr>
                                    ) : (
                                        data.operations.map((op, idx) => (
                                            <tr key={idx} className="border-t border-brand-brown/15">
                                                <td className="py-2">{String(op.date)}</td>
                                                <td className={op.type === "DEBIT" ? "text-red-600 font-semibold" : "text-green-700 font-semibold"}>
                                                    {op.type}
                                                </td>
                                                <td className="text-brand-black">{op.label}</td>
                                                <td className="text-right font-semibold text-brand-black">{String(op.amount)}</td>
                                            </tr>
                                        ))
                                    )}
                                    </tbody>
                                </table>
                            </div>

                            <div className="mt-4 flex items-center justify-between">
                                <Button
                                    className="bg-brand-brown text-brand-white"
                                    disabled={data.page <= 0}
                                    onClick={() => goPage(data.page - 1)}
                                >
                                    Précédent
                                </Button>

                                <div className="text-sm text-brand-brown">
                                    Page {data.page + 1}
                                </div>

                                <Button
                                    className="bg-brand-brown text-brand-white"
                                    disabled={(data.page + 1) * data.size >= data.totalOperations}
                                    onClick={() => goPage(data.page + 1)}
                                >
                                    Suivant
                                </Button>
                            </div>
                        </Card>
                    </>
                )}
            </div>
        </div>
    );
}
