const loginForm = document.querySelector("#loginForm");
const emailInput = document.querySelector("#emailInput");
const passwordInput = document.querySelector("#passwordInput");
const rememberInput = document.querySelector("#rememberInput");
const loginMessage = document.querySelector("#loginMessage");
const loginSubmit = document.querySelector("#loginSubmit");
const toast = document.querySelector("#toast");
const LOGIN_API_URL = "http://localhost:8080/api/auth/login";
const rememberedEmail = localStorage.getItem("rubyUserEmail");
const signupMessage = localStorage.getItem("rubySignupMessage");

if (rememberedEmail) {
  emailInput.value = rememberedEmail;
  rememberInput.checked = true;
}

if (signupMessage) {
  loginMessage.textContent = signupMessage;
  loginMessage.classList.remove("is-error");
  localStorage.removeItem("rubySignupMessage");
  showToast("Signup complete. Please log in.");
}

if (loginForm) {
  loginForm.addEventListener("submit", async (event) => {
    event.preventDefault();

    const email = emailInput.value.trim();
    const password = passwordInput.value.trim();

    if (!email || !password) {
      loginMessage.textContent = "Please fill in both email and password.";
      loginMessage.classList.add("is-error");
      return;
    }

    if (!email.includes("@")) {
      loginMessage.textContent = "Please enter a valid email address.";
      loginMessage.classList.add("is-error");
      return;
    }

    loginMessage.classList.remove("is-error");
    loginMessage.textContent = "Signing you in...";
    loginSubmit.disabled = true;

    try {
      const response = await fetch(LOGIN_API_URL, {
        method: "POST",
        headers: {
          "Content-Type": "application/json"
        },
        body: JSON.stringify({ email, password })
      });

      const data = await response.json().catch(() => ({}));

      if (!response.ok) {
        throw new Error(data.message || data.detail || "Login failed.");
      }

      if (rememberInput.checked) {
        localStorage.setItem("rubyUserEmail", data.email);
        localStorage.setItem("rubyUserName", data.name);
        sessionStorage.removeItem("rubyUserEmail");
        sessionStorage.removeItem("rubyUserName");
      } else {
        localStorage.removeItem("rubyUserEmail");
        localStorage.removeItem("rubyUserName");
        sessionStorage.setItem("rubyUserEmail", data.email);
        sessionStorage.setItem("rubyUserName", data.name);
      }

      loginMessage.textContent = `${data.message} Welcome, ${data.name}. Redirecting...`;
      setTimeout(() => {
        window.location.href = "./index.html";
      }, 900);
    } catch (error) {
      if (error instanceof TypeError) {
        loginMessage.textContent = "Cannot reach the backend. Start Spring Boot on http://localhost:8080 and try again.";
      } else {
        loginMessage.textContent = error.message || "Could not reach the backend.";
      }
      loginMessage.classList.add("is-error");
    } finally {
      loginSubmit.disabled = false;
    }
  });
}

function showToast(message) {
  if (!toast) {
    return;
  }

  toast.textContent = message;
  toast.hidden = false;
  toast.classList.add("is-visible");

  setTimeout(() => {
    toast.classList.remove("is-visible");
    toast.hidden = true;
  }, 2200);
}
