function validateForm(form) {
  // username can contain letters, numbers and underscores
  if (!/^[A-Za-z0-9_]{3,20}$/.test(form.username.value)) {
    alert("Username: 3-20 letters, numbers or _");
    return false;
  }
  if (form.password.value.length < 6) {
    alert("Password must be at least 6 characters");
    return false;
  }
  return true;
}
