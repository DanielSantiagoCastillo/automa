package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object encargado del flujo de registro de usuario en DemoQA (Book Store Application).
 * Contiene toda la lógica para:
 * - Navegar al formulario de registro
 * - Diligenciar datos
 * - Manejar CAPTCHA manual
 * - Confirmar registro y validar alertas/mensajes de error
 */
public class RegisterUserPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Localizador de la tarjeta principal Book Store Application en DemoQA
    private final By cardBookStoreApplication = By.xpath(
            "//div[contains(@class,'header-text') and contains(.,'Book Store Application')]");

    // Botón Login dentro del módulo Book Store Application
    private final By btnLogin = By.xpath(
            "//div[@class='header-text' and normalize-space()='Book Store Application']" +
                    "/ancestor::div[contains(@class,'element-group')]" +
                    "//li[.//span[@class='text' and normalize-space()='Login']]");

    // Botón para ir al formulario "New User"
    private final By btnNewUser = By.id("newUser");

    // Campos del formulario de registro
    private final By inputFirstName = By.id("firstname");
    private final By inputLastName  = By.id("lastname");
    private final By inputUserName  = By.id("userName");
    private final By inputPassword  = By.id("password");
    private final By btnRegister    = By.id("register");

    // Elemento donde DemoQA muestra TODOS los mensajes de error
    private final By lblMensaje = By.id("name");

    private final By lblPasswordError = By.id("name");
    // OJO: DemoQA usa el mismo <p id="name"> para TODOS los mensajes

    /**
     * Constructor: inicializa WebDriver y WebDriverWait.
     */
    public RegisterUserPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Pausa corta de 1 segundo para estabilizar la ejecución.
     */
    private void pausa() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Hace scroll suave hasta un elemento utilizando JavaScript.
     * Retorna el WebElement ya visible.
     */
    private WebElement scrollToElement(By locator) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});",
                element
        );
        return element;
    }

    /**
     * Espera 20 segundos para que el usuario resuelva el CAPTCHA manualmente.
     * (DemoQA requiere resolverlo sin automatización real).
     */
    public void esperarCaptcha() {
        System.out.println("Esperando 20 segundos para que el usuario realice el CAPTCHA...");
        try {
            Thread.sleep(20000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Abre la página inicial y espera que cargue el módulo Book Store Application.
     */
    public void abrirPaginaPrincipal() {
        driver.get("https://demoqa.com/automation-practice-form");
        wait.until(ExpectedConditions.visibilityOfElementLocated(cardBookStoreApplication));
        pausa();
    }

    /**
     * Navega hacia el formulario de registro siguiendo la ruta:
     * Book Store Application → Login → New User
     */
    public void navegarAlFormularioDeRegistro() {
        wait.until(ExpectedConditions.elementToBeClickable(cardBookStoreApplication)).click();
        pausa();

        wait.until(ExpectedConditions.elementToBeClickable(btnLogin)).click();
        pausa();

        wait.until(ExpectedConditions.elementToBeClickable(btnNewUser)).click();
        pausa();
    }

    /**
     * Escribe el nombre del usuario.
     */
    public void escribirNombre(String firstName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(inputFirstName)).sendKeys(firstName);
        pausa();
    }

    /**
     * Escribe el apellido del usuario.
     */
    public void escribirApellido(String lastName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(inputLastName)).sendKeys(lastName);
        pausa();
    }

    /**
     * Genera un username único concatenando un timestamp.
     * Así se evita registro duplicado en ejecuciones consecutivas.
     */
    public void escribirUserName(String baseUserName) {
        String uniqueUserName = baseUserName + "_" + System.currentTimeMillis();
        System.out.println("Username generado: " + uniqueUserName);

        wait.until(ExpectedConditions.visibilityOfElementLocated(inputUserName))
                .sendKeys(uniqueUserName);
        pausa();
    }

    /**
     * Escribe la contraseña, luego hace scroll y espera que el usuario marque el CAPTCHA manualmente.
     */
    public void escribirPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(inputPassword)).sendKeys(password);
        pausa();
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
        esperarCaptcha(); // deja tiempo para resolver CAPTCHA
    }

    /**
     * Intenta confirmar el registro y retorna:
     * - El mensaje del alert si es registro exitoso
     * - null si no aparece alerta (captcha no marcado o validación fallida)
     */
    public String confirmarRegistroYObtenerMensajeAlertaOpcional() {

        // 1. Scroll al botón Register
        WebElement botonRegistro = scrollToElement(btnRegister);

        // 2. Clic en el botón cuando esté listo
        wait.until(ExpectedConditions.elementToBeClickable(botonRegistro)).click();
        pausa();

        try {
            // 3. Espera una alerta (registro exitoso)
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
            Alert alert = shortWait.until(ExpectedConditions.alertIsPresent());

            String text = alert.getText();
            System.out.println("Texto de la alerta: " + text);
            alert.accept();
            pausa();
            return text;  // flujo exitoso

        } catch (TimeoutException e) {
            // No hubo alerta → puede ser CAPTCHA o error de contraseña
            System.out.println("No apareció alerta: se asume CAPTCHA NO marcado o error de datos.");
            return null;  // flujo alterno
        }
    }

    /**
     * Obtiene el mensaje de error mostrado cuando el CAPTCHA no se marca.
     */
    public String obtenerMensajeCaptcha() {
        pausa();
        try {
            WebElement mensaje = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(lblMensaje)
            );
            return mensaje.getText();
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Obtiene el mensaje de validación de contraseña inválida
     * (mismo elemento que muestra mensajes de CAPTCHA).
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
