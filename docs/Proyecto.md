# Propuesta de Proyecto: Fitepad

## Título del proyecto 🚀

**Fitepad**: Una aplicación para mantener rutinas, compartir entrenamientos y seguir el progreso.

## Datos del Equipo 👥

- **Nombre del proyecto:** Fitepad
- **Equipo:** Supernenas
- **Curso:** 2º DAM A - IES Doctor Balmis
- **Fecha de inicio:** Octubre 2026
- **Nota sobre el equipo:** Rubén ha causado baja del curso, por lo que no participa en el desarrollo ni en el reparto de tareas del proyecto.

### Miembros, roles y enlaces de GitHub

- **Iván** — Rol: `Hacedor/Gestor` — GitHub: https://github.com/Roxempa
- **Chema** — Rol: `Analista` — GitHub: https://github.com/chemorz
- **Yeray** — Rol: `Divergente/Desarrollador` — GitHub: https://github.com/yeryy30
- **Salvador** — Rol: `Armonizador/Colaborador` — GitHub: https://github.com/GyroZeppeli1995
- **Rubén** *(baja del curso)*

## Alineación con los Objetivos de Desarrollo Sostenible (ODS) 🌳

Fitepad plantea una solución multiplataforma (aplicación Android y aplicación de escritorio WPF, junto con la base de datos y lógica asociadas) orientada a convertir el ejercicio físico y los hábitos saludables en una dinámica constante y motivadora:

- **ODS 3: Salud y Bienestar:** Busca fomentar la actividad física regular y el bienestar general de los usuarios frente al sedentarismo y la falta de constancia. Al registrar entrenamientos, proponer objetivos progresivos y dar visibilidad al progreso personal, ayuda a que mantener una rutina saludable sea más accesible y sostenida en el tiempo.
- **ODS 12: Producción y Consumo Responsables:** En el marco de una plataforma digital de hábitos y rutinas, promueve un uso consciente y sostenible de los recursos y contenidos dentro de la aplicación, evitando dinámicas de uso abusivo o vacías y apostando por rutinas seguras, reutilizables y adaptadas a las necesidades reales de cada usuario.

## Descripción del problema ⚠️

Muchas personas tienen intención de hacer ejercicio y llevar una vida más saludable, pero pierden la constancia con facilidad por falta de motivación, ausencia de seguimiento claro de sus avances o sensación de rutina monótona. Cuando entrenar se percibe solo como una obligación aislada y sin acompañamiento o metas visibles, es habitual abandonar a las pocas semanas.

## Descripción de la solución propuesta 🛡️

**Fitepad** propone gamificar el ejercicio físico y el seguimiento de rutinas para que entrenar resulte más atractivo, claro y constante. La aplicación combina organización de rutinas, registro de actividad y seguimiento del progreso con elementos de gamificación (como experiencia, niveles, logros, retos y clasificaciones) y un componente social o de acompañamiento, permitiendo tanto a usuarios como a entrenadores gestionar y seguir la evolución de forma estructurada.

## Actores y roles 🙋

- **Usuario deportista 🏋️:** Actor principal de la aplicación. Consulta y realiza rutinas de entrenamiento, registra los ejercicios completados, revisa su progreso físico y define objetivos personales. Gana puntos de experiencia (XP), sube de nivel, desbloquea logros, completa desafíos y consulta clasificaciones para mantener la motivación.
- **Administrador ⚙️:** Gestiona el funcionamiento general del sistema, administra cuentas de usuario y supervisa el sistema de gamificación (configuración de retos, recompensas, logros, niveles y control de clasificaciones) para mantener una experiencia equilibrada.
- **Entrenador personal 💪:** Diseña y recomienda rutinas de entrenamiento, fija objetivos para los usuarios, crea desafíos personalizados y hace seguimiento de su evolución y rendimiento.

## Arquitectura general 🔄

El proyecto contempla dos clientes (Android en `src/Android/Fitepad` y escritorio WPF en `src/WPF/Fitepad`) conectados con la lógica y persistencia de datos del sistema.

## Casos de Uso Principales 💬

*(Separados por actor y priorizados en Alta, Media o Baja, complementados con `docs/USER_STORIES.md`).*

### Usuario deportista 🏋️

| Caso de uso | Descripción | Prioridad |
|---|---|---|
| Realizar una rutina | El usuario consulta una rutina, realiza los ejercicios y marca el entrenamiento como completado. | Alta |
| Ganar experiencia y subir de nivel | El usuario gana puntos de experiencia (XP) al completar entrenamientos y retos, sube de nivel y desbloquea logros. | Alta |
| Consultar el progreso | El usuario consulta sus entrenamientos realizados, sus estadísticas y su evolución física. | Alta |
| Completar desafíos | El usuario participa en misiones y retos para conseguir puntos y recompensas adicionales. | Media |
| Consultar clasificaciones | El usuario compara sus puntos con los de otros usuarios y consulta su posición en la clasificación. | Media |
| Personalizar el perfil | El usuario modifica sus datos personales y consulta su nivel, sus puntos y sus logros. | Baja |

### Entrenador personal 💪 y Administrador ⚙️

| Caso de uso | Actor | Descripción | Prioridad |
|---|---|---|---|
| Gestionar rutinas | Entrenador personal / Administrador | Crea, modifica y elimina rutinas de entrenamiento y supervisa su adecuación para los usuarios. | Media |

## Riesgos y Mitigación 🧯

