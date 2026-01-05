package com.demoqa.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public final class DemoqaAccountApi {
    private static final ObjectMapper MAPPER = new ObjectMapper();

    private DemoqaAccountApi() {
    }

    public static ApiResult createUserRaw(String baseUrl, String username, String password) {
        try {
            HttpClient client = HttpClient.newBuilder()
                    .connectTimeout(Duration.ofSeconds(15))
                    .build();

            Map<String, String> body = new HashMap<>();
            body.put("userName", username);
            body.put("password", password);

            HttpRequest req = HttpRequest.newBuilder()
                    .uri(URI.create(baseUrl + "/Account/v1/User"))
                    .timeout(Duration.ofSeconds(30))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(MAPPER.writeValueAsString(body)))
                    .build();

            HttpResponse<String> res = client.send(req, HttpResponse.BodyHandlers.ofString());

            String msg = res.body();
            try {
                JsonNode root = MAPPER.readTree(res.body());
                if (root.has("message")) {
                    msg = root.get("message").asText();
                }
            } catch (Exception ignored) {
            }
            return new ApiResult(res.statusCode(), msg == null ? "" : msg);
        } catch (Exception e) {
            throw new RuntimeException("Failed to create DemoQA user via API", e);
        }
    }

    public static void createUser(String baseUrl, String username, String password) {
        ApiResult res = createUserRaw(baseUrl, username, password);
        // Expected: 201 Created
        if (res.statusCode() != 201) {
            throw new IllegalStateException("User creation failed (" + res.statusCode() + "): " + res.message());
        }
    }
}


