import React, { useState, useEffect } from "react";
import { useNavigate } from "react-router-dom";
import Navbar from "../layout/Navbar";
import postService from "../../services/postService";
import "./HomePage.css"; // We will create this CSS file next
import { getPosts, likePost } from "../services/postService";

const HomePage = () => {
  const [posts, setPosts] = useState([]);
  const [error, setError] = useState("");
  const navigate = useNavigate();

  useEffect(() => {
    postService
      .getAllPosts()
      .then((data) => setPosts(data))
      .catch((error) => console.error("Error fetching posts:", error));
  }, []);

  const handleLogout = () => {
    // Clear the user's token from storage
    localStorage.removeItem("userToken");
    // Redirect to the login page
    navigate("/");
  };
  const handleLike = async (postId) => {
    try {
      await likePost(postId);
      // Update the UI immediately without a page refresh
      setPosts(
        posts.map((post) => {
          if (post.id === postId) {
            // Return a new object for the liked post with the count incremented
            return { ...post, likeCount: post.likeCount + 1 };
          }
          return post;
        })
      );
    } catch (err) {
      console.error("Failed to like the post:", err);
    }
  };

  return (
    <div className="home-page-container">
      <Navbar />
      <div className="home-content-wrapper">
        {/* Left Sidebar */}
        <aside className="left-sidebar">
          <div className="sidebar-widget">
            <h4>My Profile</h4>
            <p>Welcome back, User!</p>
          </div>
          <div className="sidebar-widget">
            <h4>Quick Links</h4>
            <ul>
              <li>
                <a href="#/">Saved Posts</a>
              </li>
              <li>
                <a href="#/">My Comments</a>
              </li>
            </ul>
          </div>
        </aside>

        {/* Main Feed (Your original code goes here) */}
        <main className="feed-container">
          {error && <p className="error-message">{error}</p>}
          <div className="post-list">
            {posts.length > 0
              ? posts.map((post) => (
                  <div key={post.id} className="post-card-home">
                    <h3>{post.title}</h3>
                    {/* This meta line correctly uses author and community names */}
                    <p className="post-meta">
                      by <strong>{post.author.username}</strong> in{" "}
                      <strong>{post.community.name}</strong>
                    </p>
                    <p className="post-content">{post.content}</p>
                    <div className="post-stats-home">
                      <span
                        className="like-button"
                        onClick={() => handleLike(post.id)}
                      >
                        👍 {post.likeCount} Likes
                      </span>
                      <span>💬 {post.commentCount} Comments</span>
                    </div>
                  </div>
                ))
              : !error && <p>No posts to show. Be the first to create one!</p>}
          </div>
        </main>

        {/* Right Sidebar */}
        <aside className="right-sidebar">
          <div className="sidebar-widget">
            <h4>Trending Communities</h4>
            <ul>
              <li>
                <a href="#">#reactdevs</a>
              </li>
              <li>
                <a href="#">#javajobs</a>
              </li>
              <li>
                <a href="#">#fullstack</a>
              </li>
            </ul>
          </div>
          <div className="sidebar-widget">
            <h4>Suggested for You</h4>
            <p>Content you might like will appear here.</p>
          </div>
        </aside>
      </div>
    </div>
  );
};

export default HomePage;
