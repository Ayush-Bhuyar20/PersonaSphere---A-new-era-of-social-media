const API_URL = 'http://localhost:8080/api/posts';

const getAllPosts = async () => {
    const response = await fetch(API_URL, {
        method: 'GET',
    });

    if (response.ok) {
        return await response.json();
    } else {
        throw new Error('Failed to fetch posts.');
    }
};

const postService = {
    getAllPosts,
};
export const likePost = (postId) => {
    return api.post(`/posts/${postId}/like`);
};

export default postService;
