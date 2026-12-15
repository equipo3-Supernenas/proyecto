# Como usar este repositorio

Este repositorio utiliza GitHub Projects para organizar el trabajo y trabaja directamente sobre la rama `main`.

## Flujo de trabajo

1. Clona el repositorio:
   `git clone https://github.com/equipo3-Supernenas/proyecto.git`
2. Cambia a `main` y descarga la ultima version:
   `git switch main`
   `git pull`
3. Antes de empezar, revisa la tarea asignada en el proyecto `FitePad Scrum`.
4. Realiza cambios pequeños y comprueba que no afectan a archivos fuera del alcance de la tarea.
5. Guarda los cambios:
   `git add README.md docs/Proyecto.md`
   `git commit -m "Descripcion clara del cambio"`
   `git push origin main`

Sustituye los archivos indicados en `git add` por exactamente los archivos modificados por tu tarea. Para revisar el conjunto antes de preparar el commit:
`git status --short`
`git diff -- <archivo1> <archivo2>`

No uses `git add .` ni `git add -A` si pueden quedar archivos ajenos a la tarea en el índice.

Las ramas y los Pull Requests no son obligatorios para incorporar cambios mientras este procedimiento esté activo.

El equipo debe mantener protegidos los force-pushes y la eliminación de `main`.

## Como elegir en que trabajar

Revisa el proyecto de GitHub Projects:
https://github.com/orgs/equipo3-Supernenas/projects/3

Filtra por `Sprint Actual`, `Size`, `Priority` y `Status`. No selecciones una tarea sin verificar su historia de usuario, dependencias y criterios de aceptación.

Para la gestión general de una tarea y su definición de terminado, consulta tambien [la guia de trabajo](docs/manuales/Como%20trabajar%20en%20una%20tarea.md). Las instrucciones antiguas de ramas y Pull Requests de esa guía quedan sustituidas por este flujo directo sobre `main`.
