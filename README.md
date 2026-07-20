# UsuariosRest

API REST de gestión de usuarios para la Municipalidad de la Comuna de La Florida, desarrollada con Spring Boot y Java. Expone operaciones CRUD (obtención, agregación, edición y eliminación) sobre el registro de usuarios como parte del despliegue en contenedores para el proyecto de modernización de servicios municipales.

## Endpoints

| Método | Ruta            | Descripción                  |
|--------|-----------------|-------------------------------|
| GET    | `/usuarios`     | Lista todos los usuarios      |
| GET    | `/usuarios/{id}`| Obtiene un usuario por ID     |
| POST   | `/usuarios`     | Crea un nuevo usuario         |
| PUT    | `/usuarios/{id}`| Edita un usuario existente    |
| DELETE | `/usuarios/{id}`| Elimina un usuario por ID     |

## Documentación

Swagger UI disponible en `/swagger-ui.html` una vez desplegada la aplicación.
