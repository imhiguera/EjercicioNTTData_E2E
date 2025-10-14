PROYECTO: EJERCICIO 1. AUTOMATIZACION E2E Saucedemo con Serenity BDD (Screenplay) + JUnit 5 + Gradle

=============================================================
1) VERSIONES DE TECNOLOGÍAS UTILIZADAS
=============================================================
- Java JDK: 17
- Gradle Wrapper: provisto por el proyecto (Gradle 8.x)
- Serenity BDD: 4.2.34
  - serenity-junit5, serenity-screenplay, serenity-ensure
- Selenium Java: 4.36.0
- Logback (SLF4J provider): 1.5.12
- Navegador: Google Chrome (probado con 141.x) / Chrome for Testing
- SO: Windows 11 / macOS / Linux (cualquiera con JDK 17)

NOTA sobre advertencia CDP:
Si Chrome está en 141 y Selenium aún no mapea CDP 141, verás un WARNING. No afecta la ejecución WebDriver estándar.
Se puede ignorar o ejecutar con Chrome 140/Chrome for Testing, o actualizar Selenium cuando publique soporte.

=============================================================
2) PRE-REQUISITOS
=============================================================
- Tener instalado Java 17 (JAVA_HOME apuntando a JDK 17).
- Tener Google Chrome instalado.
- Permitir que el Gradle Wrapper descargue dependencias en el primer run (internet requerido).
- IntelliJ IDEA para importar el proyecto Gradle.

=============================================================
3) CÓMO OBTENER EL PROYECTO
=============================================================
- Clonar tu repositorio público donde subas este proyecto.

Estructura:
  /
  ├─ build.gradle
  ├─ settings.gradle
  ├─ serenity.conf
  └─ src/test/java/io/isabel/saucedemo/...
     ├─ ui/ (Targets)
     ├─ tasks/ (Tasks Screenplay)
     ├─ questions/ (Preguntas Screenplay)
     └─ tests/ (JUnit 5)

=============================================================
4) CONFIGURACIÓN CLAVE (ya incluida)
=============================================================
- build.gradle:
  - Plugin Serenity, dependencias y toolchain Java 17.
  - Logback como provider de SLF4J.
- serenity.conf:
  - Driver: Chrome
  - Base URL: https://www.saucedemo.com/
  - Screenshots: FOR_EACH_ACTION (se pueden ajustar).

=============================================================
5) EJECUCIÓN – PASO A PASO
=============================================================
Opción 1 – Desde la terminal
Windows:
  gradlew.bat clean test

macOS/Linux:
  ./gradlew clean test

Opción 2 – Desde IntelliJ IDEA
- File → Open → Selecciona la carpeta del proyecto
- IntelliJ detecta Gradle → “Open as Project”
- Abre la clase de test (p.ej., CompraE2ETest) y ejecuta con el ícono ▶


=============================================================
6) REPORTE SERENITY
=============================================================
Al finalizar la ejecución:
- Abre: build/reports/serenity/index.html
- Se puede observar pasos, capturas, tiempos y resultados del flujo.

=============================================================
7) ESCENARIO AUTOMATIZADO (E2E)
=============================================================
- Login con: standard_user / secret_sauce
- Agregar “Sauce Labs Backpack” y “Sauce Labs Bike Light”
- Ir al carrito
- Completar el formulario de checkout (First Name, Last Name, Postal Code)
- Finalizar la compra y validar: “THANK YOU FOR YOUR ORDER”

Notas de estabilidad implementadas:
- Selectores con atributos data-test.
- Esperas explícitas (WaitUntil) + Scroll para asegurar visibilidad.
- Validación de ítems de carrito por nombres/conteo (no dependemos del badge).

=============================================================
8) PUBLICAR EN GITHUB (opcional)
=============================================================
git init
git add .
git commit -m "Saucedemo E2E – Serenity BDD"
git branch -M main
git remote add origin https://github.com/<tu-usuario>/<tu-repo>.git
git push -u origin main

=============================================================
9) TROUBLESHOOTING
=============================================================
- CDP warning (Chrome 141): es informativo. Usa headless o Chrome for Testing 140 si molestara.
- “NoSuchElementException”: revisa que estés en la URL esperada (inventory.html / cart.html / checkout-step-one.html),
  y aumenta el timeout (20–30s) en WaitUntil si tu red es lenta.
- Viewport pequeño: usa headless con --window-size=1920,1080 o agrega Scroll.to(elemento).
- SLF4J “no providers”: resuelto con logback-classic 1.5.12 en testRuntimeOnly.
