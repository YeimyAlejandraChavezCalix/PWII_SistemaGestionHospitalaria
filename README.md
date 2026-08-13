# 🏥 Sistema de Gestión Hospitalaria

## Descripción

Sistema web completo para la gestión hospitalaria, desarrollado con **Java, JSF, PrimeFaces y SQLite**. Permite administrar pacientes, doctores, especialidades, citas médicas y consultas con una interfaz moderna y responsiva.

## Características Principales

✅ **Autenticación y Control de Acceso** - Login seguro con validación contra base de datos  
✅ **Gestión de Pacientes** - CRUD completo con validaciones  
✅ **Gestión de Doctores** - Registro por especialidad  
✅ **Gestión de Especialidades** - Creación y actualización de especialidades médicas  
✅ **Gestión de Citas** - Agendamiento y seguimiento de citas médicas  
✅ **Gestión de Consultas** - Registro de diagnósticos y tratamientos  
✅ **Dashboard Estadístico** - Gráficos y métricas en tiempo real  
✅ **Interfaz Responsiva** - Diseño moderno con CSS personalizado  
✅ **Control de Acceso por Roles** - Diferenciar entre ADMIN y USUARIO  
✅ **Base de Datos SQLite** - Inicialización automática de tablas y datos

## Tecnologías Utilizadas

| Tecnología | Versión | Propósito |
|:-----------|:--------|:---------|
| **Java** | 17 | Lenguaje principal |
| **Apache Maven** | 3.x | Gestor de dependencias y construcción |
| **Jakarta Faces (JSF)** | 4.1.3 | Framework web |
| **PrimeFaces** | 15.0.16 | Componentes visuales |
| **SQLite** | 3.45.0.0 | Base de datos |
| **JDBC** | - | Acceso a datos |
| **Apache Tomcat** | Compatible | Servidor de aplicaciones |
| **Jakarta Servlet** | 6.0.0 | API de servlets |
| **Apache Maven Compiler** | 3.11.0 | Compilación Java |

## Arquitectura del Proyecto

```
┌─────────────────────────────────────────────────────────────┐
│          Vista XHTML + PrimeFaces (JSF)                     │
├─────────────────────────────────────────────────────────────┤
│              Managed Beans (Controladores)                  │
├─────────────────────────────────────────────────────────────┤
│               Services (Lógica de Negocio)                  │
├─────────────────────────────────────────────────────────────┤
│            Data Access Objects - DAO (CRUD)                 │
├─────────────────────────────────────────────────────────────┤
│         JDBC + PreparedStatement (Seguridad)                │
├─────────────────────────────────────────────────────────────┤
│              SQLite (Base de Datos)                         │
└─────────────────────────────────────────────────────────────┘
```

### Componentes Principales

**1. Modelos (Data)**
- `Usuario.java` - Entidad de usuario
- `Rol.java` - Roles del sistema (ADMIN, USUARIO)
- `Paciente.java` - Información del paciente
- `Doctor.java` - Información del doctor
- `Especialidad.java` - Especialidades médicas
- `Cita.java` - Citas médicas
- `Consulta.java` - Registros de consultas

**2. Data Access Objects (DAO)**
- Acceso exclusivo a base de datos
- Uso de PreparedStatement para seguridad
- Operaciones CRUD completas
- Manejo de conexiones con try-with-resources

**3. Services**
- Lógica de negocio centralizada
- Orquestación entre DAO
- Validaciones de negocio

**4. Managed Beans**
- Controladores de la aplicación
- Gestión de sesiones
- Comunicación con vistas XHTML

**5. Vistas XHTML**
- Presentación con PrimeFaces
- DataTables con filtrado y paginación
- Diálogos modales para CRUD
- Componentes Calendar para fechas
- AJAX real con process y update

