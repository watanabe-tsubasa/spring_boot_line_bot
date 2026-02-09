package com.example.demo;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class LineReplyClient {

    private static final String REPLY_URL =
            "https://api.line.me/v2/bot/message/reply";

    public static void reply(
            String accessToken,
            String replyToken,
            String message
    ) throws Exception {

        String body = """
        {
          "replyToken": "%s",
          "messages": [
            {
              "type": "text",
              "text": "%s"
            }
          ]
        }
        """.formatted(replyToken, message);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(REPLY_URL))
                .header("Authorization", "Bearer " + accessToken)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();

        HttpClient.newHttpClient()
                .send(request, HttpResponse.BodyHandlers.discarding());
    }
}
