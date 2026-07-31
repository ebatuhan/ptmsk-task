package com.batu.ptmk_task.dto;

import java.time.Instant;
import java.util.UUID;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record WorkRequestCreateDTO(
        @Schema(description = "Идентификатор автора") @NotNull UUID authorId,
        @Schema(description = "Идентификатор исполнителя") @NotNull UUID assigneeId,
        @Schema(description = "Описание заявки") @NotBlank @Size(max = 500) String description,
        @Schema(description = "Срок выполнения") @NotNull @Future Instant dueAt

) {
    @AssertTrue(message = "Author and assignee must be different")
    public boolean isAssignmentValid() {
        return authorId == null
                || assigneeId == null
                || !authorId.equals(assigneeId);
    }
}
