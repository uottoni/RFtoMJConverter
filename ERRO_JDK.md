# ERRO: Falta o JDK (Java Development Kit)

## O Problema

Você tem o JRE (Java Runtime Environment), mas precisa do **JDK completo** para compilar mods.

O JRE só executa programas Java, mas não tem o compilador necessário.

## Solução

### 1. Baixar e Instalar o JDK 8

Escolha uma destas opções:

**Opção A: Temurin (Recomendado - Grátis)**
- Link: https://adoptium.net/temurin/releases/?version=8
- Baixe: **Windows x64 JDK** (arquivo .msi)
- Execute o instalador
- **IMPORTANTE**: Marque a opção "Set JAVA_HOME variable"

**Opção B: Oracle JDK 8**
- Link: https://www.oracle.com/java/technologies/javase/javase8-archive-downloads.html
- Baixe: **Windows x64 JDK**
- Requer conta Oracle (grátis)

### 2. Configurar JAVA_HOME Manualmente (se necessário)

Depois de instalar o JDK:

1. Pressione **Win + Pause** ou abra Configurações do Sistema
2. Clique em **Configurações avançadas do sistema**
3. Clique em **Variáveis de Ambiente**
4. Em **Variáveis do Sistema**, clique em **Novo**:
   - Nome: `JAVA_HOME`
   - Valor: `C:\Program Files\Java\jdk1.8.0_XXX` (caminho do JDK)
5. Edite a variável **Path** e adicione:
   - `%JAVA_HOME%\bin`
6. Clique em **OK** em todas as janelas

### 3. Verificar a Instalação

Abra um **NOVO** PowerShell (feche o antigo) e teste:

```powershell
java -version
javac -version
echo $env:JAVA_HOME
```

Deve mostrar algo como:
```
java version "1.8.0_XXX"
javac 1.8.0_XXX
C:\Program Files\Java\jdk1.8.0_XXX
```

### 4. Compilar o Mod

Depois de configurar o JDK, execute:

```powershell
cd "d:\source\docling tests\RFtoMJConverter"
.\compilar.bat
```

## Verificação Rápida

Seu JAVA_HOME atual está em:
```
C:\Program Files\Java\jre1.8.0_481
```

Precisa apontar para uma pasta **jdk** (não jre), tipo:
```
C:\Program Files\Java\jdk1.8.0_481
```

## Atalho Rápido

Se você já tem o JDK instalado em outro local, pode definir temporariamente:

```powershell
$env:JAVA_HOME = "C:\Program Files\Java\jdk1.8.0_XXX"
cd "d:\source\docling tests\RFtoMJConverter"
.\gradlew.bat setupDecompWorkspace
```

(Substitua XXX pela versão correta do seu JDK)
