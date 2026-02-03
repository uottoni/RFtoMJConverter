# Guia de Compilação - Windows 11

## Pré-requisitos

Você precisa ter instalado:
- **Java JDK 8** (obrigatório para Minecraft 1.12.2)
  - Download: https://www.oracle.com/java/technologies/javase/javase8-archive-downloads.html
  - Ou: https://adoptium.net/temurin/releases/?version=8

## Método 1: Usando o script automático (MAIS FÁCIL)

1. Abra o PowerShell ou Prompt de Comando
2. Navegue até a pasta do mod:
   ```cmd
   cd "d:\source\docling tests\RFtoMJConverter"
   ```
3. Execute o script:
   ```cmd
   compilar.bat
   ```

O script irá automaticamente:
- Verificar se o Java está instalado
- Configurar o workspace
- Compilar o mod
- Mostrar onde o arquivo JAR foi criado

## Método 2: Compilação manual

1. **Verifique se o Java está instalado:**
   ```cmd
   java -version
   ```
   Deve mostrar Java 1.8.x

2. **Configure o workspace (primeira vez apenas):**
   ```cmd
   gradlew.bat setupDecompWorkspace
   ```
   Isso pode levar 10-20 minutos na primeira execução.

3. **Compile o mod:**
   ```cmd
   gradlew.bat build
   ```

4. **Encontre o JAR compilado:**
   O arquivo estará em: `build\libs\rfmjconverter-1.0.jar`

## Método 3: Sem Gradle Wrapper

Se o gradlew.bat não funcionar, instale o Gradle manualmente:

1. **Baixe o Gradle 4.9:**
   https://gradle.org/releases/

2. **Extraia para uma pasta** (ex: C:\Gradle)

3. **Adicione ao PATH:**
   - Painel de Controle → Sistema → Configurações Avançadas
   - Variáveis de Ambiente
   - Adicione `C:\Gradle\bin` ao PATH

4. **Use `gradle` em vez de `gradlew.bat`:**
   ```cmd
   gradle setupDecompWorkspace
   gradle build
   ```

## Solução de Problemas

### "Java não encontrado"
- Instale o Java JDK 8
- Adicione JAVA_HOME às variáveis de ambiente apontando para a pasta do JDK

### "Erro de download"
- Verifique sua conexão com internet
- Algumas dependências são grandes e podem levar tempo

### "OutOfMemoryError"
- Edite `gradle.properties` e aumente a memória:
  ```
  org.gradle.jvmargs=-Xmx4G
  ```

## Após compilar

1. Copie o arquivo JAR de `build\libs\rfmjconverter-1.0.jar`
2. Cole na pasta `mods` da sua instalação do Minecraft
3. Certifique-se de ter Forge, BuildCraft e Big Reactors instalados
4. Inicie o jogo!
