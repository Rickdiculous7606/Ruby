const signupForm = document.querySelector("#signupForm");
const nameInput = document.querySelector("#nameInput");
const signupEmailInput = document.querySelector("#signupEmailInput");
const signupPasswordInput = document.querySelector("#signupPasswordInput");
const confirmPasswordInput = document.querySelector("#confirmPasswordInput");
const signupSubmit = document.querySelector("#signupSubmit");
const signupMessage = document.querySelector("#signupMessage");
const toast = document.querySelector("#toast");
const REGISTER_API_URL = "http://localhost:8080/api/auth/register";

if (signupForm) {
  signupForm.addEventListener("submit", async (event) => {
    event.preventDefault();

    const name = nameInput.value.trim();
    const email = signupEmailInput.value.trim();
    const password = signupPasswordInput.value.trim();
    const confirmPassword = confirmPasswordInput.value.trim();

    if (!name || !email || !password || !confirmPassword) {
      showError("Please fill in all the fields.");
      return;
    }

    if (!email.includes("@")) {
      showError("Please enter a valid email address.");
      return;
    }

    if (password.length < 6) {
      showError("Password must be at least 6 characters.");
      return;
    }

    if (password !== confirmPassword) {
      showError("Passwords do not match.");
      return;
    }

    signupMessage.classList.remove("is-error");
    signupMessage.textContent = "Creating your account...";
    signupSubmit.disabled = true;

    try {
      const response = await fetch(REGISTER_API_URL, {
        method: "POST",
        headers: {
          "Content-Type": "application/json"
        },
        body: JSON.stringify({ name, email, password })
      });

      const data = await response.json().catch(() => ({}));

      if (!response.ok) {
        throw new Error(data.message || data.detail || "Could not create account.");
      }

      localStorage.setItem("rubyUserEmail", data.email);
      localStorage.setItem("rubySignupMessage", `${data.message}. Please log in to continue.`);
      showToast("Account created successfully");
      setTimeout(() => {
        window.location.href = "./login.html";
      }, 1200);
    } catch (error) {
      if (error instanceof TypeError) {
        showError("Cannot reach the backend. Start Spring Boot on http://localhost:8080 and try again.");
      } else {
        showError(error.message || "Could not reach the backend.");
      }
    } finally {
      window.setTimeout(() => {
        signupSubmit.disabled = false;
      }, 1200);
    }
  });
}

function showError(message) {
  signupMessage.textContent = message;
  signupMessage.classList.add("is-error");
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
  }, 1000);
}
