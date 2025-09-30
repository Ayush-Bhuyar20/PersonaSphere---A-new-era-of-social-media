const API_URL = 'http://localhost:8080/api/auth/';

const login = async (email, password) => {
  const response = await fetch(API_URL + 'login', {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
    },
    body: JSON.stringify({ email, password }),
  });

  if (response.ok) {
    const data = await response.text(); // The JWT is returned as plain text
    // Store the JWT in the browser's local storage for future use
    localStorage.setItem('userToken', data);
    return data;
  } else {
    // Handle login errors (e.g., wrong password)
    const errorData = await response.json();
    throw new Error(errorData.message || 'Login failed');
  }
};

const register = async (username, email, password) => {
  const response = await fetch(API_URL + 'register', {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
    },
    body: JSON.stringify({ username, email, password }),
  });

  if (response.ok) {
    const data = await response.json();
    return data;
  } else {
    // Try to get a specific error message from the backend
    const errorText = await response.text();
    throw new Error(errorText);
  }
};

const authService = {
  login,
  register,
};

export default authService;
