package com.workintech.twitter_clone_api.repository;

import com.workintech.twitter_clone_api.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import com.workintech.twitter_clone_api.entity.Tweet;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Integer> {
    List<Comment> findByTweetOrderById(Tweet tweet);
    void deleteByTweet(Tweet tweet);
}
