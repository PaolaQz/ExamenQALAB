Feature: Crear una orden

  @crearOrden
  Scenario: Crear orden
    When creo una orden con id 4321, petId 0, quantity 0 , shipDate "2025-10-05T03:46:08.730Z", status "placed", complete "true"
    Then el codigo de respuesta es 200
    And el campo id del Response no debe ser nulo
    And el campo status del Response no debe ser nulo
    And el campo id y status deben coincidir con el payload
