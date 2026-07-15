const API_BASE = "http://localhost:8080/api/parcels";

document.getElementById("parcelForm").addEventListener("submit", async (e) => {
    e.preventDefault();

    const payload = {
        senderName: document.getElementById("senderName").value,
        senderPhone: document.getElementById("senderPhone").value,
        receiverName: document.getElementById("receiverName").value,
        receiverPhone: document.getElementById("receiverPhone").value,
        pickupLocation: document.getElementById("pickupLocation").value,
        dropoffLocation: document.getElementById("dropoffLocation").value,
        description: document.getElementById("description").value,
        weightKg: parseFloat(document.getElementById("weightKg").value),
        amount: parseFloat(document.getElementById("amount").value),
        shippingAmount: parseFloat(document.getElementById("shippingAmount").value),
        paymentMethod: document.getElementById("paymentMethod").value
    };

    try {
        const res = await fetch(API_BASE, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(payload)
        });

        if (!res.ok) throw new Error("Failed to create parcel");
        const data = await res.json();

        document.getElementById("createResult").textContent =
            `Parcel created. Tracking Code: ${data.trackingCode}`;
    } catch (err) {
        document.getElementById("createResult").textContent = err.message;
    }
});

document.getElementById("trackBtn").addEventListener("click", async () => {
    const code = document.getElementById("trackingCode").value.trim();
    if (!code) return;

    try {
        const res = await fetch(`${API_BASE}/${code}`);
        if (!res.ok) throw new Error("Parcel not found");
        const data = await res.json();

        document.getElementById("trackResult").textContent = JSON.stringify({
            trackingCode: data.trackingCode,
            status: data.status,
            senderName: data.senderName,
            receiverName: data.receiverName,
            pickupLocation: data.pickupLocation,
            dropoffLocation: data.dropoffLocation,
            createdAt: data.createdAt
        }, null, 2);
    } catch (err) {
        document.getElementById("trackResult").textContent = err.message;
    }
}
);
document.getElementById("updateStatusBtn").addEventListener("click", async () => {
    const code = document.getElementById("statusTrackingCode").value.trim();
    const newStatus = document.getElementById("newStatus").value;

    if (!code) {
        document.getElementById("updateStatusResult").textContent = "Enter tracking code.";
        return;
    }

    try {
        const res = await fetch(`${API_BASE}/${code}/status`, {
            method: "PUT",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ status: newStatus })
        });

        if (!res.ok) throw new Error("Failed to update status");
        const data = await res.json();

        document.getElementById("updateStatusResult").textContent =
            `Status updated to ${data.status}`;
    } catch (err) {
        document.getElementById("updateStatusResult").textContent = err.message;
    }
});