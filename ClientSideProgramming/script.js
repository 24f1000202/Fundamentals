// dom access using id and es6 const
const form = document.getElementById('registerForm');
const success = document.getElementById('success');

// no future dates allowed
form.dob.max = new Date().toISOString().split('T')[0];

// object of arrow functions with one check per field
const rules = {
  // regular expression and ternary operator
  fullName: v => /^[A-Za-z ]{3,}$/.test(v.trim()) ? '' : 'Enter at least 3 letters (letters and spaces only).',
  email: v => /^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(v) ? '' : 'Enter a valid email address.',
  phone: v => /^[6-9]\d{9}$/.test(v) ? '' : 'Enter a 10-digit number starting with 6 to 9.',
  dob: v => v && v <= form.dob.max ? '' : 'Choose a valid date of birth.',
  gender: v => v ? '' : 'Select your gender.',
  degree: v => v ? '' : 'Select your degree.',
  year: v => v >= 2020 && v <= 2027 ? '' : 'Enter a year from 2020 to 2027.',
  // password needs a letter and a number
  password: v => /^(?=.*[A-Za-z])(?=.*\d).{8,}$/.test(v) ? '' : 'Use 8+ characters with letters and numbers.',
  // both passwords must match
  confirm: v => v && v === form.password.value ? '' : 'Passwords do not match.',
  terms: () => form.terms.checked ? '' : 'Please tick the box to continue.'
};

// function to show or clear an error
const showError = (name, message) => {
  const field = form.querySelector(`[name="${name}"]`);
  const group = field.closest('.form-group');
  let error = group.querySelector('.error');

  // create the error element only once
  if (!error) {
    error = document.createElement('span');
    error.className = 'error';
    group.appendChild(error);
  }
  // dom manipulation
  error.textContent = message;
  group.classList.toggle('invalid', message !== '');
};

// event handling on submit
form.addEventListener('submit', event => {
  // stop page reload as there is no server yet
  event.preventDefault();
  let isValid = true;

  // es6 for of loop with destructuring
  for (const [name, check] of Object.entries(rules)) {
    const message = check(form.elements[name].value);
    showError(name, message);
    if (message) isValid = false;
  }

  // show success only if all fields pass
  success.classList.toggle('hidden', !isValid);
  if (isValid) {
    // es6 template literal
    success.textContent = `Thank you, ${form.fullName.value.trim()}! Your registration is complete.`;
    form.reset();
    window.scrollTo(0, 0);
  }
});

// clear button also removes errors
form.addEventListener('reset', () => {
  Object.keys(rules).forEach(name => showError(name, ''));
});

// hide success message when user types again
form.addEventListener('input', () => success.classList.add('hidden'));