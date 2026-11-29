# Gym_Control

Sistema de escritorio desarrollado en **Java (NetBeans)** con base de datos **MySQL** para la administración y control operativo de un gimnasio.

## Descripción del Software
**Gym_Control** centraliza la gestión diaria de un gimnasio mediante interfaces gráficas diferenciadas por rol y persistencia en base de datos relacional:
* **Acceso y roles:** Inicio de sesión con módulos independientes para **Administrador** (`Admin`) y **Cajero** (`Cajero`), además de gestión de usuarios (`Usuario`).
* **Gestión de miembros y planes:** Registro, consulta y administración de socios (`Miembro`) y planes de membresía (`Plan`).
* **Control de pagos y asistencias:** Registro de cobros (`Pago`) y seguimiento de entradas al gimnasio (`Asistencia`).
* **Reportes en PDF:** Generación de reportes generales y de ingresos mediante **iTextPDF** y selector de fechas con **JCalendar**.
* **Base de datos:** Conexión mediante JDBC (`ConexionDB` y `mysql-connector-j`) respaldada por los scripts SQL del sistema.

## Integrantes
| Nombre | Matrícula |
|---|---|
| Leonardo García Moreno | 230104 |
| Daniel Obed López Pérez | 210118 |
| Alejandro Herrera Chanona | 173531 |
| José Antonio Hernández Argüelles | 184134 |
| Avik Núñez Lafon | 191100 |

## Justificación del Uso de GitFlow
Para el desarrollo y control de versiones de **Gym_Control** se eligió **GitFlow** frente a otros flujos de trabajo (*Feature-based* y *Trunk-based*):

| Flujo de trabajo | Estructura de ramas | Evaluación para Gym_Control |
|---|---|---|
| **GitFlow (Elegido)** | `main`, `develop`, `feature/*`, `release/*`, `hotfix/*` | **Óptimo:** Mantiene aislada la versión estable (`main`) de la rama de integración (`develop`), permitiendo desarrollar en paralelo la base de datos, el código Java/DAO y los reportes (`feature/*`) y consolidar la entrega final en `release/v1.0` sin riesgo de romper el sistema. |
| **Feature-based** | `main` + `feature/*` | Sencillo, pero carece de una rama intermedia de integración (`develop`) para probar juntos la base de datos y las interfaces antes de pasar a `main`. |
| **Trunk-based** | Única rama `main` | Exige pruebas automatizadas continuas y *feature flags* para integrar cambios diarios sin afectar la estabilidad del proyecto. |

## Tecnologías Utilizadas
* **Lenguaje e IDE:** Java / Apache NetBeans
* **Base de Datos:** MySQL (`mysql-connector-j-9.4.0`)
* **Librerías:** iTextPDF (`itextpdf-5.5.13`), JCalendar (`jcalendar-1.4`)
* **Control de Versiones:** Git & GitHub (GitFlow)