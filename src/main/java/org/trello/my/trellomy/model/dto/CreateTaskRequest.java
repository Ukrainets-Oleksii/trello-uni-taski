package org.trello.my.trellomy.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CreateTaskRequest {

    @NotBlank(message = "Title should not be blank")
    @Size(max = 255)
    @Schema(example = "Create a client entity")
    private String title;

    @Size(max = 10000)
    @Schema(example = "We need to create a new client entity")
    private String description;

    @NotNull(message = "List id should not be null")
    @Schema(example = "1111-sdfsdfsd-sdsdd-dsdds")
    private String listId;
}
