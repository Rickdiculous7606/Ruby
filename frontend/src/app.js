const previewItems = [
  {
    title: "The morning felt like a question I couldn't answer",
    meta: "Morning reflection",
    done: true
  },
  {
    title: "Write the letter you'll never send",
    meta: "Unsent thoughts",
    done: false
  },
  {
    title: "What am I becoming, slowly, without noticing?",
    meta: "Evening journal",
    done: false
  }
];

const previewList = document.querySelector("#previewList");
const footerNote = document.querySelector("#footerNote");
const heroTitle = document.querySelector("#heroTitle");
const heroText = document.querySelector("#heroText");
const welcomeChip = document.querySelector("#welcomeChip");
const loginNavLink = document.querySelector("#loginNavLink");
const signupNavLink = document.querySelector("#signupNavLink");
const logoutButton = document.querySelector("#logoutButton");
const savedUserName = sessionStorage.getItem("rubyUserName") || localStorage.getItem("rubyUserName");

for (const item of previewItems) {
  const listItem = document.createElement("li");
  listItem.className = "preview-item";

  if (item.done) {
    listItem.classList.add("is-done");
  }

  const marker = document.createElement("span");
  marker.className = "preview-item__marker";
  marker.textContent = item.done ? "Written" : "Pending";

  const content = document.createElement("div");

  const title = document.createElement("h4");
  title.className = "preview-item__title";
  title.textContent = item.title;

  const meta = document.createElement("p");
  meta.className = "preview-item__meta";
  meta.textContent = item.meta;

  content.append(title, meta);
  listItem.append(marker, content);
  previewList.append(listItem);
}

if (savedUserName) {
  heroTitle.textContent = `Welcome ${savedUserName}`;
  heroText.textContent = "Your space is ready. Return to your journal, continue your reflections, and pick up where you left off.";
  welcomeChip.textContent = `Signed in as ${savedUserName}`;
  welcomeChip.hidden = false;
  loginNavLink.hidden = true;
  signupNavLink.hidden = true;
  logoutButton.hidden = false;
}

if (logoutButton) {
  logoutButton.addEventListener("click", () => {
    localStorage.removeItem("rubyUserName");
    localStorage.removeItem("rubyUserEmail");
    sessionStorage.removeItem("rubyUserName");
    sessionStorage.removeItem("rubyUserEmail");
    window.location.reload();
  });
}

footerNote.textContent = `A sanctuary for the restless mind - since ${new Date().getFullYear()}.`;
