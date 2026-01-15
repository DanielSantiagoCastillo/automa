package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object encargado de manejar las acciones del formulario de Login
 * dentro del módulo "Book Store Application" de DemoQA.
 *
 * Implementa interacciones básicas como:
 * - Navegar al formulario
 * - Ingresar credenciales
 * - Validar login exitoso
 * - Obtener mensajes de error (incluidos los de contraseña inválida)
 */
public class LoginUserPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Localizadores principales dentro del módulo Book Store Application
    private final By cardBookStoreApplication = By.xpath(
            "//div[contains(@class,'header-text') and contains(.,'Book Store Application')]");

    // Ruta al botón Login dentro del mismo bloque del Book Store Application
    private final By btnLogin = By.xpath(
            "//div[@class='header-text' and normalize-space()='Book Store Application']" +
                    "/ancestor::div[contains(@class,'element-group')]" +
                    "//li[.//span[@class='text' and normalize-space()='Login']]");

    // Campos del formulario de Login
    private final By inputUserName = By.id("userName");
    private final By inputPassword = By.id("password");
    private final By btnIngreso = By.id("login");

    // Localizador que identifica el nombre del usuario después de iniciar sesión correctamente
    private final By userNameProfile = By.xpath(
            "//label[@id='userName-value' and contains(normalize-space(),'userprueba0011.')]");

    // Localizador de mensajes de error en DemoQA (el mismo ID se reutiliza siempre)
    private final By lblPasswordError = By.id("name");
    // OJO: DemoQA usa el mismo <p id="name"> para TODOS los mensajes

    /**
     * Constructor: Inicializa WebDriver y WebDriverWait.
     */
    public LoginUserPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Delay de 1 segundo para estabilizar la ejecución cuando los elementos demoran en actualizar.
     */
    private void pausa() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Delay extendido de 5 segundos para esperar respuesta del sistema luego del login.
     */
    private void pausamoretime() {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Abre la página principal y espera que cargue el módulo Book Store Application.
     */
    public void abrirPaginaPrincipal() {
        driver.get("https://demoqa.com/automation-practice-form");
        wait.until(ExpectedConditions.visibilityOfElementLocated(cardBookStoreApplication));
        pausa();
    }

    /**
     * Navega hacia la opción Login dentro del módulo Book Store Application.
     */
    public void navegarAlFormularioDeLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(cardBookStoreApplication)).click();
        pausa();

        wait.until(ExpectedConditions.elementToBeClickable(btnLogin)).click();
        pausa();
    }

    /**
     * Ingresa el nombre de usuario en el campo correspondiente.
     */
    public void escribirUserName(String baseUserName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(inputUserName)).sendKeys(baseUserName);
        pausa();
    }

    /**
     * Ingresa la contraseña en el campo Password.
     */
    public void escribirPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(inputPassword)).sendKeys(password);
        pausa();
    }

    /**
     * Ejecuta clic en el botón LOGIN y espera la respuesta del sistema.
     */
    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(btnIngreso)).click();
        pausamoretime();
    }

    /**
     * Valida que el nombre del usuario aparezca en la página de perfil
     * (señal de login exitoso).
     */
    public void validateNameProfile() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(userNameProfile));
        pausa();
    }

    /**
     * Ingresa una contraseña inválida para provocar error en la autenticación.
     */
    public void escribirInvalidPassword(String invalidpassword) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(inputPassword)).sendKeys(invalidpassword);
        pausa();
    }

    /**
     * Obtiene el mensaje de error mostrado en el ID "name".
     * Si no aparece nada, se retorna cadena vacía.
     */
    public String obtenerMensajeContrasenaInvalida() {
        pausa();
        try {
            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(lblPasswordError)
            ).getText();
        } catch (Exception e) {
            return "";
        }
    }
}
