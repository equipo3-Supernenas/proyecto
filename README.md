
# Cómo usar este repo

Aquí tienes unas pequeñas instrucciones para trabajar con el repositorio. ¡Sigue los pasos para evitar conflictos!

![Imagen para atemorizar](https://i.ibb.co/C3RJh46z/hqdefault.jpg)

## Orden de trabajo

1. Antes de empezar, actualiza el repositorio:

   ```bash
   git pull origin main
   ```

2. Realiza los cambios que necesites en el proyecto.

3. Añade los archivos modificados:

   ```bash
   git add .
   ```

4. Guarda los cambios con un commit:

   ```bash
   git commit -m "Descripción de los cambios realizados"
   ```

5. Antes de subir los cambios, vuelve a actualizar el repositorio:

   ```bash
   git pull --rebase origin main
   ```

6. Finalmente, sube los cambios:

   ```bash
   git push origin main
   ```

## Importante

Todos los integrantes trabajan directamente sobre la rama `main`. No es obligatorio crear ramas ni abrir Pull Requests para incorporar cambios.

Si aparece algún conflicto durante el proceso, hay que resolverlo antes de continuar.

Cualquier duda, pregúntasela al perrito programador.

![Imagen para dudas](https://i.ibb.co/23CvYrHx/images.jpg)
