# Sistema de Gestión de Asistencia y Planillas (Enterprise SaaS)

![Angular](https://img.shields.io/badge/Angular-22.2-DD0031?style=for-the-badge&logo=angular&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-2.7.18-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Security](https://img.shields.io/badge/Security-JWT_%2B_BCrypt-000000?style=for-the-badge&logo=springsecurity&logoColor=white)
![Tailwind CSS](https://img.shields.io/badge/Tailwind_CSS-4.1-38B2AC?style=for-the-badge&logo=tailwind-css&logoColor=white)
![SQL Server](https://img.shields.io/badge/SQL_Server-2008%2B_%2F_H2-CC2927?style=for-the-badge&logo=microsoftsqlserver&logoColor=white)

> **Plataforma corporativa multiempresa** para la administración centralizada de personal, control operativo de asistencia (**tareo diario**), gestión de vacaciones y cálculo automatizado de **planilla mensual** bajo normativa laboral peruana (AFP/ONP, EsSalud 9%, Asignación Familiar Ley 25129 y exportación de boletas PDF/Excel/TXT bancario).

---

## 1. Presentación del Proyecto

### 1.1. Propósito y Alcance
El sistema digitaliza de extremo a extremo el ciclo operativo de Recursos Humanos y Nómina, eliminando hojas de cálculo manuales y reduciendo errores de liquidación mediante una arquitectura desacoplada **SPA (Angular 22) + API REST segura (Spring Boot 2.7.18 + JWT)**.

### 1.2. Módulos Principales
| Módulo | Funcionalidades Clave |
| :--- | :--- |
| **Autenticación y Seguridad** | Inicio de sesión con JWT (`Bearer`), cifrado `BCryptPasswordEncoder`, sesiones `STATELESS`, control de acceso por roles (`ADMIN`, `RRHH`, `SUPERVISOR`), `CanActivateFn` (`authGuard`) e interceptor HTTP global (`jwtInterceptor`). |
| **Dashboard Ejecutivo** | Indicadores KPI en tiempo real (colaboradores activos, asistencia consolidada, monto neto proyectado y alertas operativas). |
| **Gestión de Personal** | Directorio paginado con búsqueda predictiva por DNI/nombre/cargo, filtros por sede/estado, ficha detallada y registro con `ReactiveFormsModule` + validación estricta de DNI (8 dígitos). |
| **Tareo Diario (Asistencia)** | Matriz mensual interactiva por sede con códigos estandarizados (`D` Día, `N` Noche, `F` Falta, `DL` Descanso Ley, `V` Vacaciones) y actualización en línea. |
| **Motor de Planillas** | Cálculo transaccional (`@Transactional`), descuentos por faltas, aportes previsionales (AFP/ONP), EsSalud, cierre de periodo, boletas de pago en PDF y exportación bancaria/CSV. |
| **Vacaciones y Reportes** | Control de periodos vacacionales, reportes gerenciales y exportación a Excel (`xlsx`) y PDF (`jspdf`). |

### 1.3. Stack Tecnológico
| Capa | Tecnologías |
| :--- | :--- |
| **Frontend** | Angular 22 (Standalone Components, Signals, `ReactiveFormsModule`, `HttpInterceptorFn`), TypeScript, Tailwind CSS 4, `jspdf`, `xlsx`. |
| **Backend** | Java 17, Spring Boot 2.7.18, Spring Web, Spring Data JPA (Hibernate), Spring Security + JJWT (`0.9.1`), Bean Validation, Lombok. |
| **Base de Datos** | Microsoft SQL Server 2008+ (producción) y H2 en memoria con modo compatibilidad `MSSQLServer` (desarrollo rápido). |
| **Testing** | JUnit 5, Mockito, MockMvc (Backend) y Vitest / Angular CLI Build (Frontend). |

### 1.4. Estructura del Repositorio
```text
Sistema-de-Gestion-de-Asistencia-y-Planillas-Angular/
├── frontend/                  # Aplicación SPA principal en Angular 22 + Tailwind CSS
│   └── src/app/
│       ├── components/        # Layout (Sidebar, Topbar, Toast) y Vistas (Dashboard, Personal, Tareo, Planilla...)
│       ├── guards/            # auth.guard.ts (CanActivateFn)
│       ├── interceptors/      # jwt.interceptor.ts (Authorization: Bearer + manejo de errores HTTP)
│       ├── models/            # Interfaces TypeScript del dominio
│       └── services/          # ApiService, AuthService, PdfService, ExcelService, ToastService
├── backend/                   # API REST en Spring Boot 2.7.18 + Spring Security + JWT
│   └── src/
│       ├── main/java/com/sistema/planillas/
│       │   ├── config/        # SecurityConfig, WebConfig (CORS), RequestLoggingInterceptor
│       │   ├── security/      # JwtUtil, JwtAuthenticationFilter
│       │   ├── controller/    # AuthController, TrabajadorController, AsistenciaController, PlanillaController...
│       │   ├── service/       # Lógica de negocio @Transactional y motor de planillas
│       │   ├── repository/    # Spring Data JPA + consultas JPQL (@Query)
│       │   ├── entity/        # Entidades JPA (@ManyToOne / @OneToMany)
│       │   ├── dto/           # DTOs de entrada/salida y validaciones
│       │   └── exception/     # GlobalExceptionHandler y excepciones de negocio
│       └── test/              # Pruebas unitarias JUnit 5 + Mockito
├── database/
│   └── scripts/               # 01_DDL_Tablas_SQLServer2008.sql y 02_DML_Parametros_Globales.sql
└── docs/
    ├── arquitectura/          # Diagramas UML y modelo de arquitectura multicapa
    └── bizagi/                # Diagramas BPMN AS-IS y TO-BE
```

### 1.5. Documentación Visual y Diagramas
- **Arquitectura Multicapa:** [docs/arquitectura/modelo-arquitectura.png](docs/arquitectura/modelo-arquitectura.png)
- **Diagrama de Clases Multicapa:** [docs/arquitectura/diagrama_de_clases_multicapa_uml.png](docs/arquitectura/diagrama_de_clases_multicapa_uml.png)
- **Casos de Uso UML:** [docs/arquitectura/diagrama_casos_de_uso_uml.png](docs/arquitectura/diagrama_casos_de_uso_uml.png)
- **Proceso BPMN TO-BE:** [docs/bizagi/02_BPMN_TO-BE_Proceso_Automatizado_Nomini.png](docs/bizagi/02_BPMN_TO-BE_Proceso_Automatizado_Nomini.png)

---

## 2. Guía Detallada de Inicio (Paso a Paso)

### 2.1. Prerrequisitos
Asegúrate de contar con las siguientes herramientas instaladas:

| Herramienta | Versión recomendada | Verificación rápida |
| :--- | :--- | :--- |
| **Java JDK** | 17 | `java -version` |
| **Apache Maven** | 3.8+ | `mvn -version` |
| **Node.js & npm** | Node 20+ / npm 10+ | `node -v && npm -v` |
| **SQL Server** *(opcional)* | 2008 o superior | Solo si usas el perfil de producción |

---

### 2.2. Paso 1 — Clonar el repositorio
```bash
git clone <URL_DEL_REPOSITORIO>
cd Sistema-de-Gestion-de-Asistencia-y-Planillas-Angular
```

---

### 2.3. Paso 2 — Iniciar el Backend (Spring Boot)

El backend corre por defecto en **`http://localhost:8080`**. Puedes iniciarlo en **Modo Desarrollo Rápido (H2)** sin instalar base de datos, o conectado a **SQL Server**.

#### Opción A: Inicio Rápido en Desarrollo (Base de Datos H2 en memoria — Recomendado para pruebas)
```bash
cd backend
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```
- **API disponible en:** `http://localhost:8080`
- **Consola H2 disponible en:** `http://localhost:8080/h2-console`
  - **JDBC URL:** `jdbc:h2:mem:SistemaPlanillasDB`
  - **Usuario:** `sa` | **Contraseña:** *(vacío)*

#### Opción B: Inicio con SQL Server 2008+ (Producción / Integración)
1. Ejecuta los scripts de base de datos en SQL Server Management Studio en orden:
   - `database/scripts/01_DDL_Tablas_SQLServer2008.sql`
   - `database/scripts/02_DML_Parametros_Globales.sql`
2. Configura tus credenciales locales (sin subirlas a Git) creando el archivo `backend/src/main/resources/application-local.properties` *(ignorado en `.gitignore`)*:
   ```properties
   spring.datasource.url=jdbc:sqlserver://localhost:1433;databaseName=SistemaPlanillasDB;encrypt=false;trustServerCertificate=true
   spring.datasource.username=TU_USUARIO
   spring.datasource.password=TU_PASSWORD
   ```
   *(Alternativamente, puedes exportar las variables de entorno `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME` y `SPRING_DATASOURCE_PASSWORD`.)*
3. Levanta el servidor:
   ```bash
   cd backend
   mvn spring-boot:run
   ```

---

### 2.4. Paso 3 — Iniciar el Frontend (Angular 22)

Abre una **nueva terminal** en la raíz del proyecto:
```bash
cd frontend
npm install
npm start
```
- **Aplicación web disponible en:** `http://localhost:4200`
- **Compilación de producción:**
  ```bash
  npm run build
  ```

---

### 2.5. Paso 4 — Credenciales de Acceso y Pruebas JWT (Postman / Frontend)

El backend incluye usuarios de prueba cifrados con **BCrypt** listos para autenticar en `POST /api/v1/auth/login`:

| Usuario | Contraseña | Rol | Permisos en la API |
| :--- | :--- | :--- | :--- |
| `admin` | `admin123` | `ADMIN` | Acceso total (`/empresas`, `/sedes`, `/trabajadores`, `/planilla`, `/asistencia`, `/dashboard`) |
| `rrhh` | `rrhh123` | `RRHH` | `/trabajadores`, `/planilla`, `/asistencia`, `/dashboard` (`403` en `/empresas` y `/sedes`) |
| `supervisor` | `super123` | `SUPERVISOR` | `/asistencia`, `/dashboard` (`403` en `/planilla`, `/trabajadores` y `/empresas`) |

#### Ejemplo rápido de prueba en Postman / cURL
1. **Obtener token JWT (`200 OK`):**
   ```bash
   curl -X POST http://localhost:8080/api/v1/auth/login \
     -H "Content-Type: application/json" \
     -d '{"username":"admin","password":"admin123"}'
   ```
2. **Consumir un endpoint protegido con token (`200 OK`):**
   ```bash
   curl -X GET "http://localhost:8080/api/v1/planilla/resumen?periodo=202609" \
     -H "Authorization: Bearer <TU_TOKEN_JWT>"
   ```
3. **Validar seguridad sin token (`401 Unauthorized`) o con rol insuficiente (`403 Forbidden`):**
   - Sin cabecera `Authorization` → retorna `401 Unauthorized`.
   - Con token de `supervisor` sobre `/api/v1/planilla/resumen` → retorna `403 Forbidden`.

---

## 3. Endpoints Principales de la API REST

| Módulo | Método | Endpoint | Acceso | Descripción |
| :--- | :---: | :--- | :--- | :--- |
| **Auth** | `POST` | `/api/v1/auth/login` | Público | Autentica credenciales y devuelve JWT + rol |
| **Personal** | `GET` | `/api/v1/trabajadores?empresaId=&sedeId=&search=&page=0&size=10` | `ADMIN`, `RRHH` | Lista paginada y filtrada de colaboradores |
| **Personal** | `POST` | `/api/v1/trabajadores` | `ADMIN`, `RRHH` | Registra un nuevo trabajador |
| **Personal** | `PUT` | `/api/v1/trabajadores/{id}` | `ADMIN`, `RRHH` | Actualiza datos del trabajador |
| **Sedes / Empresas** | `GET` | `/api/v1/sedes` · `/api/v1/empresas` | `ADMIN` | Catálogo corporativo de empresas y sedes |
| **Asistencia** | `GET` | `/api/v1/asistencia/matriz?mes={MM}&anio={YYYY}&sedeId={ID}` | `ADMIN`, `RRHH`, `SUPERVISOR` | Matriz mensual de tareo por sede |
| **Asistencia** | `PUT` | `/api/v1/asistencia/marcacion` | `ADMIN`, `RRHH`, `SUPERVISOR` | Registra o actualiza marcación diaria |
| **Planilla** | `GET` | `/api/v1/planilla/resumen?periodo={YYYYMM}` | `ADMIN`, `RRHH` | KPIs consolidados del periodo |
| **Planilla** | `POST` | `/api/v1/planilla/calcular` | `ADMIN`, `RRHH` | Ejecuta el motor transaccional de liquidación |
| **Planilla** | `POST` | `/api/v1/planilla/cerrar` | `ADMIN`, `RRHH` | Cierra y bloquea el periodo |
| **Exportación** | `GET` | `/api/v1/planilla/exportar/csv?periodo={YYYYMM}` | `ADMIN`, `RRHH` | Descarga consolidado CSV / archivo bancario (`/bancario`) |

---

## 4. Pruebas Automatizadas

### Backend (JUnit 5 + Mockito + MockMvc)
```bash
cd backend
mvn test
```
Ejecuta las suites `PlanillaServiceTest`, `TrabajadorServiceTest` y `TrabajadorControllerTest`.

### Frontend (Compilación y Tests)
```bash
cd frontend
npm run build
npm test
```

---

## 5. Lineamientos de Diseño UI/UX (SaaS Enterprise)

- **Paleta Corporativa:** Fondo `#FFFFFF` / `#F8FAFC` (Slate 50), bordes `#E2E8F0`, acción primaria `#2563EB`, éxito `#16A34A`, alerta `#D97706`, crítico `#DC2626`.
- **Estados de Carga:** Uso de **Skeleton Loaders** (`animate-pulse bg-slate-200`) evitando spinners de pantalla completa.
- **Códigos de Asistencia en Matriz:**
  - `D` (Día trabajado): `bg-emerald-100 text-emerald-700`
  - `N` (Noche): `bg-indigo-100 text-indigo-700`
  - `F` (Falta): `bg-rose-100 text-rose-700`
  - `DL` (Descanso Ley): `bg-sky-100 text-sky-700`
  - `V` (Vacaciones): `bg-amber-100 text-amber-700`

---

## 6. Flujo de Trabajo Gitflow

- **Rama principal de integración:** `develop` (toda rama `feature/*` nace y se integra mediante Pull Request hacia `develop`).
```bash
git checkout develop
git pull origin develop
git checkout -b feature/<nombre-del-modulo>
# Desarrollo, pruebas y commits semánticos
git push -u origin feature/<nombre-del-modulo>
```
