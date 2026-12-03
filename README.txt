Сборка:
1. Скачай официальный NeoForge MDK для 1.21.1:
   https://github.com/NeoForgeMDKs/MDK-1.21.1-ModDevGradle  (Code -> Download ZIP)
2. Из MDK возьми папки gradle/ и файлы gradlew, gradlew.bat.
3. Положи их в эту папку рядом с build.gradle.
   Если Gradle ругается на версию плагина net.neoforged.moddev, возьми номер версии из build.gradle MDK.
4. В терминале VS Code (в этой папке):  ./gradlew build   (Windows: .\gradlew.bat build)
5. Готовый jar: build/libs/nohotbarquickmove-1.0.0.jar
6. Положи jar в mods на сервере И у себя.