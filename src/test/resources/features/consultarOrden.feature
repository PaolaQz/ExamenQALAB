Feature: consultar Orden

  @ConsultaOrden
  Scenario Outline: Consultar Orden por id obtenido del anterior registro
    Given estoy en la pagina de Ordenes
    When hago la consulta por orden id <idOrden>
    Then el codigo de la respuesta es <statusCodeOrden>

    Examples:
      | idOrden | statusCodeOrden |
      |1234          | 200        |
      |4321          | 200        |
      |5689          | 404        |