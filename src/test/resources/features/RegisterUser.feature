Feature: Registrar un usuario correctamente en el portal de demoqa
  Como visitante del portal demoqa
  Quiero registrar un nuevo usuario
  Para poder iniciar sesión y usar las funcionalidades del sistema

  Background:
    Given que el usuario accede a la pagina de registro del portal demoqa

    # ESCENARIO A
  Scenario: Registrar un usuario correctamente en el portal de demoqa
    When ingresa el nombre "Carlos"
    And ingresa el apellido "López"
    And ingresa el nombre de usuario "demoqaUser"
    And ingresa la contrasena "Pass123!*"
    And confirma el registro
    Then el sistema debe mostrar un mensaje de confirmacion de registro exitoso

     # ESCENARIO B
  Scenario: Validar que al registrarse salga el mensaje de contrasena invalida
    When ingresa el nombre "Carlos"
    And ingresa el apellido "López"
    And ingresa el nombre de usuario "demoqaUser"
    And ingresa una contrasena invalida "contrasena"
    And intenta confirmar el registro
    Then el sistema debe mostrar el mensaje de contrasena invalida