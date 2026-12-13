# Juls Dynamic Island

Aplicación Android nativa inspirada en la experiencia Dynamic Island: una cápsula interactiva, configurable y extensible para mostrar actividades y controles del teléfono.

> Proyecto independiente. No es una copia ni una redistribución del código de Arusaky/Dynamic-Island-. La implementación se desarrollará desde cero, tomando como referencia únicamente las categorías de funciones observadas y respetando las licencias de terceros.

## Estado

**Fase 0.1 — base Android y modelo común.** La aplicación ya cuenta con una pantalla de demostración en Compose, una configuración inicial de compilación y un modelo de dominio compartido (`IslandActivity` / `IslandActivityType`) para representar actividades. La cápsula todavía no es una superposición global y los controles multimedia son demostrativos. Las integraciones reales se incorporarán por etapas, con permisos explícitos y pruebas en dispositivos.

## Tecnologías

- Kotlin
- Jetpack Compose y Material 3
- Android Gradle Plugin
- Arquitectura modular por funcionalidades

## Requisitos de desarrollo

- Android Studio compatible con Android Gradle Plugin 8.13
- JDK 17
- Android SDK 36

## Compilar

Abre el proyecto en Android Studio y ejecuta la configuración Gradle. También se puede compilar mediante el workflow de GitHub Actions.

## Privacidad y permisos

La aplicación solicitará cada permiso únicamente cuando una función que lo necesite sea activada por el usuario. No se habilitarán servicios de accesibilidad, lectura de llamadas, contactos ni instalación de paquetes de forma silenciosa.

## Próximas etapas

1. Base visual de la cápsula y pantalla de ajustes.
2. Motor de estados y animaciones.
3. Integración de multimedia y notificaciones.
4. Llamadas, alarmas, temporizadores y eventos del sistema.
5. Personalización avanzada, accesibilidad y pruebas.
6. APK de lanzamiento y documentación de privacidad.
