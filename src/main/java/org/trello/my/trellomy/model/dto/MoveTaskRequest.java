package org.trello.my.trellomy.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class MoveTaskRequest {

    @NotNull
    @Schema(example = "1111-aaaa-bbbb-cccc")
    String targetListId;

    @Schema(example = "3")
    Integer newPosition;
}