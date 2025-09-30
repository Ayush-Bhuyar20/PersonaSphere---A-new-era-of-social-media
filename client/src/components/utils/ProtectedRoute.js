import React from 'react';
import { Navigate, Outlet } from 'react-router-dom';

const ProtectedRoute = () => {
    // Check if the user has a token in local storage
    const token = localStorage.getItem('userToken');

    // If there's a token, show the protected page (the "Outlet").
    // If not, redirect them to the login page ("/").
    return token ? <Outlet /> : <Navigate to="/" />;
};

export default ProtectedRoute;
