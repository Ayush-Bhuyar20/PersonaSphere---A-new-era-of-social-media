import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import authService from '../../services/authService';
import { FcGoogle } from 'react-icons/fc';

const LoginForm = ({ onSwitchToSignup }) => {
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [error, setError] = useState('');
  const navigate = useNavigate();

  const handleLogin = async (e) => {
    e.preventDefault();
    setError('');

    try {
      await authService.login(email, password);
      navigate('/home'); // Redirect to home on success
    } catch (err) {
      setError(err.message);
    }
  };

  return (
    <div className="login-form-card">
      <h2 className="form-title">Login to your Account</h2>

      <a href="http://localhost:8080/oauth2/authorization/google" className="google-signin-link">
        <button className="google-signin-btn">
          <FcGoogle className="google-icon" />
          <span>Sign in with Google</span>
        </button>
      </a>
      
      <div className="separator">OR</div>

      <form className="login-form" onSubmit={handleLogin}>
        <input
          type="email"
          placeholder="Email"
          value={email}
          onChange={(e) => setEmail(e.target.value)}
          required
        />
        <input
          type="password"
          placeholder="Password"
          value={password}
          onChange={(e) => setPassword(e.target.value)}
          required
        />
        {error && <p className="error-message">{error}</p>}
        <button type="submit">Log In</button>
      </form>

      <a href="#" className="forgot-password-link">Forgot password?</a>
    </div>
  );
};

export default LoginForm;

