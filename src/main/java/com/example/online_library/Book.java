package com.example.online_library;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record Book(Long id,
                   String name,
                   @JsonProperty("author")
                   String authorName,
                   @JsonProperty("pubYear")
                   Integer publicationYear,
                   @JsonProperty("pageNum")
                   Integer pageNumber,
                   Integer cost
) {
}
