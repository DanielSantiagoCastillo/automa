Feature: Student Registration Form
  El formulario debe permitir registrar un estudiante validando campos obligatorios,
  tipos de datos, seleccion de genero, hobbies, carga de archivo y direccion.

  Background:
    Given que el usuario abre la pagina del formulario de registro de estudiante

  Scenario: Registrar un estudiante con todos los datos validos
    When el usuario ingresa el nombre "Daniel" y apellido "Ramirez"
    And ingresa el email "daniel@test.com"
    And selecciona el genero "Male"
    And ingresa el numero movil "3216549870"
    And selecciona la fecha de nacimiento "14 January 2026"
    And ingresa la materia "Math"
    And selecciona los hobbies "Sports, Reading, Music"
    And carga una imagen valida
    And escribe la direccion actual "Calle 123, Bogotá"
    And selecciona el estado "NCR"
    And selecciona la ciudad "Delhi"
    And hace clic en el boton Submit
    Then el sistema debe mostrar el mensaje de registro exitoso
