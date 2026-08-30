package utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import java.util.HashMap;
import java.util.Map;
// клиент
public class ApiClient {

    private static final String BASE_URL = "https://qa-desk.education-services.ru";

    static {
        RestAssured.baseURI = BASE_URL;
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    public static Response registerUser(String email, String password, String name, String phone) {
        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("email", email);
        requestBody.put("password", password);
        requestBody.put("name", name);
        requestBody.put("phone", phone);

        // Эндпоинт
        String[] endpoints = {
                "/api/auth/register",
                "/api/register",
                "/register",
                "/auth/register"
        };

        for (String endpoint : endpoints) {
            try {
                Response response = RestAssured.given()
                        .header("Content-Type", "application/json")
                        .body(requestBody)
                        .post(endpoint);

                if (response.getStatusCode() == 200 || response.getStatusCode() == 201) {
                    System.out.println("Registration successful on endpoint: " + endpoint);
                    return response;
                }
            } catch (Exception e) {
                System.out.println("Endpoint " + endpoint + " failed: " + e.getMessage());
            }
        }

        // Если все эндпоинты не работают, то возвращаем последний ответ
        return RestAssured.given()
                .header("Content-Type", "application/json")
                .body(requestBody)
                .post("/api/auth/register");
    }
}