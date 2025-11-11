const companyName_e = document.getElementById("companyName");
const departure_e = document.getElementById("departure");
const destination_e = document.getElementById("destination");
const departureTime_e = document.getElementById("departureTime");
const destinationTime_e = document.getElementById("destinationTime");
const price_e = document.getElementById("price");
const quantity_e = document.getElementById("quantity");

const form = document.getElementById("form");
const alert = document.getElementById("alert");

form.addEventListener("submit", addTicket)

function addTicket(event) {
    event.preventDefault()
    try {
        if (!companyName_e.value.trim() || !destinationTime_e.value || !departureTime_e.value || !price_e.value || !quantity_e.value)
            throw new Error("Please Fill All Fields Correctly")
        if (companyName_e.value.trim().length < 3)
            throw new Error("Minimum Characters for Company Name is : 3")
        if (departure_e.value === destination_e.value)
            throw new Error("Departure and Destination Cities Are Equals!")
    } catch (e) {
        alert.innerHTML = `<h3 style='color: red'>${e.message}</h3>`
        return;
    }
    alert.innerHTML = ""
    let companyName = companyName_e.value
    let departure = departure_e.value
    let destination = destination_e.value
    let departureTime = departureTime_e.value
    let destinationTime = destinationTime_e.value
    let price = price_e.value
    let quantity = quantity_e.value

    const ticket = {companyName, departure, destination, departureTime, destinationTime, price, quantity,"route":`${departure}->${destination}`}
    console.log(JSON.stringify(ticket))
    fetch("../admin-panel", {
        method: 'POST',
        headers: {"ContentType": "application/json"},
        body: JSON.stringify(ticket),
        credentials:'include'
    })
        .then(res => {
            if (res.ok){
                alert.innerHTML = "<h3 style='color: green'>Ticket Successfully Added</h3>"
                form.reset()
            }else if (res.status === 400){
                alert.innerHTML = "<h3 style='color: red'>This Time is Full For Airplane TakeOff!</h3>"
            }
        })
        .catch(err => {
            console.log(err.message)
        })


}