const API_URL_LOGIN = "http://localhost:8080/api/auth";

async function loginUser(loginDto) {
    try {
        const response  = await fetch(`${API_URL_LOGIN}/auth_login_session`, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(loginDto),
            credentials: "include"
        });

        if (response.ok){
            alert("Login successful!");
            window.location.href = "index.html";
        }
        else {
            alert("Login failed. Please check your credentials.");
        }
    }
    catch(error) {
        console.error("Login error:", error);
    }
}

document.getElementById("loginForm").addEventListener("submit", function(e) {
    e.preventDefault();

    const loginDto = {
        username: document.getElementById("username").value,
        password: document.getElementById("password").value
    };

    loginUser(loginDto);
});

