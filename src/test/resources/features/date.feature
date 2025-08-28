# src/test/resources/features/date.feature
#language: en
Feature: Datepicker

  @Date @MesActual
  Scenario Outline: Selección día 15 del mes actual
    Given que el usuario se encuentra en la pagina de JQuery Datepicker "<url>"
    When selecciona la fecha 15 del mes actual en el campo Date
    Then se visualizará la fecha en el campo
    Examples:
      | url                          |
      | https://jqueryui.com/datepicker/ |

  @Date @MesSiguiente
  Scenario Outline: Selección día 10 del siguiente mes
    Given que el usuario se encuentra en la pagina de JQuery Datepicker "<url>"
    When selecciona la fecha 10 del siguiente mes en el campo Date
    Then se visualizará la fecha del día 10 del siguiente mes en el campo
    Examples:
      | url                          |
      | https://jqueryui.com/datepicker/ |

  @Date @CampoBloqueado
  Scenario Outline: Validación de campo bloqueado (sin edición manual)
    Given que el usuario se encuentra en la pagina de JQuery Datepicker "<url>"
    When intenta escribir manualmente "<intento>" en el campo Date
    Then se permite la edición manual del campo para "<intento>"
    Examples:
      | url                          | intento    |
      | https://jqueryui.com/datepicker/ | 10/10/2025 |
