package com.ianjbush.blogmanagement.comments;

import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@WebMvcTest(CommentController.class)
@ExtendWith(MockitoExtension.class)
public class CommentControllerTest {
}
