package com.backendConcept.BackendConcept.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.backendConcept.BackendConcept.config.EmailRequest;
import com.backendConcept.BackendConcept.services.BulkEmailService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/emails")
@RequiredArgsConstructor
public class BulkEmailController {
    private  final BulkEmailService bulkEmailService;
   @PostMapping 
   public  ResponseEntity<String> sendBulkEmails(
    @RequestBody List<EmailRequest>emailRequests
   ){
this.bulkEmailService.sendBulkEmails(emailRequests);
return ResponseEntity.ok("Started sending your bulk emails");
   }
}
