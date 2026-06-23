document.addEventListener('DOMContentLoaded', function () {
    const form = document.getElementById('regForm');
    if (!form) return;

    const emailInput = document.getElementById('email');
    const phoneInput = document.getElementById('phone');
    const emailError = document.getElementById('emailClientError');
    const phoneError = document.getElementById('phoneClientError');

    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    const phoneRegex = /^[0-9]{10}$/;

    function validateEmail() {
        const value = emailInput.value.trim();
        const isValid = emailRegex.test(value);
        emailError.style.display = isValid ? 'none' : 'block';
        emailInput.style.borderColor = isValid ? '#d3dae3' : '#c53030';
        return isValid;
    }

    function validatePhone() {
        const value = phoneInput.value.trim();
        const isValid = phoneRegex.test(value);
        phoneError.style.display = isValid ? 'none' : 'block';
        phoneInput.style.borderColor = isValid ? '#d3dae3' : '#c53030';
        return isValid;
    }

    emailInput.addEventListener('input', validateEmail);
    emailInput.addEventListener('blur', validateEmail);

    phoneInput.addEventListener('input', function () {
        phoneInput.value = phoneInput.value.replace(/\D/g, '').slice(0, 10);
        validatePhone();
    });
    phoneInput.addEventListener('blur', validatePhone);

    form.addEventListener('submit', function (e) {
        const emailOk = validateEmail();
        const phoneOk = validatePhone();
        if (!emailOk || !phoneOk) {
            e.preventDefault();
        }
    });
});