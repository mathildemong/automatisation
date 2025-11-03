# Created by itsme at 27/12/2024
  @API
Feature: Get Stable Image from Core API
  # Enter feature description here

  Scenario Outline: # Enter scenario name here
    # Enter steps here
    Given Je lance un "Post" vers l'API "StabilityAI" avec le prompt "<prompt>" et le format de sortie ".png"

    Examples:
      | prompt                                    |
      | Generate a simple logo for the company named 'Testops Factory' with the exact characters and with the following background color:white|