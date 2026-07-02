# Automatización OpenCart

Automatización de pruebas E2E con Selenium, Cucumber y Page Object Model sobre [OpenCart demo](https://opencart.abstracta.us/).

## Suites

| Tag | Feature | Descripción |
|-----|---------|-------------|
| `@SuiteRegistro` | `Login.feature` | Login y registro de usuario |
| `@SuiteCompra` | `Compra.feature` | Compra guest checkout |
| `@SuiteWishList` | `WishList.feature` | Wish list y compra logeada |

## Estructura

```
src/test/
├── data/OpenCart/opencartUserData.json
├── java/
│   ├── constants/          Constant, Navegador
│   ├── driverConfig/       DriverContext, DriverManager
│   ├── pages/OpenCart/     POM por módulo
│   ├── runners/            WebBaseRunner
│   ├── steps/
│   │   ├── Hooks.java
│   │   └── OpenCart/       Step definitions
│   └── util/               MetodosGenericos, OpenCart*
└── resources/features/OpenCart/
    ├── Login.feature
    ├── Compra.feature
    └── WishList.feature
```

## Requisitos

- Java 17+
- Gradle

## Ejecución

### Todos los tests (regresión completa)

```powershell
.\gradlew.bat runWithCucumber -Ptags="@OpenCart" -Pnav=Chrome -Penv=qa
```

### Smoke test (flujos críticos)

```powershell
.\gradlew.bat runWithCucumber -Ptags="@SmokeTest" -Pnav=Chrome -Penv=qa
```

### Por suite

```powershell
.\gradlew.bat runWithCucumber -Ptags="@SuiteRegistro" -Pnav=Chrome -Penv=qa
.\gradlew.bat runWithCucumber -Ptags="@SuiteCompra" -Pnav=Chrome -Penv=qa
.\gradlew.bat runWithCucumber -Ptags="@SuiteWishList" -Pnav=Chrome -Penv=qa
```

### Por caso

```powershell
.\gradlew.bat runWithCucumber -Ptags="@LOGIN-01" -Pnav=Chrome -Penv=qa
.\gradlew.bat runWithCucumber -Ptags="@COMPRA-01" -Pnav=Chrome -Penv=qa
.\gradlew.bat runWithCucumber -Ptags="@WISHLIST-01" -Pnav=Chrome -Penv=qa
```

## Tags

| Tag | Uso |
|-----|-----|
| `@OpenCart` | Todos los escenarios del framework |
| `@Regression` | Regresión completa (features Login, Compra, WishList) |
| `@SmokeTest` | Smoke: LOGIN-01, COMPRA-01, WISHLIST-01 |
| `@SuiteRegistro` | Feature Login (login + registro) |
| `@SuiteCompra` | Feature Compra guest |
| `@SuiteWishList` | Feature Wish List |
| `@LOGIN-01` / `@REGISTRO-02` | Casos individuales Login |
| `@COMPRA-01` | Caso Compra |
| `@WISHLIST-01` | Caso Wish List |

Parámetros opcionales:
- `nav`: Chrome (default), Firefox, Edge
- `env`: qa (default)

## Reportes

Los resultados se generan en `results/` (JSON, JUnit XML). Allure se integra en la tarea `runWithCucumber`.