| Riesgo | Mitigación |
|---|---|
| Lesiones por realizar ejercicios incorrectamente | Incluir instrucciones claras, recursos explicativos de los ejercicios y recomendaciones de seguridad. |
| Pérdida de motivación de los usuarios | Utilizar puntos de experiencia (XP), niveles, logros, retos y recompensas para fomentar la constancia. |
| Pérdida de datos de los usuarios | Realizar copias de seguridad periódicas y proteger la información almacenada. |
| Uso fraudulento del sistema de gamificación | Validar los entrenamientos completados para evitar que los usuarios obtengan puntos sin realizar las actividades. |
| Acceso no autorizado a las cuentas | Implementar contraseñas seguras y sistemas de autenticación para proteger las cuentas. |
| Errores en las rutinas de entrenamiento | Revisar las rutinas y comprobar que los ejercicios y las instrucciones sean correctos y seguros. |

## Planificación aproximada 🏃


| Sprint | Duración | Fechas | Entregable clave |
| :---: | :---: | :---: | :--- |
| Sprint 1 | 2 semanas | 07/12/2026 - 20/12/2026 | Diseño básico de la aplicación, estructura inicial y arranque de tareas. |
| Sprint 2 | 11 días | 07/01/2027 - 17/01/2027 | Avance en funcionalidades base, datos y pantallas iniciales. |
| Sprint 3 | 2 semanas | 18/01/2027 - 31/01/2027 | Sistema de rutinas, registro de entrenamientos y primeras funciones de gamificación. |
| Sprint 4 | 2 semanas | 01/02/2027 - 14/02/2027 | Ampliación de funcionalidades, retos y progreso de usuario. |
| Sprint 5 | 2 semanas | 15/02/2027 - 28/02/2027 | Integración entre módulos, mejoras de interfaz y corrección de errores. |
| Sprint 6 | 2 semanas | 01/03/2027 - 14/03/2027 | Pruebas finales, pulido y entrega del proyecto. |

Las fechas anteriores son informativas y deben coincidir con GitHub Projects. Las iteraciones de GitHub Projects son la fuente de verdad y no deben modificarse.

### Alcance de la primera entrega

La primera entrega debe centrarse en Android con Kotlin y Jetpack Compose. WPF se considera una plataforma secundaria y no debe ampliarse sin una decisión posterior del equipo.

#### Requisitos originales

- Identidad y perfil básicos.
- Consulta y ejecución de rutinas.
- Registro y validación de entrenamientos.
- Progreso, XP y motivación mínima.
- Gestión limitada de roles.
- Persistencia y recuperación segura de datos.

#### Requisitos implícitos pendientes de formalizar

- Preservación del entrenamiento activo ante cambios de estado, derivada de HU-005.
- Auditoría mínima de cambios administrativos, derivada de HU-014 y HU-017.
- Estados comprensibles ante fallos de persistencia o autenticación, derivados de HU-002 y HU-018.

#### Mejoras opcionales

- Selección avanzada de rutinas con filtros.
- Privacidad configurable en clasificaciones.
- Auditoría visual avanzada.

Estas mejoras no forman parte del MVP hasta que se aprueben y se conviertan en historias verificables.

## Reparto de funcionalidad 📑

*(Rubén ha causado baja del curso, por lo que su participación queda fuera del reparto).*

- **Iván:** Assets y diseño gráfico.
- **Yeray:** Clases de datos de la aplicación.
- **Chema:** Sistema de gamificación de la aplicación.
- **Salvador:** ViewModels y carga de datos.

## Organización del repositorio 📄

```text
proyecto/
├── .github/
│   └── workflows/
│       └── build_apk.yml
├── docs/
│   ├── archivos_utiles/
│   │   ├── Gemini_Generated_Image_ymdhxvymdhxvymdh.jpg
│   │   ├── prompt_de_dise_o_app_gimnasio_rpg.md
│   │   └── stitch_rpg_gym_app_design_system.zip
│   ├── brainstorms/
│   │   └── brainstorm1.md
│   ├── diarios/
│   │   ├── ivan_cuesta.md
│   │   ├── JoseMaria_Diaz.md
│   │   ├── ruben_Alemany.md
│   │   ├── salvador_pareja.md
│   │   └── yeray_madinyh.md
│   ├── manuales/
│   │   └── Como trabajar en una tarea.md
│   ├── sprints/
│   │   └── Sprint 1/
│   │       ├── daily meetings/
│   │       │   └── daily1.md
│   │       ├── planning/
│   │       │   └── planning.md
│   │       └── reviews/
│   │           └── review.md
│   ├── Proyecto.md
│   └── USER_STORIES.md
├── src/
│   ├── Android/
│   │   └── Fitepad/
│   │       ├── .idea/
│   │       ├── app/
│   │       ├── gradle/
│   │       ├── .gitignore
│   │       ├── build.gradle.kts
│   │       ├── gradle.properties
│   │       ├── gradlew
│   │       ├── gradlew.bat
│   │       └── settings.gradle.kts
│   └── WPF/
│       └── Fitepad/
│           ├── .vs/
│           │   └── Fitepad.slnx/
│           │       ├── FileContentIndex/
│           │       └── v18/
│           ├── Fitepad/
│           │   └── obj/
│           ├── App.xaml
│           ├── App.xaml.cs
│           ├── AssemblyInfo.cs
│           ├── Fitepad.csproj
│           ├── Fitepad.csproj.user
│           ├── MainWindow.xaml
│           ├── MainWindow.xaml.cs
│           └── Fitepad.slnx
└── README.md
