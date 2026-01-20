export default function Input({ className = "", ...props }) {
    return (
        <input
            className={
                "w-full rounded-xl border border-brand-brown/30 bg-white px-3 py-2 text-brand-black " +
                "focus:outline-none focus:ring-2 focus:ring-brand-orange " +
                className
            }
            {...props}
        />
    );
}
