# Регистрируем
Feature: Регистрация пользователя
  As a new user
  I want to register on the site
  So that I can create and manage ads

  Background:
    Given I am on the main page

  @positive
  Scenario: Успешная регистрация с уникальным email
    When I open the registration page
    And I register with valid data
    Then I should see a success message
    And I should be redirected to the main page

  @negative
  Scenario: Попытка регистрации с уже существующим email
    Given I have registered a user with email "fff@mail.ru"
    When I open the registration page
    And I try to register with the same email "fff@mail.ru"
    Then I should see an error message "Ошибка"