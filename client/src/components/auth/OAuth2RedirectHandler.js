import React, { useEffect } from 'react';
import { useLocation, useNavigate } from 'react-router-dom';

const OAuth2RedirectHandler = () => {
    const location = useLocation();
    const navigate = useNavigate();

    useEffect(() => {
        const params = new URLSearchParams(location.search);
        const token = params.get('token');

        if (token) {
            localStorage.setItem('userToken', token);
            // After successful Google login, redirect to the home page
            navigate('/home');
        } else {
            // If there's an error or no token, go back to the login page
            navigate('/');
        }
    }, [location, navigate]);

    return <div>Loading...</div>;
};

export default OAuth2RedirectHandler;
