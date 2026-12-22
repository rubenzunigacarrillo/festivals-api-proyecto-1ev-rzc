# Festival API
Autor: Rubén Zúñiga Carrillo · 2º DAW · DWES · Proyecto 1
# Tema
Esta API permite gestionar festivales de música y los conciertos que van a participar en ellos.
El recurso principal es el festival (nombre, ciudad, país, género, fecha-hora inicio, fecha-hora fin, precio) y el secundario es el concierto (artista, escenario, género, fecha-hora inicio, fecha-hora fin).
Un concierto pertenece a un festival (almacena festivalId), y un festival puede tener varios conciertos.

# Cómo arrancarla
./mvnw spring-boot:run (en PowerShell: .\mvnw.cmd spring-boot:run)
La API queda en `http://localhost:8080`. Los datos de ejemplo se cargan al arrancar.

# Endpoints
| Método | Ruta                   | Qué hace | Respuestas |
|--------|------------------------|----------|------------|
| GET    | /api/v1/festivals?country=Spain | Listar los festivales | 200 |
| POST   | /api/v1/festivals | Crear un festival | 201, 409 |
| GET    | /api/v1/festivals/{id} | Obtener un festival | 200, 404 |
| PUT  | /api/v1/festivals/{id} | Reemplaza los datos de un festival | 200, 404, 409 |
| DELETE | /api/v1/festivals/{id} | Eliminar un festival | 204, 404, 409 |
| GET | /api/v1/festivals/{id}/concerts | Listar los conciertos de un festival | 200, 404 |
| GET | /api/v1/festivals/{id}/stats | Mostrar resumen de un festival | 200, 404 |
| GET | /api/v1/concerts?stage=MAIN&festivalId=1 | Listar conciertos (filtros opcionales) | 200 |
| POST | /api/v1/concerts | Crear un concierto | 201, 400, 404, 409 |
| GET | /api/v1/concerts/{id} | Obtener un concierto | 200, 404 |
| PUT | /api/v1/concerts/{id} | Reemplaza los datos de un concierto | 200, 400, 404, 409 |
| DELETE | /api/v1/concerts/{id} | Borrar un concierto | 204, 404 |

# Reglas de negocio
- 400 cuando se crea un concierto con datos incorrectos.
- 400 cuando se crea o modifica un concierto cuya fecha-hora de fin no es posterior a la de inicio.
- 400 cuando se crea o modifica un concierto cuya fecha-hora no están dentro del horario del festival.
- 404 cuando se pide, modifica o borra un festival o concierto no existente.
- 404 cuando se piden estadisticas de un festival no existente.
- 404 cuando se crea un concierto en un festival no existente.
- 409 cuando se crea un festival con un nombre ya existente.
- 409 cuando se modifica un festival ya existente con un nombre que ya está en uso.
- 409 cuando se intenta borrar un festival que tiene conciertos.
- 409 cuando se crea un concierto cuya horario se solapa con el de otro concierto del mismo festival y escenario.
- 409 cuando se modifica un concierto cuya horario se solapa con el de otro concierto del mismo festival y escenario.

# Ampliaciones hechas
- Dos filtros en el recurso secundario (concerts). Permite filtrar por escenario y por festival.
- Recurso secundario (concerts) con PUT implementado.
- Resumen (Estadísticas) para el recurso principal (festivals).
  - Resumen de festival: festivalId, festivalName, totalConcerts, concertsByStage, concertsByGenre y state

# Decisiones
El recurso principal no tiene un LocalDate, si no dos LocalDateTime. Es así debido a que voy a controlar las horas de inicio y fin de cada concierto en base a:
- El tiempo que haya disponible en el festival
- El solapamiento entre conciertos y escenarios

Filtro opcional en recurso principal (festivals). Permite filtrar por país.

Devolver el estado de un concierto (Próximamente, En curso, Finalizado) 


