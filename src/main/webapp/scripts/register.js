const username = document.getElementById("user");

const usernameDiv = document.getElementById("user-div");


const pass = document.getElementById("pass");

const passDiv = document.getElementById("pass-div");


const c_pass = document.getElementById("c-pass");

const c_passDiv = document.getElementById("c-pass-div");
const form = document.getElementById("form");

let userBool = true;
let c_passBool = true;

const submit = document.getElementById("submit");

username.addEventListener("change", async function () {
    if (username.value.toString().includes(" ")) {
        usernameDiv.innerHTML = "<h3 style='color: red'>Space Not Allowed</h3>";
        username.style.borderColor = "red";
        submit.disabled = true;
        userBool = false;
    } else if (username.value.trim().length < 3) {
        usernameDiv.innerHTML = "<h3 style='color: red'>Minimum 3 Characters</h3>";
        username.style.borderColor = "red";
        submit.disabled = true;
        userBool = false;
    } else {
        const res = await fetch(`../register?username=${username.value.trim()}`, {
            method: 'HEAD'
        })
        if (res.status === 200) {
            usernameDiv.innerHTML = "<h3 style='color: red'>Username Already Exist</h3>";
            username.style.borderColor = "red";
            submit.disabled = true;
            userBool = false;
        } else if (res.status === 404) {
            usernameDiv.innerHTML = "";
            if (c_passBool) {
                submit.disabled = false;
            }
            userBool = true;
            username.style.borderColor = "lightgray";
        } else {
            usernameDiv.innerHTML = "<h3 style='color: red'>Server Connection Lost</h3>";
            username.style.borderColor = "red";
            submit.disabled = true;
            userBool = false;
        }

    }
})
c_pass.addEventListener("change",passCheck)
pass.addEventListener("change",passCheck)

function passCheck () {
    if (c_pass.value !== pass.value) {
        c_passDiv.innerHTML = "<h3 style='color: red'>Not Match with Password</h3>";
        c_pass.style.borderColor = "red";
        submit.disabled = true;
        c_passBool = false;
    } else {
        c_passDiv.innerHTML = "";
        c_pass.style.borderColor = "lightgray";
        if (userBool) {
            submit.disabled = false;
        }
        c_passBool = true;
    }
}