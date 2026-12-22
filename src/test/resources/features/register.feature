Feature: User registration on Basketball England

  Scenario: Skapa användare - allt går som förväntat
    Given I am on the webpage
    And I have entered birthday and firstname
    And I have entered lastname
    And I have filled in all the information
    When I click on the registration button
    Then Iam registered

  Scenario: Skapa användare - efternamn saknas
    Given I am on the webpage
    And I have entered birthday and firstname
    And I have filled in all the information
    When I click on the registration button
    Then I am not registered without lastname

  Scenario: Skapa användare - lösenord matchar inte
    Given I am on the webpage
    And I have entered birthday and firstname
    And I have entered lastname
    And I have filled in all the information with mismatched passwords
    When I click on the registration button
    Then I should see an error message about mismatched passwords

  Scenario: Skapa användare - terms and conditions är inte godkänt
    Given I am on the webpage
    And I have entered birthday and firstname
    And I have entered lastname
    And I have filled in all the information
    And I do not accept Terms and Conditions
    When I click on the registration button
    Then I should not be registered