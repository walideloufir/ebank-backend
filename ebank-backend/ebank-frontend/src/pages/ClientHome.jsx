import Button from "../components/Button";

export default function ClientHome() {
    return (
        <div className="min-h-screen bg-brand-black text-brand-white p-6">
            <div className="max-w-3xl mx-auto">
                <h1 className="text-3xl font-bold">
                    Espace <span className="text-brand-orange">Client</span>
                </h1>
                <p className="text-brand-brown mt-2">UC4/UC5 arrivent juste après.</p>

                <Button
                    className="mt-6"
                    onClick={() => {
                        localStorage.clear();
                        window.location.href = "/login";
                    }}
                >
                    Logout
                </Button>
            </div>
        </div>
    );
}
