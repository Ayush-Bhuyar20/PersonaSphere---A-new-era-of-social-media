import React from 'react';
import { NavLink, useNavigate } from 'react-router-dom';
import { FiEdit, FiUser, FiMessageSquare, FiUsers, FiLogOut } from 'react-icons/fi';
import './Navbar.css';

const Navbar = () => {
    const navigate = useNavigate();

    const handleLogout = () => {
        localStorage.removeItem('userToken');
        navigate('/'); // Redirect to the landing page on logout
    };

    return (
        <nav className="navbar">
            <div className="nav-left">
                <NavLink to="/home" className="nav-logo">PersonaSphere</NavLink>
                <button className="create-post-btn">
                    <FiEdit className="nav-icon" />
                    <span>Create Post</span>
                </button>
            </div>
            <div className="nav-right">
                <NavLink to="/my-feeds" className="nav-link">My Feeds</NavLink>
                <NavLink to="/messages" className="nav-link">Messages</NavLink>
                <NavLink to="/communities" className="nav-link">Communities</NavLink>
                <div className="user-menu">
                    <FiUser className="user-icon" />
                    <FiLogOut onClick={handleLogout} className="logout-icon" />
                </div>
            </div>
        </nav>
    );
};

export default Navbar;

