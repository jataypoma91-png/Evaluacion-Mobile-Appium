@AgregarCarrito
Feature: Añadir productos al carrito de compra
  Como usuario de la aplicación de SauceLabs
  Quiero agregar productos al carrito de compra
  Para poder realizar una compra posteriormente


Scenario Outline: Caso 01 - Agregar productos al carrito de compra
Given estoy en la aplicación de SauceLabs
And valido que carguen correctamente los productos en la galeria
When agrego "<UNIDADES>" del siguiente producto "<PRODUCTO>"
Then valido el carrito de compra actualice correctamente

Examples:
  | PRODUCTO                | UNIDADES  |
  | Sauce Labs Backpack     | 1         |
  | Sauce Labs Bolt T-Shirt | 1         |
  | Sauce Labs Bike Light   | 2          |
