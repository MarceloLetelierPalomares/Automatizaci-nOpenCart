@SuiteCompra @OpenCart @Regression
Feature: Compra con carrito OpenCart

  Background:
    Given estoy en la página de inicio de opencart

  @COMPRA-01 @CompraCarrito @SmokeTest
  Scenario Outline: Realizar compra con carrito como guest checkout
    When busco producto "<producto>" con cantidad <cantidad>
    And capturo precio del producto antes de agregar al carrito
    And agrego al carrito la cantidad indicada del producto
    And abro carrito y valido producto agregado
    And valido que el total en carrito coincide con el precio capturado
    And inicio checkout como guest
    And completo formulario datos de pago "<perfilPago>"
    And confirmo orden guest checkout
    Then valido que la orden fue confirmada exitosamente

    Examples:
      | producto | cantidad | perfilPago   |
      | iPhone   | 1        | walmartChile |
