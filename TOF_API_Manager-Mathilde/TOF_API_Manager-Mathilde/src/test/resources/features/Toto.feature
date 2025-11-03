

@Edge @Chrome @Firefox
Feature: MM auth

  Scenario Outline: Authentification réussie
    Given je suis sur la page "Mon Compte"
    When je saisis "<email>" dans le champs "Email"
    When je saisis "<password>" dans le champs "Password"
    When je clique sur le bouton Se connecter
    Then je retrouve le panneau de la navigation
    Examples:
      | user | password | email |
      | johnny | 72rn8z!4@E | octotesteurpromo |