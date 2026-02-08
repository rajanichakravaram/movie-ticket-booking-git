import React from "react"; 
function Seat({ seat, selected, onClick }) {
  let cls = "seat";
  if (seat.booked) cls += " booked";
  else if (selected) cls += " selected";

  return (
    <div className={cls} onClick={() => !seat.booked && onClick(seat.seatId)}>
      {seat.seatId}
    </div>
  );
}
export default Seat;
