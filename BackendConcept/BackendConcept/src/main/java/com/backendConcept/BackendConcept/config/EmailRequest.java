package com.backendConcept.BackendConcept.config;

public record EmailRequest(
        String to,
        String subject,
        String body
) {
}
