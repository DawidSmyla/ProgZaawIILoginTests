# Plik feature opisuje zachowanie systemu w języku Gherkin (podejście BDD).
# Zawiera dwa scenariusze logowania do aplikacji Guru99 Bank:
# - scenariusz pomyślnego logowania z poprawnymi danymi,
# - scenariusz nieudanego logowania z niepoprawnym hasłem.

Feature: Logowanie użytkownika do systemu Guru99 Bank

  Scenario: Pomyślne logowanie użytkownika z poprawnymi danymi
    Given Użytkownik znajduje się na stronie logowania Guru99 Bank
    When Wprowadza poprawną nazwę użytkownika i hasło
    And Naciska przycisk "LOGIN"
    Then Zostaje przekierowany na stronę główną banku
    And Widzimy nagłówek "Manger Id"

  Scenario: Logowanie z nieprawidłowym hasłem
    Given Użytkownik znajduje się na stronie logowania Guru99 Bank
    When Wprowadza poprawną nazwę użytkownika i niepoprawne hasło
    And Naciska przycisk "LOGIN"
    Then Widzi komunikat alertu "User or Password is not valid"