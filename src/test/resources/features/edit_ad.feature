# Редактируем
Feature: Редактирование объявления
  As a registered user
  I want to edit my ads
  So that I can update information

  Background:
    Given I have registered a new user
    And I am logged in
    And I have created an ad with title "Original Title"

  @positive
  Scenario: Успешное редактирование названия объявления
    Given I am viewing my ad
    When I click the edit icon
    And I change the ad title to "Updated Title"
    And I save the changes
    Then The ad should be updated with the new title

  @positive
  Scenario: Успешное редактирование описания и цены
    Given I am viewing my ad
    When I click the edit icon
    And I change the ad description to "Updated description"
    And I change the ad price to "999"
    And I save the changes
    Then The ad should display the updated information