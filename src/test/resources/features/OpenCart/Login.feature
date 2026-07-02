@SuiteRegistro @OpenCart @Regression
Feature: Autenticacion OpenCart

  Background:
    Given estoy en la página de inicio de opencart

  @LOGIN-01 @Login @SmokeTest
  Scenario: Realizar login con cuenta existente
    When ingreso a My Account para realizar login
    And ingreso credenciales "UsuarioPrueba"
    And se valida que el login fue exitoso
    And ingreso a editar mi cuenta
    And valido que el email en mi cuenta coincide con el usuario logueado
    Then se realiza logout

  @REGISTRO-02 @CreateUserAndLogin
  Scenario: Registrar usuario, logout y login para validar creacion
    When ingreso a My Account para realizar register
    And ingreso datos de registro "UsuarioNuevo"
    And selecciono aceptar politicas de privacidad
    And confirmo registro
    And selecciono My Account y realizo logout
    And ingreso a My Account para realizar login
    And ingreso credenciales del usuario registrado
    And se valida que el login fue exitoso
    And ingreso a editar mi cuenta
    And valido que el email en mi cuenta coincide con el usuario logueado
    Then se realiza logout
