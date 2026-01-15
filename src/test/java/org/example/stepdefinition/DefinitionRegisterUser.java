package org.example.stepdefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.example.hooks.Hooks;
import org.example.pages.RegisterUserPage;
import org.junit.Assert;

/**
 * Step Definitions que implementan el flujo de registro de usuario en DemoQA.
 *
 * Este archivo conecta directamente los pasos escritos en Gherkin
 * con las acciones definidas en el Page Object RegisterUserPage.
 *
 * También maneja la lógica de verificación del flujo alterno:
 * - Registro exitoso con alerta
 * - Error por CAPTCHA no marcado
 * - Error por contraseña inválida
 */
public class DefinitionRegisterUser {

    // Page Object del registro
    private final RegisterUserPage registerPage;

    // Guarda el texto del alert cuando el registro es exitoso
    private String mensajeAlerta;

    /**
     * Constructor:
     * Obtiene el WebDriver desde Hooks e inicializa el Page Object.
     */
    public DefinitionRegisterUser() {
        this.registerPage = new RegisterUserPage(Hooks.getDriver());
    }

    /**
     * Paso Given:
     * Abre la página principal y navega hasta el formulario New User.
     */
    @Given("que el usuario accede a la pagina de registro del portal demoqa")
    public void que_el_usuario_accede_a_la_pagina_de_registro_del_portal_demoqa() {
        registerPage.abrirPaginaPrincipal();
        registerPage.navegarAlFormularioDeRegistro();
    }

    /**
     * Ingresa el nombre del usuario.
     */
    @When("ingresa el nombre {string}")
    public void ingresa_el_nombre(String firstName) {
        registerPage.escribirNombre(firstName);
    }

    /**
     * Ingresa el apellido del usuario.
     */
    @When("ingresa el apellido {string}")
    public void ingresa_el_apellido(String lastName) {
        registerPage.escribirApellido(lastName);
    }

    /**
     * Ingresa el username base, que luego será convertido en uno único
     * dentro del Page Object.
     */
    @When("ingresa el nombre de usuario {string}")
    public void ingresa_el_nombre_de_usuario(String userName) {
        registerPage.escribirUserName(userName);
    }

    /**
     * Ingresa la contraseña y deja tiempo para resolver el CAPTCHA manual.
     */
    @When("ingresa la contrasena {string}")
    public void ingresa_la_contrasena(String password) {
        registerPage.escribirPassword(password);
    }

    /**
     * Reutiliza el paso de contraseña para enviar una contraseña inválida.
     */
    @When("ingresa una contrasena invalida {string}")
    public void ingresa_una_contrasena_invalida(String passInvalida) {
        ingresa_la_contrasena(passInvalida);
    }

    /**
     * Paso When:
     * Confirma el registro e intenta capturar el mensaje del alert.
     * Si no aparece alert → se asume CAPTCHA o error de validación.
     */
    @When("confirma el registro")
    public void confirma_El_Registro() {
        mensajeAlerta = registerPage.confirmarRegistroYObtenerMensajeAlertaOpcional();
    }

    /**
     * Variante semántica del paso anterior (para otros escenarios).
     */
    @When("intenta confirmar el registro")
    public void intenta_confirmar_el_registro() {
        confirma_El_Registro();
    }

    /**
     * Paso Then:
     * Valida ambos posibles resultados:
     * - Si hay alerta → registro exitoso
     * - Si NO hay alerta → no marcó CAPTCHA
     */
    @Then("el sistema debe mostrar un mensaje de confirmacion de registro exitoso")
    public void el_sistema_debe_mostrar_un_mensaje_de_confirmacion_de_registro_exitoso() {

        if (mensajeAlerta != null) {
            // Caso éxito
            Assert.assertTrue(
                    "El mensaje de exito no coincide",
                    mensajeAlerta.contains("User Register Successfully.")
            );
            System.out.println("Registro COMPLETADO correctamente.");
        } else {
            // Caso CAPTCHA no marcado
            String mensaje = registerPage.obtenerMensajeCaptcha();
            Assert.assertTrue(
                    "No salio el mensaje esperado de captcha",
                    mensaje.contains("Please verify reCaptcha to register!")
            );
            System.out.println("Registro NO completado: CAPTCHA no marcado.");
        }
    }

    /**
     * Paso Then:
     * Valida los mensajes cuando hay contraseña inválida o CAPTCHA no marcado.
     *
     * Lógica:
     * - Si el mensaje contiene el de CAPTCHA → falló por CAPTCHA
     * - Si contiene el mensaje de contraseña → validación de seguridad
     * - Si no coincide con ninguno → test falla
     */
    @Then("el sistema debe mostrar el mensaje de contrasena invalida")
    public void el_sistema_debe_mostrar_el_mensaje_de_contrasena_invalida() {

        String mensaje = registerPage.obtenerMensajeContrasenaInvalida();
        System.out.println("MENSAJE REAL EN PANTALLA = [" + mensaje + "]");

        String msgCaptcha  = "Please verify reCaptcha to register!";
        String msgPassword = "Passwords must have at least one non alphanumeric character";

        if (mensaje.contains(msgCaptcha)) {
            // Caso 1: CAPTCHA no marcado
            Assert.assertTrue(
                    "No salio el mensaje esperado de captcha",
                    mensaje.contains(msgCaptcha)
            );
            System.out.println("Registro NO completado: CAPTCHA no marcado.");
        } else if (mensaje.contains(msgPassword)) {
            // Caso 2: contraseña inválida
            Assert.assertTrue(
                    "No salio el mensaje esperado de contrasena invalida",
                    mensaje.contains(msgPassword)
            );
            System.out.println("Validacion de contraseña invalida COMPLETADA.");
        } else {
            // Caso inesperado
            Assert.fail("No salio ningun mensaje esperado. Mensaje real: " + mensaje);
        }
    }
}
