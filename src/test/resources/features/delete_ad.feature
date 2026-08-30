# Удаляем
Feature: Удаление объявления
  As a registered user
  I want to delete my ads
  So that I can remove sold items

  Background:
    Given I have registered a new user
    And I am logged in
    And I have created an ad

  @positive
  Scenario: Успешное удаление объявления
    Given I am viewing my ad
    When I click the delete button
    Then The ad should be removed from the list
    And I should not see the ad anymore