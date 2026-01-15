Feature: Logearse con un usuario previamente registrado en el portal de demoqa
  Como usuario registrado en el portal demoqa
  Quiero iniciar sesión con mis credenciales
  Para acceder a las funcionalidades del sistema

  Background:
    Given que el usuario accede a la pagina de login del portal demoqa

    # ESCENARIO A
  Scenario: Logearse con un usuario previamente registrado en el portal de demoqa
    When ingresa el nombre de usuario existente "userprueba0011."
    And ingresa la contrasena valida "Pass123!*"
    And confirma el inicio de sesion
    Then el sistema debe autenticar al usuario correctamente

    # ESCENARIO B
  Scenario: Validar que al logearse salga el mensaje de contraseña invalida
    When ingresa el nombre de usuario "userprueba0011."
    And ingresa una contrasena incorrecta "contrasena"
    And confirma el inicio de sesion
    Then el sistema debe mostrar el mensaje de contrasena invalida login