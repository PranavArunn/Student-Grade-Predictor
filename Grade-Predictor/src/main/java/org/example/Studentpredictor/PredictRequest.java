package org.example.Studentpredictor;

import jakarta.validation.constraints.*;

public record PredictRequest(
        @NotNull @Min(0) @Max(168) Double studyHours,
        @NotNull @Min(0) @Max(100) Double attendance,
        @NotNull @Min(0) @Max(10) Double participation) {
}


