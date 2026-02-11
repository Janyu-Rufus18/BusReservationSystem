const buses = [
    { busNo: 1, ac: true, capacity: 2 },
    { busNo: 2, ac: false, capacity: 50 },
    { busNo: 3, ac: true, capacity: 48 }
];
const bookings = [];

const busList = document.getElementById("busList");

function displayBuses() {
    busList.innerHTML = "";
    buses.forEach(bus => {
        const card = document.createElement("div");
        card.classList.add("bus-card");
        card.innerHTML = `
            <span>Bus No: ${bus.busNo}</span>
            <span>AC: ${bus.ac ? "Yes" : "No"}</span>
            <span>Capacity: ${bus.capacity}</span>
        `;
        busList.appendChild(card);
    });
}
displayBuses();

const form = document.getElementById("bookingForm");
const message = document.getElementById("message");

form.addEventListener("submit", function(e){
    e.preventDefault();

    const passengerName = document.getElementById("passengerName").value.trim();
    const busNo = parseInt(document.getElementById("busNo").value);
    const date = document.getElementById("date").value.trim();

    const bus = buses.find(b => b.busNo === busNo);
    if(!bus) {
        message.style.color = "red";
        message.textContent = "Bus not found!";
        return;
    }

    const bookedCount = bookings.filter(b => b.busNo === busNo && b.date === date).length;

    if(bookedCount < bus.capacity){
        bookings.push({ passengerName, busNo, date });
        message.style.color = "green";
        message.textContent = `Booking confirmed for ${passengerName} on bus ${busNo} for ${date}`;
    } else {
        message.style.color = "red";
        message.textContent = "Sorry, bus is full. Try another bus or date.";
    }

    form.reset();
});
