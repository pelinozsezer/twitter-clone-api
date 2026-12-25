package com.workintech.twitter_clone_api.service;

import com.workintech.twitter_clone_api.entity.Tweet;
import com.workintech.twitter_clone_api.exception.ResourceNotFoundException;
import com.workintech.twitter_clone_api.repository.CommentRepository;
import com.workintech.twitter_clone_api.repository.LikeRepository;
import com.workintech.twitter_clone_api.repository.RetweetRepository;
import com.workintech.twitter_clone_api.repository.TweetRepository;
import com.workintech.twitter_clone_api.repository.UserRepository;
import com.workintech.twitter_clone_api.service.impl.TweetServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InOrder;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TweetServiceTest {

    @Mock
    private TweetRepository tweetRepository;
    @Mock
    private UserRepository userRepository;
    @Mock
    private CommentRepository commentRepository;
    @Mock
    private LikeRepository likeRepository;
    @Mock
    private RetweetRepository retweetRepository;
    @InjectMocks
    private TweetServiceImpl tweetService;

    @Test
    void deleteTweetRemovesRelatedRowsFirst() {
        Tweet tweet = new Tweet();
        when(tweetRepository.findById(1)).thenReturn(Optional.of(tweet));

        tweetService.deleteTweet(1);

        InOrder order = inOrder(commentRepository, likeRepository, retweetRepository, tweetRepository);
        order.verify(commentRepository).deleteByTweet(tweet);
        order.verify(likeRepository).deleteByTweet(tweet);
        order.verify(retweetRepository).deleteByTweet(tweet);
        order.verify(tweetRepository).delete(tweet);
    }

    @Test
    void getTweetByIdThrowsWhenMissing() {
        when(tweetRepository.findById(1)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> tweetService.getTweetById(1));
    }
}
