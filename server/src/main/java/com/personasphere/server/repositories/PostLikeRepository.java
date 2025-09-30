package com.personasphere.server.repositories;

import com.personasphere.server.models.PostLike;
import com.personasphere.server.models.Post;
import com.personasphere.server.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PostLikeRepository extends JpaRepository<PostLike, Long> {
    Optional<PostLike> findByUserAndPost(User user, Post post);
}