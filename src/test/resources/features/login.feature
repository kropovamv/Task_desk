# Авторизуем
Feature: Авторизация пользователя
  As a registered user
  I want to login to the site
  So that I can manage my ads

  Background:
    Given I have registered a new user
    And I am on the main page

  @positive
  Scenario: Успешная авторизация с валидными данными
    When I login with valid credentials
    Then I should be successfully logged in
    And I should see my profile name

  @negative
  Scenario: Попытка авторизации с неверным паролем
    When I login with email "invalid@test.com" and password "WrongPassword"
    Then I should see an error message