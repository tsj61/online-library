package com.example.online_library;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@AutoConfigureMockMvc
@SpringBootTest
class BookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private BookService bookService;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void shouldSuccessCreateBook() throws Exception {
        Book book = new Book(
                null,
                "Test-name",
                "Test-author",
                2026,
                100,
                6000
        );

        String jsonBook = objectMapper.writeValueAsString(book);
        String createdBookJson = mockMvc.perform(post("/books")
                                                         .contentType(MediaType.APPLICATION_JSON)
                                                         .content(jsonBook)
                )
                .andExpect(status().is(201))
                .andReturn()
                .getResponse()
                .getContentAsString();

        Book createdBook = objectMapper.readValue(createdBookJson, Book.class);
        Assertions.assertEquals(book.name(), createdBook.name());
        Assertions.assertNotNull(createdBook.id());
    }

    @Test
    void shouldNotCreateBookWhenRequestNotValid() throws Exception {
        Book book = new Book(
                null,
                null,
                "Test-author",
                2026,
                100,
                6000
        );

        String jsonBook = objectMapper.writeValueAsString(book);
        mockMvc.perform(post("/books")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(jsonBook)
                )
                .andExpect(status().is(400));
    }

    @Test
    void shouldSuccessGetBookById() throws Exception {
        Book book = new Book(
                null,
                "Test-name",
                "Test-author",
                2026,
                100,
                6000
        );

        book = bookService.create(book);

        String foundBookJson = mockMvc.perform(get("/books/{id}", book.id())
                                                       .contentType(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isFound())
                .andReturn()
                .getResponse()
                .getContentAsString();

        Book foundBook = objectMapper.readValue(foundBookJson, Book.class);
        org.assertj.core.api.Assertions.assertThat(book)
                .usingRecursiveComparison()
                .isEqualTo(foundBook);
    }

    @Test
    void shouldNotGetBookByIdWhenBookNotPresent() throws Exception {
        mockMvc.perform(get("/books/{id}", Integer.MAX_VALUE)
                                .contentType(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().is(404))
                .andReturn()
                .getResponse()
                .getContentAsString();
    }
}