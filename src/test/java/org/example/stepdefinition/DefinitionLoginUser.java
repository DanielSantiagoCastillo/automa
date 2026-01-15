package org.example.stepdefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.example.hooks.Hooks;
import org.example.pages.LoginUserPage;

/**
 * Step Definitions para el flujo de Login en DemoQA.
 * Este archivo conecta los pasos escritos en lenguaje Gherkin
 * con las acciones implementadas en el Page Object LoginUserPage.
 */
public class DefinitionLoginUser {

    // Instancia del Page Object que maneja las acciones del login
    private final LoginUserPage loginPage;;

    /**
     * Constructor:
     * Inicializa el Page Object usando el WebDriver proporcionado por Hooks.
     */
    public DefinitionLoginUser() {
        this.loginPage = new LoginUserPage(Hooks.getDriver());
    }

    /**
     * Paso Given:
     * Abre la página inicial y navega hasta el formulario de Login dentro del módulo
     * Book Store Application.
     */
    @Given("que el usuario accede a la pagina de login del portal demoqa")
    public void que_el_usuario_accede_a_la_pagina_de_login_del_portal_demoqa() {
        loginPage.abrirPaginaPrincipal();
        loginPage.navegarAlFormularioDeLogin();
    }

    /**
     * Paso When:
     * Ingresa un nombre de usuario válido en el campo UserName.
     */
    @When("ingresa el nombre de usuario existente {string}")
    public void ingresa_el_nombre_de_usuario_existente(String userName) {
        loginPage.escribirUserName(userName);
    }

    /**
     * Paso When:
     * Ingresa una contraseña válida.
     */
    @When("ingresa la contrasena valida {string}")
    public void ingresa_la_contrasena_valida(String password) {
        loginPage.escribirPassword(password);
    }

    /**
     * Paso When:
     * Hace clic en el botón Login para intentar autenticar al usuario.
     */
    @When("confirma el inicio de sesion")
    public void confirma_el_inicio_de_sesion() {
        loginPage.clickLogin();
    }

    /**
     * Paso Then:
     * Valida que el login fue exitoso verificando que aparezca
     * el nombre del usuario dentro del perfil.
     */
    @Then("el sistema debe autenticar al usuario correctamente")
    public void el_sistema_debe_autenticar_al_usuario_correctamente() {
        loginPage.validateNameProfile();
        System.out.println("Validacion Completada, de usuario valido!");
    }

    /**
     * Paso When:
     * Ingresa una contraseña incorrecta para validar el mensaje de error correspondiente.
     */
    @When("ingresa una contrasena incorrecta {string}")
    public void ingresa_una_contrasena_incorrecta(String invalidpassword) {
        loginPage.escribirInvalidPassword(invalidpassword);
    }

    /**
     * Paso Then:
     * Obtiene y muestra el mensaje de error generado por contraseña inválida.
     */
    @Then("el sistema debe mostrar el mensaje de contrasena invalida login")
    public void el_sistema_debe_mostrar_el_mensaje_de_contrasena_invalida_login() {
        loginPage.obtenerMensajeContrasenaInvalida();
        System.out.println("Validacion Completada, de contrasena invalida!");
    }
}
