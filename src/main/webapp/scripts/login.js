const form = document.getElementById("form")
const alert = document.getElementById("alert")
const username = document.getElementById("user")
const pass = document.getElementById("pass")


form.addEventListener("submit", addUser)

function addUser(event) {
    event.preventDefault();

    const user = username.value.trim();
    const passWord = pass.value.trim();

    if (!user || !passWord) {
        alert.innerHTML = "<h3 style='color: red'>Please Fill All Fields!</h3>"
        return;
    }
    const userObj = {"username":user, "password":passWord,"role":"USER"}
    console.log(JSON.stringify(userObj))
    fetch("../login", {
        method: 'POST',
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify(userObj)
    })
        .then(res => {
            if (!res.ok)
                throw new Error("Username Or Password is Incorrect!");
        }).then(() => {
            window.location.replace("..");
        }).catch(err => {
        alert.innerHTML = `<h3 style='color: red'>${err.message}</h3>`
    })
}