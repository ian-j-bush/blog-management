package com.ianjbush.blogmanagement.comments;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class CommentRepositoryTest {

    @Autowired
    CommentRepository commentRepository;

    @Test
    void testGetCommentsByBlogPostId() {
        commentRepository.getCommentsByPostId(Long.valueOf(1));
    }

    @Test
    void testGetCommentByBlogPostIdFailsWithInvalidId() {
        commentRepository.getCommentsByPostId(Long.valueOf(10));

    }
}
