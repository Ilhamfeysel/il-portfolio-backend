package com.ilham.portfolio.service;

import com.ilham.portfolio.dto.CVRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.util.List;
import java.util.Map;

@Service
public class CVRequestService {

    private final RestClient restClient;
    private final String apiKey;
    private final String senderEmail;
    private final String notificationEmail;

    public CVRequestService(
            @Value("${portfolio.resend.api-key}") String apiKey,
            @Value("${portfolio.resend.sender-email}") String senderEmail,
            @Value("${portfolio.cv.notification-email}") String notificationEmail) {

        this.apiKey = apiKey;
        this.senderEmail = senderEmail;
        this.notificationEmail = notificationEmail;

        SimpleClientHttpRequestFactory requestFactory =
                new SimpleClientHttpRequestFactory();

        requestFactory.setConnectTimeout(5000);
        requestFactory.setReadTimeout(5000);

        this.restClient = RestClient.builder()
                .baseUrl("https://api.resend.com")
                .requestFactory(requestFactory)
                .build();
    }

    public void processRequest(CVRequest request) {

        if (apiKey.isBlank()) {
            throw new CVEmailException(
                    "Resend API key is not configured",
                    new IllegalStateException("Missing RESEND_API_KEY")
            );
        }

        String emailText = """
                Someone has requested your CV.

                Name: %s
                Email: %s
                Company: %s

                Message:
                %s
                """.formatted(
                request.fullName(),
                request.email(),
                request.company() == null ? "" : request.company(),
                request.message() == null ? "" : request.message()
        );

        Map<String, Object> emailBody = Map.of(
                "from", senderEmail,
                "to", List.of(notificationEmail),
                "subject", "New CV Request - Portfolio",
                "text", emailText,
                "reply_to", request.email()
        );

        try {
            restClient.post()
                    .uri("/emails")
                    .headers(headers -> headers.setBearerAuth(apiKey))
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(emailBody)
                    .retrieve()
                    .toBodilessEntity();

        } catch (RestClientException exception) {
            throw new CVEmailException(
                    "Unable to send CV request notification",
                    exception
            );
        }
    }
}