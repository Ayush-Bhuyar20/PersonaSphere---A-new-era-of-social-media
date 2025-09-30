import React, { useState, useEffect, useRef } from 'react';
// START: CORRECTED ROUTER IMPORTS
import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';
// END: CORRECTED ROUTER IMPORTS
import {
  FiUsers, FiShield, FiMessageSquare,
  FiGlobe, FiLayers, FiDatabase, FiShuffle
} from 'react-icons/fi';

import LoginForm from './components/auth/LoginForm';
import SignupForm from './components/auth/SignupForm';
import HomePage from './components/pages/HomePage';
import ProtectedRoute from './components/utils/ProtectedRoute';
import OAuth2RedirectHandler from './components/auth/OAuth2RedirectHandler';
import './App.css';


// --- Optimized Helper Components & Hooks ---

// Moved phrases array outside the component to prevent re-creation on every render
const phrases = [
  "explore your thoughts.", "build communities.", "go anonymous.",
  "chat and share.", "create and build.", "meet like-minded people."
];

const TypingEffect = () => {
  const [phraseIndex, setPhraseIndex] = useState(0);
  const [displayedText, setDisplayedText] = useState('');
  const [isDeleting, setIsDeleting] = useState(false);

  useEffect(() => {
    const handleTyping = () => {
      const currentPhrase = phrases[phraseIndex];
      if (isDeleting) {
        if (displayedText.length > 0) {
          setDisplayedText(currentPhrase.substring(0, displayedText.length - 1));
        } else {
          setIsDeleting(false);
          setPhraseIndex((prevIndex) => (prevIndex + 1) % phrases.length);
        }
      } else {
        if (displayedText.length < currentPhrase.length) {
          setDisplayedText(currentPhrase.substring(0, displayedText.length + 1));
        } else {
          setTimeout(() => setIsDeleting(true), 2000);
        }
      }
    };
    const typingSpeed = isDeleting ? 80 : 150;
    const timeout = setTimeout(handleTyping, typingSpeed);
    return () => clearTimeout(timeout);
  }, [displayedText, isDeleting, phraseIndex]);

  return (
    <span className="typing-text">
      {displayedText}
      <span className="cursor" />
    </span>
  );
};

const useScrollAnimation = (ref) => {
  useEffect(() => {
    const observer = new IntersectionObserver(
      (entries) => {
        entries.forEach((entry) => {
          if (entry.isIntersecting) {
            // Animate children of the observed element
            entry.target.childNodes.forEach((child) => {
              child.classList.add('visible');
            });
          }
        });
      },
      { threshold: 0.1 }
    );
    if (ref.current) {
        observer.observe(ref.current);
    }
    return () => {
      if (ref.current) {
        observer.unobserve(ref.current);
      }
    };
  }, [ref]);
};

const FeatureCard = ({ icon, title, description, delay }) => (
  <div className="feature-card" style={{ transitionDelay: `${delay}ms` }}>
    <div className="icon">{icon}</div>
    <h3>{title}</h3>
    <p>{description}</p>
  </div>
);

const TechIcon = ({ icon, name }) => (
  <div className="tech-icon">
    {icon}
    <span>{name}</span>
  </div>
);

const Footer = () => (
  <footer className="footer">
    <a href="#">About</a>
    <a href="#">GitHub</a>
    <a href="#">Contact Us</a>
  </footer>
);


// --- Page-Level Components ---

const LandingPage = () => {
  const featuresGridRef = useRef(null);
  useScrollAnimation(featuresGridRef);

  return (
    // We use a React Fragment <> to return multiple sections
    <>
      <main className="login-container">
        <div className="main-content">
          <LeftPanel />
          <RightPanel />
        </div>
      </main>

      <section id="about" className="about-section">
        <h2 className="section-title">What is PersonaSphere?</h2>
        <p className="section-subtitle">
          A next-generation social platform built on the freedom of choice. Engage in vibrant communities, share your thoughts, and switch to an anonymous persona anytime you wish.
        </p>

        <div className="features-grid" ref={featuresGridRef}>
          <FeatureCard icon={<FiUsers />} title="Community Driven" description="Create or join communities based on your interests. Find your people and start a conversation." delay={0} />
          <FeatureCard icon={<FiShield />} title="Dual Identity" description="Toggle between your public profile and an anonymous persona with a single click, giving you control over your privacy." delay={150} />
          <FeatureCard icon={<FiMessageSquare />} title="Engage & Interact" description="Share rich text posts, upload images, and interact with others through comments and likes." delay={300} />
        </div>

        <h2 className="section-title" style={{ marginTop: '6rem' }}>Built with Modern Technology</h2>
        <div className="tech-stack-icons">
          <TechIcon icon={<FiLayers />} name="Spring Boot" />
          <TechIcon icon={<FiShuffle />} name="React" />
          <TechIcon icon={<FiDatabase />} name="PostgreSQL" />
          <TechIcon icon={<FiShield />} name="Spring Security" />
          <TechIcon icon={<FiGlobe />} name="Docker" />
        </div>
      </section>

      <Footer />
    </>
  );
};


const LeftPanel = () => (
  <div className="left-panel">
    <h1 className="main-tagline">PersonaSphere</h1>
    <p className="sub-tagline">
      A new era of social media where you can...
      <TypingEffect />
    </p>
    {/* This link now smoothly scrolls to the #about section */}
    <a href="#about" className="get-started-link">Learn More</a>
  </div>
);

const RightPanel = () => {
  const [isLoginView, setIsLoginView] = useState(true);
  return (
    <div className="right-panel">
      {isLoginView ? (
        <LoginForm onSwitchToSignup={() => setIsLoginView(false)} />
      ) : (
        <SignupForm onSwitchToLogin={() => setIsLoginView(true)} />
      )}
      <div className="signup-card">
        {isLoginView ? (
          <p>
            Don't have an account?{' '}
            <a href="#" onClick={(e) => { e.preventDefault(); setIsLoginView(false); }}>
              Sign up
            </a>
          </p>
        ) : (
          <p>
            Already have an account?{' '}
            <a href="#" onClick={(e) => { e.preventDefault(); setIsLoginView(true); }}>
              Log In
            </a>
          </p>
        )}
      </div>
    </div>
  );
};


// --- Main App Component (Router) ---

function App() {
  return (
    <Router>
      <Routes>
        {/* Public Routes */}
        <Route path="/" element={<LandingPage />} />
        <Route path="/oauth-redirect" element={<OAuth2RedirectHandler />} />

        {/* Protected Routes */}
        <Route element={<ProtectedRoute />}>
          <Route path="/home" element={<HomePage />} />
        </Route>
      </Routes>
    </Router>
  );
}

export default App;