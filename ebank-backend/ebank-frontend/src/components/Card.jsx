export default function Card({ children, className = "" }) {
    return (
        <div className={"rounded-2xl border border-brand-brown/25 bg-brand-white shadow-lg p-6 " + className}>
            {children}
        </div>
    );
}
