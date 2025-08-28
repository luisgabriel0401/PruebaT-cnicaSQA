# src/test/resources/features/login.feature
#language: en
Feature: Datepicker

  @Date @MesActual
  Scenario Outline: Selección día 15 del mes actual
    Given que el usuario se encuentra en la pagina de JQuery Datepicker "<url>"
    When selecciona la fecha 15 del mes actual en el campo Date
    Then se visualizará la fecha en el campo

    Examples:
      | url                           |
      | https://jqueryui.com/datepicker/ |

  @Date @MesSiguiente
  Scenario Outline: Selección día 10 del siguiente mes
    Given que el usuario se encuentra en la pagina de JQuery Datepicker "<url>"
    When selecciona la fecha 10 del siguiente mes en el campo Date
    Then se visualizará la fecha del día 10 del siguiente mes en el campo

    Examples:
      | url                           |
      | https://jqueryui.com/datepicker/ |
