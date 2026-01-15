package org.example.stepdefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.example.hooks.Hooks;
import org.example.pages.PracticeFormPage;
import org.junit.Assert;

/**
 * Step Definitions para el formulario de registro de estudiante (Practice Form) en DemoQA.
 * Coordina las acciones del Page Object PracticeFormPage con los pasos escritos en Gherkin.
 */
public class DefinitionPracticeForm {

    private final PracticeFormPage registrationPage;

    /**
     * Constructor que inicializa el Page Object usando el WebDriver
     * proporcionado por la clase Hooks.
     */
    public DefinitionPracticeForm() {
        this.registrationPage = new PracticeFormPage(Hooks.getDriver());
    }

    // -------------------------------------------------------------------------
    // Background
    // -------------------------------------------------------------------------

    /**
     * Paso de contexto que abre la página del formulario de registro de estudiante.
     */
    @Given("que el usuario abre la pagina del formulario de registro de estudiante")
    public void que_el_usuario_abre_la_pagina_del_formulario_de_registro_de_estudiante() {
        registrationPage.abrirPaginaPracticeForm();
    }

    // -------------------------------------------------------------------------
    // Scenario: Registrar un estudiante con todos los datos válidos
    // -------------------------------------------------------------------------

    /**
     * Ingresa nombre y apellido en los campos correspondientes.
     */
    @When("el usuario ingresa el nombre {string} y apellido {string}")
    public void el_usuario_ingresa_el_nombre_y_apellido(String firstName, String lastName) {
        registrationPage.escribirFirstName(firstName);
        registrationPage.escribirLastName(lastName);
    }

    /**
     * Ingresa el correo electrónico del estudiante.
     */
    @When("ingresa el email {string}")
    public void ingresa_el_email(String email) {
        registrationPage.escribirEmail(email);
    }

    /**
     * Selecciona el género según el valor recibido:
     * normalmente "Male", "Female" u "Other".
     */
    @When("selecciona el genero {string}")
    public void selecciona_el_genero(String gender) {
        registrationPage.seleccionarGenero(gender);
    }

    /**
     * Ingresa el número de teléfono móvil.
     */
    @When("ingresa el numero movil {string}")
    public void ingresa_el_numero_movil(String mobileNumber) {
        registrationPage.escribirMobileNumber(mobileNumber);
    }

    /**
     * Selecciona la fecha de nacimiento escribiendo en el date picker.
     * El formato esperado depende de la implementación del Page Object
     * (por ejemplo, "14 Jan 2026").
     */
    @When("selecciona la fecha de nacimiento {string}")
    public void selecciona_la_fecha_de_nacimiento(String fechaNacimiento) {
        registrationPage.seleccionarFechaNacimiento(fechaNacimiento);
    }

    /**
     * Ingresa una materia en el campo Subjects y la confirma.
     */
    @When("ingresa la materia {string}")
    public void ingresa_la_materia(String subject) {
        registrationPage.escribirSubject(subject);
    }

    /**
     * Selecciona uno o varios hobbies a partir de una lista separada por comas.
     * Ejemplo: "Sports, Reading, Music".
     */
    @When("selecciona los hobbies {string}")
    public void selecciona_los_hobbies(String hobbies) {
        registrationPage.seleccionarHobbies(hobbies);
    }

    /**
     * Carga una imagen válida desde el sistema de archivos,
     * según la ruta configurada en el Page Object.
     */
    @When("carga una imagen valida")
    public void carga_una_imagen_valida() {
        registrationPage.cargarImagenValida();
    }

    /**
     * Ingresa la dirección actual del estudiante.
     */
    @When("escribe la direccion actual {string}")
    public void escribe_la_direccion_actual(String currentAddress) {
        registrationPage.escribirCurrentAddress(currentAddress);
    }

    /**
     * Selecciona el estado dentro del combo State.
     */
    @When("selecciona el estado {string}")
    public void selecciona_el_estado(String state) {
        registrationPage.seleccionarEstado(state);
    }

    /**
     * Selecciona la ciudad dentro del combo City.
     */
    @When("selecciona la ciudad {string}")
    public void selecciona_la_ciudad(String city) {
        registrationPage.seleccionarCiudad(city);
    }

    /**
     * Hace clic en el botón Submit para enviar el formulario.
     */
    @When("hace clic en el boton Submit")
    public void hace_clic_en_el_boton_submit() {
        registrationPage.clickSubmit();
    }

    /**
     * Valida que el sistema muestre el mensaje de registro exitoso
     * en el modal de confirmación. En DemoQA normalmente es:
     * "Thanks for submitting the form".
     */
    @Then("el sistema debe mostrar el mensaje de registro exitoso")
    public void el_sistema_debe_mostrar_el_mensaje_de_registro_exitoso() {
        String mensaje = registrationPage.obtenerMensajeRegistroExitoso();

        Assert.assertTrue(
                "El mensaje de exito no es el esperado",
                mensaje != null && mensaje.contains("Thanks for submitting the form")
        );

        System.out.println("Registro COMPLETADO correctamente.");
    }
}
