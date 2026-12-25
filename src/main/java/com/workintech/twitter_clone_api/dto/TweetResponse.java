package com.workintech.twitter_clone_api.dto;

import java.util.List;

// One tweet in the feed, with everything the frontend needs to draw it
public record TweetResponse(Integer id,
                            String content,
                            Integer userId,
                            String author,
                            long likeCount,
                            boolean liked,
                            long retweetCount,
                            Integer myRetweetId,
                            List<CommentResponse> comments) {
}
