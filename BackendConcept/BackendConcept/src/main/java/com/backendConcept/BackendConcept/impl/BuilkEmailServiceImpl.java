package com.backendConcept.BackendConcept.impl;

import java.util.List;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.backendConcept.BackendConcept.config.EmailRequest;
import com.backendConcept.BackendConcept.services.BulkEmailService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class BuilkEmailServiceImpl implements BulkEmailService {

    private final RedisTemplate<String, Object> redisTemplate;
    private static final String EMAIL_QUEUE = "email_queue";

    @Override
    public void sendBulkEmails(List<EmailRequest> emailRequests) {
        // directly email ko send nhi karna hai
        for (EmailRequest emailRequest : emailRequests) {
            pushEmailToQueue(emailRequest);
        }
    }

    @Override
    public void pushEmailToQueue(EmailRequest emailRequest) {
        redisTemplate.opsForList().rightPush(EMAIL_QUEUE, emailRequest);
    }

    @Override
    @Scheduled(fixedDelay = 2000)
    public void consumeEmailsFromQueue() {
        // get the email from queue and send it.
        EmailRequest emailRequest = (EmailRequest) redisTemplate.opsForList().leftPop(EMAIL_QUEUE);
        log.info("current to consume email from queue {}", Thread.currentThread().getName());
        if (emailRequest != null) {
            try {
                sendEmail(emailRequest);
            } catch (Exception e) {
                // retry mechanism
                e.printStackTrace();
            }
        }
    }

    // method to send emails
    @Override
    public void sendEmail(EmailRequest emailRequest) throws InterruptedException {
        System.out.println("sending email");
        Thread.sleep(1000);
        System.out.println("send");
    }
}