```

## Base de Datos SQLite

### Tablas

#### roles
```sql
id (INTEGER, PRIMARY KEY)
nombre (VARCHAR, UNIQUE)
```

#### usuarios
```sql
id (INTEGER, PRIMARY KEY)
nombre (VARCHAR)
usuario (VARCHAR, UNIQUE)
correo (VARCHAR)
password (VARCHAR)
id_rol (INTEGER, FOREIGN KEY → roles.id)
activo (INTEGER, 0=inactivo, 1=activo)
```

#### especialidades
```sql
id (INTEGER, PRIMARY KEY)
nombre (VARCHAR, UNIQUE)
descripcion (TEXT)
activo (INTEGER, 0=inactivo, 1=activo)
```

#### pacientes
```sql
id (INTEGER, PRIMARY KEY)
nombre (VARCHAR)
apellido (VARCHAR)
identidad (VARCHAR, UNIQUE)
fecha_nacimiento (DATE)
sexo (VARCHAR)
telefono (VARCHAR)
correo (VARCHAR)
direccion (TEXT)
activo (INTEGER, 0=inactivo, 1=activo)
```

#### doctores
```sql
id (INTEGER, PRIMARY KEY)
nombre (VARCHAR)
apellido (VARCHAR)
identidad (VARCHAR, UNIQUE)
telefono (VARCHAR)
correo (VARCHAR)
id_especialidad (INTEGER, FOREIGN KEY → especialidades.id)
activo (INTEGER, 0=inactivo, 1=activo)
```

#### citas
```sql
id (INTEGER, PRIMARY KEY)
id_paciente (INTEGER, FOREIGN KEY → pacientes.id)
id_doctor (INTEGER, FOREIGN KEY → doctores.id)
fecha (DATE)
hora (TIME)
motivo (TEXT)
estado (VARCHAR: PENDIENTE, CONFIRMADA, ATENDIDA, CANCELADA)
activo (INTEGER, 0=inactivo, 1=activo)
```

#### consultas
```sql
id (INTEGER, PRIMARY KEY)
id_cita (INTEGER, UNIQUE, FOREIGN KEY → citas.id)
diagnostico (TEXT)
tratamiento (TEXT)
observaciones (TEXT)
fecha_consulta (DATETIME)
activo (INTEGER, 0=inactivo, 1=activo)
```

## Instalación y Configuración

### Requisitos Previos

- **JDK 17+** instalado y en PATH
- **Apache Maven 3.8+** instalado
- **Apache Tomcat 10+** configurado en IntelliJ IDEA
- **Git** (opcional, para clonar el proyecto)

### Paso 1: Clonar o Descargar el Proyecto

```bash
git clone <URL del repositorio>
cd SistemaDeGestionHospitalaria
```

### Paso 2: Abrir en IntelliJ IDEA

1. Abre IntelliJ IDEA
2. Click en "Open" o "File → Open"
3. Selecciona la carpeta del proyecto
4. Espera a que Maven indexe las dependencias

### Paso 3: Compilar el Proyecto

```bash
mvn clean install
```

O desde IntelliJ:
- Click en "Maven" → "Reload Projects"

### Paso 4: Configurar Tomcat en IntelliJ

1. Click en "Run" → "Edit Configurations"
2. Click en "+" para agregar nueva configuración
3. Selecciona "Tomcat Server" → "Local"
4. Configure:
   - **Server**: Selecciona Tomcat (si no existe, descárgalo)
   - **Port**: 8080 (predeterminado)
   - **Application Context**: `/`
   - En la pestaña "Deployment": Selecciona "SistemaDeGestionHospitalaria:war (exploded)"
5. Click "OK"

### Paso 5: Ejecutar la Aplicación

1. Click en el botón "Run" ▶️ (o presiona Shift + F10)
2. Tomcat iniciará y compilará el proyecto
3. Se abrirá automáticamente en el navegador

### Paso 6: Acceder a la Aplicación

- **URL**: `http://localhost:8080/`
- **Redirige automáticamente a**: `http://localhost:8080/pages/login.xhtml`

## Usuario Inicial

**Credenciales de Administrador:**
- **Usuario**: `admin`
- **Contraseña**: `123456`
- **Rol**: ADMIN

> ⚠️ **IMPORTANTE**: Cambiar la contraseña después del primer acceso en producción.

## Características de Seguridad

✅ **PreparedStatement** - Prevención de SQL Injection  
✅ **Sesiones HTTP** - Control de acceso basado en sesión  
✅ **Cookies HTTP-Only** - Protección contra XSS  
✅ **Validación de Entrada** - En cliente y servidor  
✅ **Control de Acceso** - Por roles (ADMIN/USUARIO)  
✅ **Eliminación Lógica** - No se borran registros, se desactivan

## Funcionalidades Implementadas

### 1. Login
- ✅ Autenticación contra base de datos
- ✅ Validación de usuario y contraseña
- ✅ Verificación de usuario activo
- ✅ Mensajes de error personalizados
- ✅ Gestión de sesión

