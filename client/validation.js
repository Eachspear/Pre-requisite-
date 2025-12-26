function validateForm() {

    let name = document.getElementById("name").value;
    let age = document.getElementById("age").value;
    let password = document.getElementById("password").value;

    if (name.length < 3) {
        alert("Name must be at least 3 characters long");
        return false;
    }

    if (age < 18) {
        alert("Age must be 18 or above");
        return false;
    }

    if (password.length < 6) {
        alert("Password must be at least 6 characters");
        return false;
    }

    alert("Form submitted successfully");
    return true;
}
