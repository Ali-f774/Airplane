const company = document.getElementById("company")
const take = document.getElementById("take")
const land = document.getElementById("land")
const price = document.getElementById("price")
const stock = document.getElementById("stock")
const tbody = document.getElementById("tbody")

const departure = document.getElementById("departure").value
const destination = document.getElementById("destination").value

let c_asc = true;
let t_asc = true;
let l_asc = true;
let p_asc = true;
let s_asc = true;



company.addEventListener("click",function (){
    fetchData("companyName",c_asc)
})
take.addEventListener("click",function (){
    fetchData("departureTime",t_asc)
})
land.addEventListener("click",function (){
    fetchData("destinationTime",l_asc)
})
price.addEventListener("click",function (){
    fetchData("price",p_asc)
})
stock.addEventListener("click",function (){
    fetchData("quantity",s_asc)
})

function fetchData (columnName,asc){
    tbody.innerHTML = "";
    const dto = {departure,destination,columnName,asc}

    fetch("./tickets",{
        method:'POST',
        headers:{"ContentType":"application/json"},
        body:JSON.stringify(dto),
        credentials:'include'
    }).then(res => res.json())
        .then(tickets => {
            tickets.forEach(t => {
                const row = document.createElement("tr");
                row.innerHTML = `
                    <td>${departure}->${destination}</td>
                    <td>${t.companyName}</td>
                    <td>${t.departureTime.toString().replace("T"," ")}</td>
                    <td>${t.destinationTime.toString().replace("T"," ")}</td>
                    <td>${t.price}</td>
                    <td>${t.quantity}</td>
                `;
                tbody.appendChild(row);
            })

        })
        .catch(err => {
            console.log(err.message)
        })
    switch (columnName){
        case "companyName":
            c_asc = !c_asc;
            t_asc = true;
            l_asc = true;
            p_asc = true;
            s_asc = true;
            break;
        case "departureTime":
            c_asc = true;
            t_asc = !t_asc;
            l_asc = true;
            p_asc = true;
            s_asc = true;
            break;
        case "destinationTime":
            c_asc = true;
            t_asc = true;
            l_asc = !l_asc;
            p_asc = true;
            s_asc = true;
            break;
        case "price":
            c_asc = true;
            t_asc = true;
            l_asc = true;
            p_asc = !p_asc;
            s_asc = true;
            break;
        case "quantity":
            c_asc = true;
            t_asc = true;
            l_asc = true;
            p_asc = true;
            s_asc = !s_asc;
            break;
    }
}