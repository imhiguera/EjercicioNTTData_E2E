PROYECTO: Prueba E2E SauceDemo con Serenity BDD, Screenplay y Cucumber
AUTORA: Isabel Higuera
FECHA: Octubre 2025

------------------------------------------
1. DESCRIPCIÓN
------------------------------------------
Este proyecto automatiza el flujo de compra completo en el sitio https://www.saucedemo.com
utilizando el patrón Screenplay de Serenity BDD, integrando Cucumber para la definición
de escenarios en lenguaje Gherkin.

El flujo cubre:
- Inicio de sesión con usuario estándar.
- Selección de dos productos ("Backpack" y "Bike Light").
- Verificación del carrito con los dos items.
- Finalización de la compra con datos de cliente.
- Validación del mensaje de confirmación "Thank you for your order!".

------------------------------------------
2. TECNOLOGÍAS Y VERSIONES
------------------------------------------
- Java JDK 17
- Gradle 8.x
- Serenity BDD 4.2.34
- Serenity Screenplay 4.2.34
- Serenity Cucumber 4.2.34
- Cucumber 7.14.0
- JUnit 5.10.2
- Selenium WebDriver 4.x
- ChromeDriver / Google Chrome 133+
- Logback 1.5.6

------------------------------------------
3. ESTRUCTURA DEL PROYECTO
------------------------------------------
src/test/java/io/isabel/saucedemo/
 ├── tests/               → Clases JUnit (CompraE2ETest)
 ├── stepdefinitions/     → Definiciones de pasos Cucumber
 ├── tasks/               → Acciones del actor (Screenplay)
 ├── questions/           → Consultas/validaciones (Screenplay)
 ├── ui/                  → Localizadores de la aplicación
 └── CucumberTestSuite.java → Runner JUnit Platform para Cucumber

src/test/resources/
 ├── features/compra_e2e.feature → Escenario BDD
 └── junit-platform.properties   → Configuración de Cucumber + Serenity

------------------------------------------
4. CONFIGURACIÓN GRADLE
------------------------------------------
build.gradle (fragmento principal):
---------------------------------------------------
plugins {
    id 'java'
    id 'net.serenity-bdd.serenity-gradle-plugin' version '4.2.34'
}

repositories {
    mavenCentral()
    gradlePluginPortal()
}

dependencies {
    testImplementation 'net.serenity-bdd:serenity-core:4.2.34'
    testImplementation 'net.serenity-bdd:serenity-junit5:4.2.34'
    testImplementation 'net.serenity-bdd:serenity-screenplay:4.2.34'
    testImplementation 'net.serenity-bdd:serenity-screenplay-webdriver:4.2.34'
    testImplementation 'net.serenity-bdd:serenity-cucumber:4.2.34'
    testImplementation 'net.serenity-bdd:serenity-ensure:4.2.34'
    testImplementation 'io.cucumber:cucumber-java:7.14.0'
    testImplementation 'io.cucumber:cucumber-junit-platform-engine:7.14.0'
    testImplementation 'org.junit.jupiter:junit-jupiter:5.10.2'
    testRuntimeOnly 'ch.qos.logback:logback-classic:1.5.6'
}

test {
    useJUnitPlatform()
    systemProperty "cucumber.publish.quiet", "true"
}
---------------------------------------------------

------------------------------------------
5. CÓMO EJECUTAR LAS PRUEBAS
------------------------------------------
Desde IntelliJ IDEA:
  - Abrir la clase: io.isabel.saucedemo.CucumberTestSuite
  - Clic derecho → Run ‘CucumberTestSuite’

O desde terminal (recomendado):
  gradlew clean test aggregate

------------------------------------------
6. REPORTES
------------------------------------------
- Reporte Serenity (con capturas y pasos detallados):
  build/reports/serenity/index.html

- Reporte Cucumber puro:
  build/cucumber/cucumber-html-report.html
  build/cucumber/cucumber.json
  build/cucumber/cucumber.xml

Para abrirlos:
  - En Windows: doble clic o `start build\reports\serenity\index.html`
  - En IntelliJ: clic derecho → Open in Browser → Chrome/Edge

------------------------------------------
7. NOTAS
------------------------------------------
✔ El runner usa @Cucumber con configuración en junit-platform.properties.
✔ El plugin `io.cucumber.core.plugin.SerenityReporter` enlaza Cucumber con Serenity.
✔ Los tests deben ejecutarse con JUnit Platform (Gradle usaJUnitPlatform()).
✔ Los reportes se regeneran automáticamente en cada ejecución.
