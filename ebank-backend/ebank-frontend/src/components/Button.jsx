export default function Button({ className = "", ...props }) {
    return (
        <button
            className={`rounded-xl bg-black text-white px-4 py-2 font-semibold hover:opacity-90 active:scale-[0.99] transition ${className}`}
            {...props}
        />
    );
}
