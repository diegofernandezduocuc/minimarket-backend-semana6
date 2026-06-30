# MiniMarket Plus - Semana 6 Backend II

Proyecto backend desarrollado con Spring Boot para la actividad de Semana 6 de Desarrollo Backend II. La entrega aplica autenticación, autorización por roles y pruebas unitarias orientadas a validar restricciones de acceso en entidades clave del sistema MiniMarket Plus.

## Tecnologías que usamos

- Java 17
- Spring Boot 3.4.1
- Spring Web
- Spring Data JPA
- Spring Security
- H2 Database
- JUnit 5
- Mockito
- Spring Security Test
- JaCoCo
- Maven

## Roles usados

| Rol | Permisos principales |
|---|---|
| ADMIN | Modificar productos, administrar usuarios y eliminar movimientos de inventario. |
| CAJERO | Registrar movimientos de inventario y generar ventas. |
| CLIENTE | Consultar recursos autenticados, sin permisos administrativos. |

## Reglas de seguridad principales

| Recurso | Regla aplicada |
|---|---|
| `/api/auth/**` | Acceso público para autenticación. |
| `POST`, `PUT`, `DELETE /api/productos/**` | Solo ADMIN. |
| `POST`, `PUT /api/inventario/**` | ADMIN o CAJERO. |
| `DELETE /api/inventario/**` | Solo ADMIN. |
| `POST /api/ventas/**` | Solo CAJERO. |
| `/api/usuarios/**` | Solo ADMIN. |
| Otros endpoints | Requieren autenticación. |

## Usuarios iniciales para pruebas manuales

| Usuario | Password | Rol |
|---|---|---|
| `admin` | `admin123` | ADMIN |
| `cajero` | `cajero123` | CAJERO |
| `cliente` | `cliente123` | CLIENTE |

## Comandos de verificación

Desde la carpeta raíz del proyecto:

```powershell
.\mvnw.cmd clean test
```

El reporte de pruebas se genera en:

```text
target/surefire-reports
```

El reporte de cobertura JaCoCo se genera en:

```text
target/site/jacoco/index.html
```

## Pruebas implementadas

- `ProductoSecurityTest`: valida acceso a modificación y consulta de productos.
- `InventarioSecurityTest`: valida permisos para registrar y eliminar movimientos.
- `VentaSecurityTest`: valida que solo CAJERO pueda generar ventas.
- `AuthControllerTest`: valida autenticación correcta e incorrecta.
- `ProductoControllerTest`, `InventarioControllerTest`, `VentaControllerTest` y `UsuarioControllerTest`: validan respuestas de controladores para casos exitosos y no encontrados.
- `ProductoServiceTest`, `InventarioServiceTest`, `VentaServiceTest` y `UsuarioServiceTest`: validan  lógica de servicios con Mockito.
- `CustomUserDetailsTest`, `CustomUserDetailsServiceTest` y `LoginModelTest`: validan componentes de seguridad y modelos de autenticación.

