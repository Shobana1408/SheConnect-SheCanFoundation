function setError(elementId, message) {
    document.getElementById(elementId).innerText = message;
}

function clearError(elementId) {
    document.getElementById(elementId).innerText = "";
}

function isValidEmail(email) {
    const emailPattern = /^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$/;
    return emailPattern.test(email);
}

function isValidPhone(phone) {
    const phonePattern = /^[6-9][0-9]{9}$/;
    return phonePattern.test(phone);
}

/* ---------------- REQUEST FORM VALIDATION ---------------- */

function validateRequestForm() {
    let isValid = true;

    const name = document.getElementById("name").value.trim();
    const email = document.getElementById("email").value.trim();
    const phone = document.getElementById("phone").value.trim();
    const category = document.getElementById("category").value.trim();
    const message = document.getElementById("message").value.trim();

    clearError("nameError");
    clearError("emailError");
    clearError("phoneError");
    clearError("categoryError");
    clearError("messageError");

    if (name === "") {
        setError("nameError", "Full name is required.");
        isValid = false;
    } else if (name.length < 3) {
        setError("nameError", "Name must be at least 3 characters long.");
        isValid = false;
    }

    if (email === "") {
        setError("emailError", "Email address is required.");
        isValid = false;
    } else if (!isValidEmail(email)) {
        setError("emailError", "Enter a valid email address.");
        isValid = false;
    }

    if (phone === "") {
        setError("phoneError", "Phone number is required.");
        isValid = false;
    } else if (!isValidPhone(phone)) {
        setError("phoneError", "Enter a valid 10-digit Indian phone number.");
        isValid = false;
    }

    if (category === "") {
        setError("categoryError", "Please select a request category.");
        isValid = false;
    }

    if (message === "") {
        setError("messageError", "Message is required.");
        isValid = false;
    } else if (message.length < 10) {
        setError("messageError", "Message must be at least 10 characters long.");
        isValid = false;
    }

    return isValid;
}

/* ---------------- ADMIN LOGIN VALIDATION ---------------- */

function validateAdminLogin() {
    let isValid = true;

    const username = document.getElementById("username").value.trim();
    const password = document.getElementById("password").value.trim();

    clearError("usernameError");
    clearError("passwordError");

    if (username === "") {
        setError("usernameError", "Username is required.");
        isValid = false;
    }

    if (password === "") {
        setError("passwordError", "Password is required.");
        isValid = false;
    }

    return isValid;
}

function validateAdminRegister() {
    let isValid = true;

    const username = document.getElementById("username").value.trim();
    const password = document.getElementById("password").value.trim();
    const confirmPassword = document.getElementById("confirmPassword").value.trim();

    clearError("usernameError");
    clearError("passwordError");
    clearError("confirmPasswordError");

    if (username === "") {
        setError("usernameError", "Username is required.");
        isValid = false;
    } else if (username.length < 4) {
        setError("usernameError", "Username must be at least 4 characters.");
        isValid = false;
    }

    if (password === "") {
        setError("passwordError", "Password is required.");
        isValid = false;
    } else if (password.length < 6) {
        setError("passwordError", "Password must be at least 6 characters.");
        isValid = false;
    }

    if (confirmPassword === "") {
        setError("confirmPasswordError", "Confirm password is required.");
        isValid = false;
    } else if (password !== confirmPassword) {
        setError("confirmPasswordError", "Passwords do not match.");
        isValid = false;
    }

    return isValid;
}
/* ---------------- CLEAR ERRORS WHILE TYPING ---------------- */

document.addEventListener("DOMContentLoaded", function () {
    const fields = [
        { input: "name", error: "nameError" },
        { input: "email", error: "emailError" },
        { input: "phone", error: "phoneError" },
        { input: "category", error: "categoryError" },
        { input: "message", error: "messageError" },
        { input: "username", error: "usernameError" },
        { input: "password", error: "passwordError" },
		{ input: "confirmPassword", error: "confirmPasswordError" }
    ];

    fields.forEach(function (field) {
        const inputElement = document.getElementById(field.input);
        const errorElement = document.getElementById(field.error);

        if (inputElement && errorElement) {
            inputElement.addEventListener("input", function () {
                errorElement.innerText = "";
            });

            inputElement.addEventListener("change", function () {
                errorElement.innerText = "";
            });
        }
    });
});