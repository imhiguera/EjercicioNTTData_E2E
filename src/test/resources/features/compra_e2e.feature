Feature: Compra E2E en SauceDemo

  # Escenario equivalente al flujo que ya tienes funcionando con JUnit5/Screenplay.
  Scenario: Flujo de compra completo
    Given que Isabel abre la web de SauceDemo
    When inicia sesión como "standard_user" con password "secret_sauce"
    And agrega la mochila y la luz de bicicleta al carrito
    And abre el carrito
    Then el carrito debe tener 2 items
    When completa el checkout con "Isabel" "Higuera" "090101"
    And finaliza la compra
    Then debería ver el mensaje de confirmación "Thank you for your order!"
