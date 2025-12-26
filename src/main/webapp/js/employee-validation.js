document.addEventListener("DOMContentLoaded", function () {

    const ageField = document.getElementById("ageField");
    const form = document.getElementById("employeeForm");

    if (!ageField || !form) return;

    form.addEventListener("submit", function (event) {
        const age = parseInt(ageField.value);

        if (isNaN(age) || age < 18 || age > 60) {
            event.preventDefault(); // stop form submit
            alert("Age must be between 18 and 60.");
            ageField.focus();
        }
    });
});
