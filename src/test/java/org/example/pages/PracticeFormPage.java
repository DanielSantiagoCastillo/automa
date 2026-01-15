package org.example.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.nio.file.Paths;
import java.time.Duration;

/**
 * Page Object que modela el formulario "Practice Form" de DemoQA.
 * Contiene las acciones principales necesarias para completar el formulario:
 * ingreso de datos, selección de opciones, carga de archivo y envío del formulario.
 */
public class PracticeFormPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Localizadores de todos los campos del formulario.
     */
    private final By inputFirstName      = By.id("firstName");
    private final By inputLastName       = By.id("lastName");
    private final By inputEmail          = By.id("userEmail");
    private final By inputMobileNumber   = By.id("userNumber");
    private final By inputDateOfBirth    = By.id("dateOfBirthInput");
    private final By inputSubjects       = By.id("subjectsInput");
    private final By inputCurrentAddress = By.id("currentAddress");
    private final By inputUploadPicture  = By.id("uploadPicture");
    private final By dropdownState       = By.id("state");
    private final By dropdownCity        = By.id("city");
    private final By btnSubmit           = By.id("submit");

    /**
     * Localizador del título del modal que aparece al enviar el formulario.
     */
    private final By modalTitle = By.id("example-modal-sizes-title-lg");

    /**
     * Inicializa WebDriver y WebDriverWait con timeout de 10 segundos.
     */
    public PracticeFormPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Pausa fija de 1 segundo como medida auxiliar.
     */
    private void pausa() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // ------------------------------------------------------------------------
    // Helpers reutilizables
    // ------------------------------------------------------------------------

    /**
     * Espera a que un elemento sea visible y lo retorna.
     */
    private WebElement waitVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Espera a que un elemento sea clickeable y lo retorna.
     */
    private WebElement waitClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    /**
     * Limpia un campo y escribe texto.
     */
    private void write(By locator, String text) {
        WebElement element = waitVisible(locator);
        element.clear();
        element.sendKeys(text);
    }

    /**
     * Da click con scroll automático para evitar que el elemento quede fuera de vista.
     */
    private void click(By locator) {
        WebElement element = waitClickable(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        element.click();
    }

    // ------------------------------------------------------------------------
    // Acciones principales para Steps de Cucumber/Screenplay
    // ------------------------------------------------------------------------

    /**
     * Abre la URL del formulario.
     */
    public void abrirPaginaPracticeForm() {
        driver.get("https://demoqa.com/automation-practice-form");
        pausa();
    }

    /**
     * Escribe el nombre.
     */
    public void escribirFirstName(String firstName) {
        write(inputFirstName, firstName);
        pausa();
    }

    /**
     * Escribe el apellido.
     */
    public void escribirLastName(String lastName) {
        write(inputLastName, lastName);
        pausa();
    }

    /**
     * Escribe el email.
     */
    public void escribirEmail(String email) {
        write(inputEmail, email);
        pausa();
    }

    /**
     * Selecciona un género según el texto de la label: Male, Female u Other.
     */
    public void seleccionarGenero(String gender) {
        By genderOption = By.xpath(
                "//label[contains(@class,'custom-control-label') and normalize-space()='" + gender + "']"
        );
        click(genderOption);
        pausa();
    }

    /**
     * Escribe el número de celular.
     */
    public void escribirMobileNumber(String mobileNumber) {
        write(inputMobileNumber, mobileNumber);
        pausa();
    }

    /**
     * Selecciona la fecha de nacimiento escribiendo directamente en el input.
     * Ejemplo válido: "14 Jan 2026".
     */
    public void seleccionarFechaNacimiento(String fechaNacimiento) {
        WebElement dateInput = waitVisible(inputDateOfBirth);
        dateInput.sendKeys(Keys.CONTROL + "a");
        dateInput.sendKeys(fechaNacimiento);
        dateInput.sendKeys(Keys.ENTER);
        pausa();
    }

    /**
     * Escribe un subject y confirma con ENTER.
     */
    public void escribirSubject(String subject) {
        WebElement subjects = waitVisible(inputSubjects);
        subjects.sendKeys(subject);
        subjects.sendKeys(Keys.ENTER);
        pausa();
    }

    /**
     * Selecciona múltiples hobbies con base en una lista separada por comas.
     * Ejemplo: "Sports, Reading, Music".
     */
    public void seleccionarHobbies(String hobbies) {
        String[] hobbiesArray = hobbies.split(",");
        for (String hobby : hobbiesArray) {
            String trimmed = hobby.trim();
            if (!trimmed.isEmpty()) {
                By hobbyOption = By.xpath(
                        "//label[contains(@class,'custom-control-label') and normalize-space()='" + trimmed + "']"
                );
                click(hobbyOption);
            }
        }
        pausa();
    }

    /**
     * Carga una imagen válida desde el directorio de recursos.
     */
    public void cargarImagenValida() {
        String path = Paths.get("src/test/resources/data/foto.png")
                .toAbsolutePath()
                .toString();

        WebElement upload = waitVisible(inputUploadPicture);
        upload.sendKeys(path);
        pausa();
    }

    /**
     * Escribe la dirección actual.
     */
    public void escribirCurrentAddress(String currentAddress) {
        write(inputCurrentAddress, currentAddress);
        pausa();
    }

    /**
     * Selecciona un estado utilizando el dropdown dinámico.
     */
    public void seleccionarEstado(String state) {
        click(dropdownState);

        By optionState = By.xpath(
                "//div[contains(@id,'react-select-3-option') and normalize-space()='" + state + "']"
        );
        click(optionState);
        pausa();
    }

    /**
     * Selecciona una ciudad correspondiente al estado.
     */
    public void seleccionarCiudad(String city) {
        click(dropdownCity);

        By optionCity = By.xpath(
                "//div[contains(@id,'react-select-4-option') and normalize-space()='" + city + "']"
        );
        click(optionCity);
        pausa();
    }

    /**
     * Envía el formulario.
     */
    public void clickSubmit() {
        click(btnSubmit);
        pausa();
    }

    /**
     * Obtiene el texto del modal que confirma el registro exitoso.
     */
    public String obtenerMensajeRegistroExitoso() {
        WebElement title = waitVisible(modalTitle);
        return title.getText();
    }
}
