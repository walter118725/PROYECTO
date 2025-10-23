# 🚀 Guía de Instalación Rápida - Maven en Windows

Esta guía te ayudará a instalar Maven para poder ejecutar el Sistema de Biblioteca.

## ⬇️ Paso 1: Descargar Maven

1. Ve a la página oficial: [Apache Maven Download](https://maven.apache.org/download.cgi)
2. Descarga el archivo **Binary zip archive**: `apache-maven-X.X.X-bin.zip`

## 📁 Paso 2: Instalar Maven

1. **Extrae el archivo** en una carpeta permanente, por ejemplo:
   ```
   C:\Program Files\Apache\maven\
   ```

2. **Copia la ruta** donde extrajiste Maven:
   ```
   C:\Program Files\Apache\maven\apache-maven-3.9.5
   ```

## ⚙️ Paso 3: Configurar Variables de Entorno

### Método Gráfico:
1. **Abre** "Variables de entorno del sistema"
   - Presiona `Win + R`
   - Escribe: `sysdm.cpl`
   - Clic en "Variables de entorno"

2. **Crear MAVEN_HOME**:
   - En "Variables del sistema" → "Nueva"
   - **Nombre:** `MAVEN_HOME`
   - **Valor:** `C:\Program Files\Apache\maven\apache-maven-3.9.5`

3. **Editar PATH**:
   - Busca "Path" en variables del sistema
   - Clic en "Editar"
   - Clic en "Nuevo"
   - Agrega: `%MAVEN_HOME%\bin`

### Método por PowerShell (Alternativo):
```powershell
# Ejecutar como Administrador
[Environment]::SetEnvironmentVariable("MAVEN_HOME", "C:\Program Files\Apache\maven\apache-maven-3.9.5", "Machine")
[Environment]::SetEnvironmentVariable("PATH", $env:PATH + ";%MAVEN_HOME%\bin", "Machine")
```

## ✅ Paso 4: Verificar Instalación

1. **Cierra y abre** una nueva ventana de PowerShell
2. **Ejecuta**:
   ```powershell
   mvn -version
   ```
3. **Deberías ver** algo como:
   ```
   Apache Maven 3.9.5
   Maven home: C:\Program Files\Apache\maven\apache-maven-3.9.5
   Java version: 17.0.8, vendor: Eclipse Adoptium
   ```

## 🎯 Paso 5: Ejecutar el Proyecto

Una vez instalado Maven:

```powershell
# Navegar al proyecto
cd "c:\Users\kathy\OneDrive\Escritorio\ESCUELA IDAT\DESARROLLO DE LOS COMPONENTES DEL NEGOCIO\PROYECTO"

# Compilar el proyecto
mvn clean compile

# Ejecutar la aplicación
mvn spring-boot:run
```

## 🌐 Paso 6: Acceder a la Aplicación

1. **Abre tu navegador**
2. **Ve a:** http://localhost:8080
3. **Login con:**
   - Usuario: `admin`
   - Contraseña: `admin123`

## 🔧 Solución de Problemas

### Problema: "mvn no se reconoce"
- Verifica que agregaste `%MAVEN_HOME%\bin` al PATH
- Reinicia PowerShell completamente
- Verifica que MAVEN_HOME apunta a la carpeta correcta

### Problema: "JAVA_HOME no está definido"
```powershell
# Verificar Java
java -version

# Si no tienes Java 17+, descargar de:
# https://adoptium.net/temurin/releases/
```

### Problema: "No se puede conectar a repositorios"
- Verifica tu conexión a internet
- Maven descarga dependencias automáticamente la primera vez

## 📋 Resumen de Comandos Útiles

```powershell
# Verificar Maven
mvn -version

# Limpiar proyecto
mvn clean

# Compilar
mvn compile

# Ejecutar tests
mvn test

# Ejecutar aplicación
mvn spring-boot:run

# Crear JAR
mvn package
```

## 🎉 ¡Listo!

Ahora tienes todo configurado para desarrollar con Spring Boot y Maven.

**Siguiente paso:** Ejecuta `mvn spring-boot:run` y ¡disfruta tu sistema de biblioteca!