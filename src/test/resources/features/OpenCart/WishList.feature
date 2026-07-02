@SuiteWishList @OpenCart @Regression
Feature: Wish List OpenCart

  Background:
    Given estoy en la página de inicio de opencart

  @WISHLIST-01 @WishList @SmokeTest
  Scenario Outline: Agregar productos a wish list y completar compra logeado
    When inicio sesion con usuario "UsuarioPrueba"
    And busco y agrego "<producto1>" a la wish list
    And busco y agrego "<producto2>" a la wish list
    And abro mi wish list
    And valido productos en wish list
    And agrego productos de wish list al carrito
    And elimino productos de wish list
    And voy al shopping cart
    And inicio checkout con usuario logeado
    And completo checkout logeado
    And confirmo orden checkout logeado
    Then valido que la orden fue confirmada exitosamente

    Examples:
      | producto1 | producto2 |
      | iPhone    | MacBook   |
