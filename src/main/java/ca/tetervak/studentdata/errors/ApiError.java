package ca.tetervak.studentdata.errors;

public record ApiError(
        int status,
        String error,
        String message
){}