### 2. Dashboard
- ✅ Estadísticas en tarjetas (Pacientes, Doctores, Citas, Consultas)
- ✅ Citas pendientes destacadas
- ✅ Gráficos de citas por estado
- ✅ Datos reales desde SQLite

### 3. Pacientes
- ✅ Crear paciente
- ✅ Listar con DataTable paginada
- ✅ Editar información
- ✅ Desactivar paciente
- ✅ Validaciones de campo
- ✅ AJAX para actualización

### 4. Doctores
- ✅ Crear doctor
- ✅ Seleccionar especialidad de lista
- ✅ Listar todos con especialidad
- ✅ Editar doctor
- ✅ Desactivar doctor
- ✅ Filtrado en DataTable

### 5. Especialidades
- ✅ Crear especialidad
- ✅ Editar descripción
- ✅ Desactivar especialidad
- ✅ Lista para seleccionar en doctores
- ✅ Datos iniciales precargados

### 6. Citas
- ✅ Crear cita con paciente y doctor
- ✅ Seleccionar fecha con Calendar
- ✅ Ingrese hora en formato HH:MM
- ✅ Establecer motivo
- ✅ Estados: PENDIENTE, CONFIRMADA, ATENDIDA, CANCELADA
- ✅ Cambiar estado
- ✅ Desactivar cita

### 7. Consultas
- ✅ Registrar consulta para cita
- ✅ Diagnóstico, tratamiento, observaciones
- ✅ Fecha de consulta automática
- ✅ Editar consulta
- ✅ Desactivar consulta

### 8. Usuarios
- ✅ Crear usuario
- ✅ Asignar rol (ADMIN/USUARIO)
- ✅ Editar usuario
- ✅ Desactivar usuario
- ✅ Solo accesible para ADMIN

## Componentes PrimeFaces Utilizados

| Componente | Uso |
|:-----------|:----|
| **DataTable** | Listado de registros con paginación y filtrado |
| **Dialog** | Crear/editar registros |
| **Button** | Acciones (Guardar, Eliminar, Cancelar) |
| **InputText** | Campos de texto |
| **InputTextarea** | Campos de texto largo |
| **Calendar** | Selección de fechas |
| **SelectOneMenu** | Listas desplegables |
| **Messages** | Mostrar mensajes de éxito/error |
| **Panel** | Agrupar contenido |
| **Chart** | Gráficos de estadísticas |
| **CommandButton** | Botones con acciones JSF |
| **CommandLink** | Enlaces con acciones JSF |

## AJAX Implementation

Todas las operaciones CRUD utilizan AJAX real:

```xhtml
<p:commandButton 
    value="Guardar"
    action="#{pacienteBean.guardarPaciente()}"
    update="tablaPacientes messages"
    process="@form"
    onclick="PF('dlgPaciente').hide();"/>
```

**Atributos AJAX:**
- `process="@form"` - Procesa todo el formulario
- `update="tablaPacientes messages"` - Actualiza tabla y mensajes
- `ajax="false"` - Para navegación entre páginas

## Validaciones

### Pacientes
- Nombre requerido
- Apellido requerido
- Identidad requerida y única
- Fecha de nacimiento requerida
- Email válido (opcional)

### Doctores
- Nombre y apellido requeridos
- Identidad requerida y única
- Especialidad requerida
- Email válido (opcional)

### Citas
- Paciente requerido
- Doctor requerido
- Fecha requerida y futura
- Hora requerida (formato HH:MM)

### Consultas
- Cita requerida
- Diagnóstico opcional

## Plan de Trabajo Realizado

### FASE 1-3: Configuración Base
- ✅ Configuración Maven con dependencias
- ✅ Configuración JSF y PrimeFaces
- ✅ Configuración Tomcat

### FASE 4-6: Base de Datos
- ✅ DatabaseConnection con Singleton
- ✅ DatabaseInitializer con tablas y datos iniciales
- ✅ Creación de roles, usuario admin, especialidades

### FASE 7-9: Lógica Backend
- ✅ Modelos de datos (Data classes)
- ✅ DAO con CRUD completo
- ✅ Services con lógica de negocio

### FASE 10-12: Autenticación y Dashboard
- ✅ LoginBean y login.xhtml
- ✅ DashboardBean con estadísticas
- ✅ Dashboard con gráficos

