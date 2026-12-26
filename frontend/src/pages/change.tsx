import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import axios from "axios";
import "./change.css";

// "type" must match your MembershipTypeEnum names exactly
const PLANS = [
    { type: "none", title: "No membership", price: 0, description: "Cancel your current plan." },
    { type: "standard", title: "Standard", price: 25, description: "30 days of gym access." },
    { type: "special", title: "Special", price: 40, description: "30 days, all classes included." },
];

function Change() {
    const navigate = useNavigate();
    const [membershipId, setMembershipId] = useState<number | null>(null);
    const [currentType, setCurrentType] = useState("none");
    const [selected, setSelected] = useState<string | null>(null);
    const [error, setError] = useState("");
    const [payError, setPayError] = useState("");
    const [saving, setSaving] = useState(false);
    const [card, setCard] = useState({ number: "", expiry: "", cvc: "" });

    useEffect(() => {
        const load = async () => {
            const userId = localStorage.getItem("id");
            if (!userId) {
                navigate("/login");
                return;
            }
            try {
                const res = await axios.get(
                    `http://localhost:8080/membership/byuser/${userId}`,
                    { withCredentials: true }
                );
                setMembershipId(res.data.id);
                setCurrentType(res.data.membershipType ?? "none");
            } catch (err) {
                if (axios.isAxiosError(err) && (err.response?.status === 401 || err.response?.status === 403)) {
                    navigate("/login");
                    return;
                }
                setError("Failed to load your membership.");
            }
        };
        load();
    }, [navigate]);

    const selectedPlan = PLANS.find((p) => p.type === selected);
    const needsPayment = !!selectedPlan && selectedPlan.price > 0;

    const closeModal = () => {
        setSelected(null);
        setCard({ number: "", expiry: "", cvc: "" }); // never keep card data around
        setPayError("");
    };

    const handleNumber = (e: React.ChangeEvent<HTMLInputElement>) => {
        const digits = e.target.value.replace(/\D/g, "").slice(0, 16);
        setCard((c) => ({ ...c, number: digits.replace(/(.{4})/g, "$1 ").trim() }));
    };

    const handleExpiry = (e: React.ChangeEvent<HTMLInputElement>) => {
        const digits = e.target.value.replace(/\D/g, "").slice(0, 4);
        const formatted = digits.length > 2 ? `${digits.slice(0, 2)}/${digits.slice(2)}` : digits;
        setCard((c) => ({ ...c, expiry: formatted }));
    };

    const handleCvc = (e: React.ChangeEvent<HTMLInputElement>) => {
        setCard((c) => ({ ...c, cvc: e.target.value.replace(/\D/g, "").slice(0, 3) }));
    };

    const validateCard = (): string => {
        if (card.number.replace(/\s/g, "").length !== 16) return "Enter a 16 digit card number.";
        const m = /^(\d{2})\/(\d{2})$/.exec(card.expiry);
        if (!m) return "Enter expiry as MM/YY.";
        const month = Number(m[1]);
        const year = 2000 + Number(m[2]);
        if (month < 1 || month > 12) return "Invalid expiry month.";
        const now = new Date();
        if (year < now.getFullYear() || (year === now.getFullYear() && month < now.getMonth() + 1)) {
            return "This card has expired.";
        }
        if (card.cvc.length !== 3) return "Enter the 3 digit CVC.";
        return "";
    };

    const handleConfirm = async () => {
        if (!selected || membershipId === null) return;

        if (needsPayment) {
            const problem = validateCard();
            if (problem) {
                setPayError(problem);
                return;
            }
        }

        setSaving(true);
        setPayError("");
        setError("");
        try {
            if (needsPayment) {
                // fake payment: pretend to talk to a payment provider
                await new Promise((resolve) => setTimeout(resolve, 1200));
            }
            await axios.post(
                "http://localhost:8080/membership/changetype",
                { id: String(membershipId), type: selected },
                { withCredentials: true }
            );
            navigate("/dashboard");
        } catch (err) {
            if (axios.isAxiosError(err)) {
                setError(err.response?.data?.message || "Could not change membership.");
            } else {
                setError("Something went wrong.");
            }
            closeModal();
        } finally {
            setSaving(false);
        }
    };

    return (
        <div>
            <div className="title"><h1>LOCAL GYM <br />change membership</h1></div>

            <p className="current-plan">current plan: {currentType}</p>

            {error && <p className="error-message" role="alert">{error}</p>}

            <div className="plans">
                {PLANS.map((plan) => (
                    <div className="plan-card" key={plan.type}>
                        <h2>{plan.title}</h2>
                        <p className="price">{plan.price === 0 ? "Free" : `£${plan.price} / 30 days`}</p>
                        <p>{plan.description}</p>
                        <button
                            onClick={() => setSelected(plan.type)}
                            disabled={plan.type === currentType || membershipId === null}
                        >
                            {plan.type === currentType ? "current plan" : "choose"}
                        </button>
                    </div>
                ))}
            </div>

            <div className="return">
                <button onClick={() => navigate("/dashboard")}>return</button>
            </div>

            {selectedPlan && (
                <div className="modal-backdrop">
                    <div className="modal" role="dialog" aria-modal="true">
                        {needsPayment ? (
                            <>
                                <h3>Pay for {selectedPlan.title}</h3>
                                <p className="price">£{selectedPlan.price}</p>
                                <p className="demo-note">Demo only. Do not enter a real card.</p>

                                <div className="pay-form">
                                    <label htmlFor="cc-number">Card number</label>
                                    <input id="cc-number" inputMode="numeric" autoComplete="off"
                                           placeholder="4242 4242 4242 4242"
                                           value={card.number} onChange={handleNumber} />
                                    <div className="pay-row">
                                        <div>
                                            <label htmlFor="cc-expiry">Expiry</label>
                                            <input id="cc-expiry" inputMode="numeric" autoComplete="off"
                                                   placeholder="MM/YY"
                                                   value={card.expiry} onChange={handleExpiry} />
                                        </div>
                                        <div>
                                            <label htmlFor="cc-cvc">CVC</label>
                                            <input id="cc-cvc" inputMode="numeric" autoComplete="off"
                                                   placeholder="123"
                                                   value={card.cvc} onChange={handleCvc} />
                                        </div>
                                    </div>
                                </div>
                                {payError && <p className="error-message" role="alert">{payError}</p>}
                            </>
                        ) : (
                            <p>Switch to <strong>{selectedPlan.title}</strong>?</p>
                        )}

                        <div className="modal-buttons">
                            <button onClick={handleConfirm} disabled={saving}>
                                {saving ? "processing..." : needsPayment ? `pay £${selectedPlan.price}` : "confirm"}
                            </button>
                            <button className="secondary" onClick={closeModal} disabled={saving}>
                                cancel
                            </button>
                        </div>
                    </div>
                </div>
            )}
        </div>
    );
}

export default Change;