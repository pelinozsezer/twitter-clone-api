package com.workintech.twitter_clone_api.service;

import com.workintech.twitter_clone_api.dto.LikeRequest;
import com.workintech.twitter_clone_api.entity.Tweet;
import com.workintech.twitter_clone_api.entity.User;
import com.workintech.twitter_clone_api.exception.AlreadyExistsException;
import com.workintech.twitter_clone_api.repository.LikeRepository;
import com.workintech.twitter_clone_api.repository.TweetRepository;
import com.workintech.twitter_clone_api.service.impl.LikeServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LikeServiceTest {

    @Mock
    private LikeRepository likeRepository;
    @Mock
    private TweetRepository tweetRepository;
    @InjectMocks
    private LikeServiceImpl likeService;

    @Test
    void cannotLikeTheSameTweetTwice() {
        User user = new User();
        Tweet tweet = new Tweet();
        when(tweetRepository.findById(2)).thenReturn(Optional.of(tweet));
        when(likeRepository.existsByUserAndTweet(user, tweet)).thenReturn(true);

        LikeRequest request = new LikeRequest();
        request.setTweetId(2);

        assertThrows(AlreadyExistsException.class, () -> likeService.likeTweet(request, user));
        verify(likeRepository, never()).save(any());
    }
}
