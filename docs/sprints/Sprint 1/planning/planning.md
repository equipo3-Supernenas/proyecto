# Planning del Sprint 1

## Datos del sprint

- **Fechas reales:** 07/12/2026–20/12/2026
- **Duración:** 14 días
- **Objetivo:** cerrar el alcance funcional básico, aprobar la arquitectura documental y dejar preparada la estructura inicial del proyecto.
- **Equipo activo:** cuatro integrantes, sin asignaciones personales propuestas.

Las fechas se mantienen porque son las iteraciones reales de GitHub Projects.

## Objetivo verificable

Al finalizar el sprint debe existir:

1. MVP y alcance funcional aprobados.
2. Historias de usuario homogeneas y trazables.
3. Tablero clasificado con sprint, talla y dependencias; la prioridad queda pendiente de configurar sus opciones reales.
4. Estrategia inicial de persistencia documentada.
5. Modelo base de usuario y rol definido.
6. Estructura Android y activos iniciales preparados.
7. README actualizado para el flujo directo sobre `main`.

## Tareas imprescindibles

| Trabajo | Talla | Tipo | Trazabilidad | Dependencia |
|---|---|---|---|---|
| Aprobar MVP, limites y supuestos | M | Planificacion/documentacion | Todas las historias | Ninguna |
| Auditar y homogeneizar las historias de usuario | L | Documentacion | HU-001–HU-018 | Alcance aprobado |
| Definir estrategia inicial de persistencia | M | Arquitectura | HU-001, HU-002, HU-005, HU-018 | Alcance aprobado |
| Preparar tablero y criterios de clasificacion | M | Organizacion | Todas las historias | Auditoria de historias |
| Preparar estructura Android definitiva | M | Arquitectura tecnica | HU-001–HU-017 | Estrategia de persistencia |
| Modelar usuario, deportista y rol | M | Dominio | HU-001, HU-002, HU-017 | Estrategia de persistencia |
| Diseñar registro y estados de formulario | M | UI | HU-001 | Modelo de usuario |
| Diseñar inicio y cierre de sesion | M | UI | HU-002 | Modelo de usuario y rol |
| Actualizar README y flujo de trabajo | S | Documentacion | Ninguna funcional | Alcance aprobado |

## Tareas deseables

| Trabajo | Talla | Tipo | Trazabilidad | Dependencia |
|---|---|---|---|---|
| Validacion local basica de nombre, correo y contraseña | S | Implementacion/documentacion | HU-001 | Modelo de usuario |
| Generar logo y assets base | M | Diseño | Transversal | Identidad visual aprobada |
| Preparar pruebas iniciales de modelo y validacion | M | Pruebas | HU-001, HU-002 | Implementacion inicial |

## Tareas aplazables

| Trabajo | Talla | Motivo |
|---|---|---|
| Registro persistente completo | L | Implementacion funcional posterior al modelo y al tablero |
| Autenticacion completa | L | Depende de la estrategia de persistencia y debe dividirse |
| Exportacion y restauracion | XL | Debe dividise en Sprint 5 |
| Configuracion completa de gamificacion | XL | Debe dividise en Sprint 3 o 4 |
| Clasificaciones, logros y retos | L/XL | Dependen de motores funcionales posteriores |

## Dependencias principales

1. Alcance aprobado -> auditoria de historias -> tablero.
2. Alcance aprobado -> estrategia de persistencia -> estructura Android.
3. Persistencia -> modelo de usuario -> registro e inicio de sesion.
4. Modelo de usuario y rol -> restricciones de navegacion.
5. Documentacion final -> README y flujo directo sobre `main`.

No se deben iniciar implementaciones funcionales grandes que excedan el objetivo documental y arquitectonico del sprint.

## Criterios de terminado del sprint

- No quedan HU-001–HU-018 ambiguas o con requisitos incompletos.
- Las tareas imprescindibles tienen historia, talla, sprint y dependencias.
- La clasificación completada distingue claramente las tareas ya clasificadas de las que quedan pendientes.
- El campo Priority queda marcado como clasificación pendiente hasta que el propietario del proyecto configure sus opciones reales.
- Las historias de mejoras opcionales estan marcadas como propuestas, no como requisitos.
- Las iteraciones no se han modificado.
- No hay asignaciones personales basadas en capacidades no documentadas.
- Los documentos solicitados reflejan el estado real de las tareas.
- No se han modificado archivos de codigo ni se han creado commits o pushes.
