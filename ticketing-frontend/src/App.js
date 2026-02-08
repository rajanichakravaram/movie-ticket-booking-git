
import React, { useEffect, useState } from "react";
import Seat from "./Seat";
import "./App.css";

function App() {
  const [seats, setSeats] = useState([]);
  const [selected, setSelected] = useState([]);
  const [price, setPrice] = useState(0);

  useEffect(function () {
    fetch("http://localhost:8080/api/initialize", { method: "POST" })
      .then(loadSeats);
  }, []);

  function loadSeats() {
    fetch("http://localhost:8080/api/seats")
      .then(res => res.json())
      .then(setSeats);
  }

  function toggle(id) {
    if (selected.indexOf(id) !== -1)
      setSelected(selected.filter(s => s !== id));
    else
      setSelected(selected.concat(id));
  }

  useEffect(function () {
    let sold = seats.filter(s => s.booked).length;
    let total = 0;
    for (let i = 0; i < selected.length; i++) {
      let pos = sold + i + 1;
      if (pos <= 50) total += 50;
      else if (pos <= 80) total += 75;
      else total += 100;
    }
    setPrice(total);
  }, [selected, seats]);

  function buy() {
    fetch("http://localhost:8080/api/book", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ userName: "Rajini", seatIds: selected })
    })
      .then(res => res.json())
      .then(() => {
        setSelected([]);
        loadSeats();
      });
  }

  return (
    <div>
      <h2>Ticketing System</h2>
      <div className="grid">
        {seats.map(seat => (
          <Seat key={seat.seatId} seat={seat}
            selected={selected.indexOf(seat.seatId) !== -1}
            onClick={toggle} />
        ))}
      </div>
      <h3>Total Price: ${price}</h3>
      <button onClick={buy} disabled={selected.length === 0}>Buy</button>
    </div>
  );
}

export default App;
