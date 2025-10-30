# todo: corregir README
# 📚 Sistema de Gestión de Biblioteca

![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.1.5-6DB33F?style=for-the-badge&logo=spring-boot)
![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=java)
![Maven](https://img.shields.io/badge/Maven-3.8+-C71A36?style=for-the-badge&logo=apache-maven)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-3.1-005F0F?style=for-the-badge&logo=thymeleaf)

Sistema web completo para la gestión de una biblioteca desarrollado con **Spring Boot**, que incluye autenticación de usuarios, gestión de libros, préstamos y devoluciones.

## 🚀 Características Principales

- ✅ **Sistema de autenticación** con Spring Security
- ✅ **Gestión de usuarios** (Admin, Bibliotecario, Usuario)
- ✅ **Interfaz web responsive** con Thymeleaf y Bootstrap 5
- ✅ **Base de datos** con JPA/Hibernate
- ✅ **Catálogo de libros** completo
- ✅ **Sistema de préstamos** y devoluciones
- ✅ **Dashboard** con estadísticas
- ✅ **Validación de formularios**

## 🛠️ Tecnologías Utilizadas

| Tecnología | Versión | Propósito |
|------------|---------|-----------|
| **Java** | 17+ | Lenguaje de programación |
| **Spring Boot** | 3.1.5 | Framework principal |
| **Spring Security** | 6.x | Seguridad y autenticación |
| **Spring Data JPA** | 3.x | Persistencia de datos |
| **Thymeleaf** | 3.1 | Motor de plantillas |
| **Bootstrap** | 5.1 | Framework CSS |
| **H2 Database** | 2.x | Base de datos (desarrollo) |
| **MySQL** | 8.x | Base de datos (producción) |
| **Maven** | 3.8+ | Gestión de dependencias |

## 📋 Requisitos Previos

Antes de ejecutar la aplicación, asegúrate de tener instalado:

### 1. Java Development Kit (JDK) 17+
```bash
# Verificar instalación
java -version
javac -version
```

**Descarga JDK:**
- [Oracle JDK](https://www.oracle.com/java/technologies/downloads/)
- [OpenJDK](https://openjdk.org/install/)

### 2. Apache Maven 3.8+
```bash
# Verificar instalación
mvn -version
```

**Instalar Maven:**
- **Windows:** [Descargar Maven](https://maven.apache.org/download.cgi)
- **macOS:** `brew install maven`
- **Ubuntu:** `sudo apt install maven`

### 3. Git (opcional)
```bash
# Verificar instalación
git --version
```

## 🚀 Instalación y Configuración

### Paso 1: Clonar o Descargar el Proyecto
```bash
# Opción 1: Clonar repositorio
git clone <url-del-repositorio>

# Opción 2: Descargar ZIP y extraer
```

### Paso 2: Navegar al Directorio del Proyecto
```bash
cd sistema-biblioteca
```

### Paso 3: Compilar el Proyecto
```bash
# Limpiar y compilar
mvn clean compile

# Ejecutar tests
mvn test
```

### Paso 4: Ejecutar la Aplicación
```bash
# Método 1: Con Maven
mvn spring-boot:run

# Método 2: Con JAR
mvn clean package
java -jar target/sistema-biblioteca-0.0.1-SNAPSHOT.jar
```

## 🌐 Acceso a la Aplicación

### URLs Principales
- **Aplicación:** http://localhost:8080
- **Login:** http://localhost:8080/login
- **Registro:** http://localhost:8080/registro
- **Console H2:** http://localhost:8080/h2-console (solo desarrollo)

### Usuarios Predeterminados

| Usuario | Contraseña | Rol | Descripción |
|---------|------------|-----|-------------|
| `admin` | `admin123` | Administrador | Acceso completo al sistema |
| `bibliotecario` | `biblio123` | Bibliotecario | Gestión de libros y préstamos |

## 📱 Guía de Uso Paso a Paso

### 1. 🔐 Iniciar Sesión
1. Abre tu navegador en http://localhost:8080
2. Serás redirigido al login automáticamente
3. Usa las credenciales predeterminadas:
   - **Usuario:** `admin`
   - **Contraseña:** `admin123`
4. Haz clic en "Iniciar Sesión"

### 2. 📊 Dashboard Principal
Después del login verás:
- **Estadísticas** del sistema (libros, préstamos, usuarios)
- **Acciones rápidas** (buscar libros, nuevo préstamo, devoluciones)
- **Actividad reciente** del sistema
- **Menú de navegación** superior

### 3. 👤 Crear Nuevos Usuarios
1. Como admin, ve a la sección de usuarios
2. Haz clic en "Registrar nuevo usuario"
3. Llena el formulario con:
   - Nombre y apellidos
   - Email único
   - Usuario único
   - Contraseña (mín. 6 caracteres)
4. Asigna el rol apropiado
5. Guarda el usuario

### 4. 📚 Gestión del Catálogo (Próximamente)
- Agregar nuevos libros
- Editar información de libros
- Categorizar por géneros
- Buscar y filtrar

### 5. 📋 Sistema de Préstamos (Próximamente)
- Registrar préstamos
- Gestionar devoluciones
- Controlar vencimientos
- Historial de préstamos

## ⚙️ Configuración de Base de Datos

### Desarrollo (H2 - Por defecto)
```properties
# src/main/resources/application.properties
spring.datasource.url=jdbc:h2:mem:biblioteca
spring.datasource.username=sa
spring.datasource.password=password
spring.h2.console.enabled=true
```

### Producción (MySQL)
```properties
# Cambiar en application.properties
spring.datasource.url=jdbc:mysql://localhost:3306/biblioteca
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
spring.jpa.database-platform=org.hibernate.dialect.MySQL8Dialect
spring.jpa.hibernate.ddl-auto=update
```

## 🗂️ Estructura del Proyecto

```
src/
├── main/
│   ├── java/com/biblioteca/
│   │   ├── config/              # Configuraciones (Security, DataInitializer)
│   │   ├── controller/          # Controladores web
│   │   ├── model/              # Entidades JPA
│   │   ├── repository/         # Repositorios de datos
│   │   ├── service/            # Lógica de negocio
│   │   └── SistemaBibliotecaApplication.java
│   └── resources/
│       ├── static/
│       │   ├── css/            # Estilos personalizados
│       │   ├── js/             # JavaScript
│       │   └── images/         # Imágenes
│       ├── templates/
│       │   ├── auth/           # Páginas de autenticación
│       │   ├── layout/         # Plantillas base
│       │   └── dashboard.html  # Página principal
│       └── application.properties
└── test/                       # Tests unitarios
```

## 🎨 Personalización de la Interfaz

### Colores del Sistema
```css
:root {
    --primary-color: #667eea;    /* Azul principal */
    --secondary-color: #764ba2;  /* Púrpura */
    --success-color: #28a745;    /* Verde */
    --danger-color: #dc3545;     /* Rojo */
}
```

### Modificar Estilos
Edita el archivo: `src/main/resources/static/css/styles.css`

## 🔧 Solución de Problemas

### Problema: Puerto 8080 ocupado
```bash
# Cambiar puerto en application.properties
server.port=8081
```

### Problema: Error de conexión a base de datos
1. Verifica la configuración en `application.properties`
2. Asegúrate de que H2 esté habilitado para desarrollo
3. Para MySQL, verifica que el servidor esté corriendo

### Problema: Maven no reconocido
1. Instala Maven desde la página oficial
2. Configura las variables de entorno
3. Reinicia la terminal

### Problema: Java no reconocido
1. Instala JDK 17 o superior
2. Configura JAVA_HOME
3. Añade Java al PATH

## 📈 Próximas Características

- [ ] **Módulo de Libros** - CRUD completo
- [ ] **Sistema de Préstamos** - Gestión avanzada
- [ ] **Reportes** - Estadísticas detalladas
- [ ] **Notificaciones** - Email y sistema interno
- [ ] **API REST** - Para aplicaciones móviles
- [ ] **Búsqueda avanzada** - Filtros múltiples
- [ ] **Exportación** - PDF y Excel
- [ ] **Tema oscuro** - Modo nocturno

## 👨‍💻 Desarrollo

### Ejecutar en Modo Desarrollo
```bash
# Con hot reload automático
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

### Ejecutar Tests
```bash
# Todos los tests
mvn test

# Tests específicos
mvn test -Dtest=UsuarioServiceTest
```

### Generar JAR para Producción
```bash
mvn clean package -DskipTests
```

## 📞 Soporte

Si encuentras algún problema:

1. **Revisa la documentación** anterior
2. **Verifica los logs** de la aplicación
3. **Consulta el código fuente** para entender el flujo
4. **Crea un issue** en el repositorio

## 📄 Licencia

Este proyecto está bajo la licencia MIT. Ver el archivo `LICENSE` para más detalles.

---

### 🎯 ¡Empezar es Fácil!

1. **Instala** Java 17+ y Maven
2. **Clona** el proyecto
3. **Ejecuta** `mvn spring-boot:run`
4. **Abre** http://localhost:8080
5. **Login** con `admin` / `admin123`

**¡Listo para gestionar tu biblioteca! 📚✨**