# Создаем
Feature: Создание объявления
  As a registered user
  I want to create ads
  So that I can sell my items

  Background:
    Given I have registered a new user
    And I am logged in
    And I am on the create ad page

  @positive
  Scenario: Успешное создание объявления в категории Авто
    When I fill in ad details with valid data
    And I submit the ad
    Then The ad should be successfully created
    And I should see the ad in the list

  @positive
  Scenario: Создание объявления с минимальными данными
    When I create an ad with title "Тестовое объявление" and description "Тестовое описание"
    Then The ad should be successfully created