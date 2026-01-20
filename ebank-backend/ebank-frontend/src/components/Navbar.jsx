import { Link, useNavigate } from "react-router-dom";

export default function Navbar({ title, links = [] }) {
    const nav = useNavigate();

    function logout() {
        localStorage.clear();
        nav("/login", { replace: true });
    }

    return (
        <div className="bg-brand-black text-brand-white border-b border-brand-brown/30">
            <div className="max-w-5xl mx-auto px-4 py-3 flex items-center justify-between">
                <div className="font-extrabold">
                    Tarek & Walid <span className="text-brand-orange">Bank</span>
                </div>

                <div className="flex items-center gap-3">
                    {links.map((l) => (
                        <Link key={l.to} to={l.to} className="text-sm text-brand-white/90 hover:text-brand-orange">
                            {l.label}
                        </Link>
                    ))}
                    <button
                        onClick={logout}
                        className="text-sm rounded-xl px-3 py-1.5 bg-brand-orange text-white font-semibold"
                    >
                        Logout
                    </button>
                </div>
            </div>
        </div>
    );
}
