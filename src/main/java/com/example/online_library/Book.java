package com.example.online_library;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record Book(

        @Null
        Long id,

        @Size(max = 30)
        @NotBlank
        String name,

        @Size(max = 30)
        @NotBlank
        @JsonProperty("author")
        String authorName,

        @Min(0)
        @NotNull
        @JsonProperty("pubYear")
        Integer publicationYear,

        @Min(1)
        @Max(10000)
        @NotNull
        @JsonProperty("pageNum")
        Integer pageNumber,

        @NotNull
        @Min(0)
        @Max(100000)
        Integer cost
) {
}
