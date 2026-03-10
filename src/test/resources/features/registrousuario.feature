Feature: Apertura exitosa de cuenta bancaria para nuevos clientes
Como nuevo cliente del sistema bancario
Quiero registrar mis datos y abrir una cuenta
Para gestionar mis finanzas personales de forma segura y confiable

Scenario Outline: Nuevo cliente se registra y abre su cuenta bancaria satisfactoriamente
  Given que el usuario accede por primera vez al sistema bancario
  And completa el formulario de registro con sus datos personales válidos como <"numero_identificacion">, <"nombre_completo"> y <"correo"> válidos
  When solicita la apertura de una nueva cuenta bancaria indicando <"numero_cuenta"> el <"tipo_cuenta"> y el <"saldo_inicial"> requerido
  Then el sistema crea la cuenta bancaria asociada al usuario, mostrando un mensaje de confirmación de apertura exitosa

  Examples:
    | numero_identificacion   | nombre_completo     | correo          | numero_cuenta | saldo_inicial   | tipo_cuenta |
    | 9876543210              | Luis Gómez Torres   | luis@gmail.com  | 200300400     | 100000          | Corriente   |