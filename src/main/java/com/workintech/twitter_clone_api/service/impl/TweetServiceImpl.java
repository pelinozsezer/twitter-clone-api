package com.workintech.twitter_clone_api.service.impl;

import com.workintech.twitter_clone_api.dto.CommentResponse;
import com.workintech.twitter_clone_api.dto.TweetRequest;
import com.workintech.twitter_clone_api.dto.TweetResponse;
import com.workintech.twitter_clone_api.dto.TweetUpdateRequest;
import com.workintech.twitter_clone_api.entity.Retweet;
import com.workintech.twitter_clone_api.entity.Tweet;
import com.workintech.twitter_clone_api.entity.User;
import com.workintech.twitter_clone_api.exception.ResourceNotFoundException;
import com.workintech.twitter_clone_api.repository.CommentRepository;
import com.workintech.twitter_clone_api.repository.LikeRepository;
import com.workintech.twitter_clone_api.repository.RetweetRepository;
import com.workintech.twitter_clone_api.repository.TweetRepository;
import com.workintech.twitter_clone_api.repository.UserRepository;
import com.workintech.twitter_clone_api.service.TweetService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TweetServiceImpl implements TweetService {

    private final TweetRepository tweetRepository;
    private final UserRepository userRepository;
    private final CommentRepository commentRepository;
    private final LikeRepository likeRepository;
    private final RetweetRepository retweetRepository;

    @Override
    public Tweet createTweet(TweetRequest tweetRequest) {
        User user = userRepository.findById(tweetRequest.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + tweetRequest.getUserId()));

        Tweet tweet = new Tweet();
        tweet.setContent(tweetRequest.getContent());
        tweet.setUser(user);

        return tweetRepository.save(tweet);
    }

    @Override
    public List<TweetResponse> getFeed(User currentUser) {
        return tweetRepository.findAll(Sort.by(Sort.Direction.DESC, "id")).stream()
                .map(tweet -> toResponse(tweet, currentUser))
                .toList();
    }

    private TweetResponse toResponse(Tweet tweet, User currentUser) {
        List<CommentResponse> comments = commentRepository.findByTweetOrderById(tweet).stream()
                .map(comment -> new CommentResponse(comment.getId(), comment.getContent(),
                        comment.getUser().getId(), comment.getUser().getUsername()))
                .toList();

        return new TweetResponse(
                tweet.getId(),
                tweet.getContent(),
                tweet.getUser().getId(),
                tweet.getUser().getUsername(),
                likeRepository.countByTweet(tweet),
                likeRepository.existsByUserAndTweet(currentUser, tweet),
                retweetRepository.countByTweet(tweet),
                retweetRepository.findByUserAndTweet(currentUser, tweet).map(Retweet::getId).orElse(null),
                comments);
    }

    @Override
    public List<Tweet> getTweetsByUserId(Integer userId) {
        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("User not found with id: " + userId);
        }
        return tweetRepository.findByUserId(userId);
    }

    @Override
    public Tweet getTweetById(Integer id) {
        return tweetRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tweet not found with id: " + id));
    }

    @Override
    public Tweet updateTweet(Integer id, TweetUpdateRequest updateRequest) {
        Tweet tweet = tweetRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tweet not found with id: " + id));

        tweet.setContent(updateRequest.getContent());
        return tweetRepository.save(tweet);
    }

    @Override
    @Transactional
    public void deleteTweet(Integer tweetId) {
        Tweet tweet = tweetRepository.findById(tweetId)
                .orElseThrow(() -> new ResourceNotFoundException("Tweet not found with id: " + tweetId));

        // Comments, likes and retweets reference the tweet, so they go first
        commentRepository.deleteByTweet(tweet);
        likeRepository.deleteByTweet(tweet);
        retweetRepository.deleteByTweet(tweet);
        tweetRepository.delete(tweet);
    }

}