### FASE 13-17: CRUD de Módulos
- ✅ CRUD de Pacientes
- ✅ CRUD de Doctores
- ✅ CRUD de Especialidades
- ✅ CRUD de Citas
- ✅ CRUD de Consultas
- ✅ Gestión de Usuarios

### FASE 18-22: Frontend y Detalles
- ✅ Menú de navegación
- ✅ Control de acceso por roles
- ✅ CSS personalizado
- ✅ Validaciones en formularios

### FASE 23-25: Finalización
- ✅ Pruebas funcionales
- ✅ Documentación (README)
- ✅ Preparación para GitHub

## Uso de Inteligencia Artificial

Esta aplicación Ha sido desarrollada con asistencia de **GitHub Copilot** para:

✅ Planificación arquitectónica  
✅ Generación de código base (DAO, Services, Beans)  
✅ Estructura de vistas XHTML  
✅ Diseño de base de datos  
✅ Validaciones y manejo de errores  
✅ Optimización de consultas SQL  
✅ Documentación en código  
✅ Depuración y resolución de problemas  

El código ha sido revisado y adaptado para asegurar:
- Seguridad (PreparedStatement, validaciones)
- Mantenibilidad
- Escalabilidad
- Cumplimiento de requisitos

## Pruebas Realizadas

✅ **Login**
- Login correcto con admin/123456
- Rechazo de credenciales inválidas
- Validación de usuario activo

✅ **Pacientes**
- Crear paciente
- Listar todos los pacientes
- Editar información
- Desactivar paciente
- Validación de campos obligatorios

✅ **Doctores**
- Crear doctor con especialidad
- Listar con especialidad
- Editar información
- Desactivar doctor

✅ **Especialidades**
- Crear especialidad
- Editar descripción
- Desactivar especialidad
- Aparecen en lista cuando se crea doctor

✅ **Citas**
- Crear cita
- Seleccionar paciente y doctor
- Cambiar estado
- Desactivar cita

✅ **Consultas**
- Registrar consulta para cita
- Editar información
- Desactivar consulta

✅ **Dashboard**
- Mostrar cantidades correctas
- Gráficos con datos reales
- Actualización al agregar datos

## Solución de Problemas

### El proyecto no compile
- Verificar que Java 17+ esté instalado: `java -version`
- Ejecutar `mvn clean install`
- Refrescar maven en IntelliJ

### Las páginas XHTML no se cargan
- Verificar que el web.xml esté correctamente configurado
- Asegurar que Tomcat esté iniciado
- Revisar los logs en la consola

### La base de datos no se crea
- Verificar permisos de escritura en la carpeta del proyecto
- Revisar el log de la consola para errores
- DatabaseInitializer se ejecuta automáticamente al iniciar

### Errores de componentes PrimeFaces
- Verificar que primefaces.jar esté en las dependencias
- Revisar que los namespaces sean correctos en XHTML

## Conclusiones

✨ **Sistema completo y funcional**
- Arquitectura MVC clara y mantenible
- Separación de responsabilidades
- Código escalable

📊 **Características avanzadas**
- AJAX real sin recargas de página
- Validaciones en cliente y servidor
- Gráficos interactivos

🔒 **Seguridad implementada**
- PreparedStatement para SQL Injection
- Sesiones HTTP seguras
- Validaciones de entrada

📱 **Interfaz moderna**
- Diseño responsivo
- Componentes profesionales de PrimeFaces
- CSS personalizado hospital theme

## RESUMEN DE LO QUE HICIMOS

✅ Crear registros  
✅ Actualizar registros  
✅ Eliminar/desactivar registros  
✅ Consultar registros  
✅ DataTable  
✅ Menú de navegación  
✅ Login funcional  
✅ PrimeFaces  
✅ Charts  
✅ Dialogs  
✅ Calendar  
✅ AJAX  
✅ Arquitectura MVC  
✅ DAO  
✅ Services  
✅ JDBC  
✅ SQLite  
✅ README  
✅ Interfaz personalizada  


integrantes:
YEIMY ALEJANDRA CHAVEZ CALIX 202410080010
CARLOS DAVID CRUZ ROMERO  202320060194
JONATHAN DAVID CASTRO TURCIOS 202410040245
VICTOR EDGARDO SEGURA  202010130203


---


