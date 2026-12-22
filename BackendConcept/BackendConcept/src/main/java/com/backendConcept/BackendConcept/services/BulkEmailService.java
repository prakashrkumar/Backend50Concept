package com.backendConcept.BackendConcept.services;

import java.util.List;

import com.backendConcept.BackendConcept.config.EmailRequest;

public interface BulkEmailService {

    public void sendBulkEmails(List<EmailRequest> emailRequests);

    public void pushEmailToQueue(EmailRequest emailRequest);

    public void consumeEmailsFromQueue();

    public void sendEmail(EmailRequest emailRequest) throws InterruptedException;
}
