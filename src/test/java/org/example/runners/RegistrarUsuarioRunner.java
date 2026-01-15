package org.example.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/RegisterUser.feature", // o la ruta a tus .feature
        glue = "org.example",                     // paquete raíz de steps y hooks
        monochrome = true
        // NO pongas plugin aquí: Serenity genera el reporte solo
)
public class RegistrarUsuarioRunner {
}
