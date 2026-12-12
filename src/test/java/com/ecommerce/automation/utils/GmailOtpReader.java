
package com.ecommerce.automation.utils;

import com.google.api.client.auth.oauth2.Credential;
import com.google.api.client.extensions.java6.auth.oauth2.AuthorizationCodeInstalledApp;
import com.google.api.client.extensions.jetty.auth.oauth2.LocalServerReceiver;
import com.google.api.client.googleapis.auth.oauth2.GoogleAuthorizationCodeFlow;
import com.google.api.client.googleapis.auth.oauth2.GoogleClientSecrets;
import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.client.util.store.FileDataStoreFactory;
import com.google.api.services.gmail.Gmail;
import com.google.api.services.gmail.GmailScopes;
import com.google.api.services.gmail.model.Message;


import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class GmailOtpReader {

    private static final String APPLICATION_NAME =
            "Ecommerce Automation";

    private static final GsonFactory JSON_FACTORY =
            GsonFactory.getDefaultInstance();

    private static final String TOKENS_DIRECTORY =
            "tokens";

    private static Credential authorize(
            final NetHttpTransport httpTransport) throws Exception {

        InputStream input = GmailOtpReader.class
                .getResourceAsStream("/credentials.json");

        if (input == null) {
            throw new IllegalStateException(
                    "credentials.json not found in src/test/resources"
            );
        }

        GoogleClientSecrets clientSecrets =
                GoogleClientSecrets.load(
                        JSON_FACTORY,
                        new InputStreamReader(input, StandardCharsets.UTF_8)
                );

        GoogleAuthorizationCodeFlow flow =
                new GoogleAuthorizationCodeFlow.Builder(
                        httpTransport,
                        JSON_FACTORY,
                        clientSecrets,
                        List.of(GmailScopes.GMAIL_READONLY)
                )
                .setDataStoreFactory(
                        new FileDataStoreFactory(new File(TOKENS_DIRECTORY))
                )
                .setAccessType("offline")
                .build();

        LocalServerReceiver receiver =
                new LocalServerReceiver.Builder()
                        .setPort(8888)
                        .build();

        return new AuthorizationCodeInstalledApp(flow, receiver)
                .authorize("user");
    }

    private static String extractText(Message message)
            throws Exception {

        if (message.getPayload() == null) {
            return "";
        }

        return extractFromPart(message.getPayload());
    }

    private static String extractFromPart(
            com.google.api.services.gmail.model.MessagePart part)
            throws Exception {

        StringBuilder result = new StringBuilder();

        if (part.getBody() != null &&
                part.getBody().getData() != null) {

            byte[] decoded = Base64.getUrlDecoder().decode(
                    part.getBody().getData()
            );

            result.append(
                    new String(decoded, StandardCharsets.UTF_8)
            );
        }

        if (part.getParts() != null) {
            for (var child : part.getParts()) {
                result.append(extractFromPart(child));
            }
        }

        return result.toString();
    }

    public static String getLatestOtp(String recipientEmail)
            throws Exception {

        NetHttpTransport transport =
                GoogleNetHttpTransport.newTrustedTransport();

        Credential credential = authorize(transport);

        Gmail service = new Gmail.Builder(
                transport,
                JSON_FACTORY,
                credential
        )
        .setApplicationName(APPLICATION_NAME)
        .build();

        String query = "to:" + recipientEmail
                + " newer_than:5m";

        List<Message> messages = service.users()
                .messages()
                .list("me")
                .setQ(query)
                .setMaxResults(10L)
                .execute()
                .getMessages();

        if (messages == null || messages.isEmpty()) {
            throw new RuntimeException(
                    "No recent OTP email found."
            );
        }

        for (Message message : messages) {

            Message fullMessage = service.users()
                    .messages()
                    .get("me", message.getId())
                    .setFormat("full")
                    .execute();

            String emailText = extractText(fullMessage);

            Matcher matcher = Pattern
                    .compile("\\b\\d{4,8}\\b")
                    .matcher(emailText);

            if (matcher.find()) {
                return matcher.group();
            }
        }

        throw new RuntimeException(
                "OTP was not found in recent emails."
        );
    }
}
