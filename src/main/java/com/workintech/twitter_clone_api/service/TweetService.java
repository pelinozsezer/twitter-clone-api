package com.workintech.twitter_clone_api.service;

import com.workintech.twitter_clone_api.dto.TweetRequest;
import com.workintech.twitter_clone_api.dto.TweetResponse;
import com.workintech.twitter_clone_api.dto.TweetUpdateRequest;
import com.workintech.twitter_clone_api.entity.Tweet;
import com.workintech.twitter_clone_api.entity.User;

import java.util.List;

public interface TweetService {
    Tweet createTweet(TweetRequest tweetRequest, User currentUser);
    List<TweetResponse> getFeed(User currentUser);
    List<Tweet> getTweetsByUserId(Integer userId);
    Tweet getTweetById(Integer id);
    Tweet updateTweet(Integer id, TweetUpdateRequest updateRequest);
    void deleteTweet(Integer tweetId);
}
