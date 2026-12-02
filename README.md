# Advent of Code DAM
Plugin fuente para IntelliJ IDEA 2026.2.2 (262). No es todavía un ZIP instalable.

## Compilar en Windows
1. Instala Gradle 9.2.1 y un JDK 25 (o usa el JBR 25 de IntelliJ si incluye javac). Configura JAVA_HOME y PATH.
2. Edita gradle.properties: ideaPath debe apuntar a la instalación real de IntelliJ (carpeta que contiene bin y lib).
3. Abre esta carpeta como proyecto Gradle. Ejecuta `gradle buildPlugin` en la terminal. Se necesita Internet para descargar el plugin de Gradle y dependencias.
4. El ZIP instalable aparecerá en build/distributions. Instálalo desde Settings > Plugins > engranaje > Install Plugin from Disk.
5. Para probar en un IDE aislado: `gradle runIde`. Comprueba también `gradle verifyPlugin` si configuras los IDE de verificación.

## Uso
Abre un proyecto Java y la ventana Advent DAM a la derecha. Actualizar recarga la URL configurada en Settings > Advent of Code DAM. Abrir web es la alternativa si JCEF no está disponible. Crear ejercicio permite elegir un día desbloqueado de 2026 y crea src/diaNN/Main.java sin sobrescribir archivos existentes. Si src no está marcado como raíz de fuentes, márcalo manualmente. Para proyectos Maven/Gradle con otra estructura, mueve el archivo a la raíz de fuentes correspondiente.

La página remota mantiene sus animaciones, pistas y progreso mediante localStorage. La persistencia entre reinicios de JCEF debe comprobarse en el IDE real; no se sincroniza con el navegador externo. El bloqueo de la web sigue siendo del lado cliente. No se incluyen notificaciones de sistema ni integración directa del botón dentro de la página. La URL es configurable, pero la generación de ejercicios usa la edición 2026.

## Publicación
Tras compilar y probar, sube el ZIP de build/distributions a GitHub Releases o JetBrains Marketplace. Revisa compatibilidad, licencia, autor y descripción antes de publicar. No subas este ZIP de fuentes como plugin instalable.

## Estado
No compilado ni probado: el entorno de creación no dispone del SDK 262, Gradle ni acceso a sus descargas. La configuración Gradle y las APIs deben validarse contra el IDE indicado.
