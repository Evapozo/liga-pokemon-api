base de datos en memoria con jpa hibernate al ejecutar la aplicacion. Se puede ver en la consola de logs.
- nunca usar repository en el controlador, siempre usar un servicio.
- ResponseEntity
- liga.http
- nunca poner data a un record
- patron post redirect get
- findBy con ciudad y este deberia ser unique, si solopudiera haber un entrenador por ciudad, deberia ser findByCiudad, 
## RETOS del paso 3.
1. EntrenadorService.findById(id) devuelve un Optional, 
2. EntrenadorRestController.findById(id) 

## RETO 2 paso 3.
1. PokemonRepository
2. PokemonService.listarPorEntrenadorId(Long entrenadorId)
3. EntrenadorRestController.listarPokemonByEntrenadorId(Long idEntrenador)

## retos del paso 4
1. crear EntrenadorRequest (record) con nombre y ciudad y añadir validaciones
    crear toModelEntity en EntrenadorMapper
    EntrenadorService metodo crear
    Controller endpoint crear
2. la primera vez que ejecutas crear con nombre ash se crea en la bd
    pero la segunda vez da un error 500, ya que en la entidad entrendaor el nombre es unique=true.
3. Entrenador service metodo actualizar
    Controller metodo actualizar
4. Service metodo eliminar y en Controller, no se borra aquellos entrenadores que tienen pokemon error 500.
si al liberar hay que devolver algo habria que actualizar

en la consola hibernate lanza tres querys, buscar de donde vienen: (una de ellas en el mapper)
204 no content
mirar donde devulve 404 response status de la excepción.

## excepciones no capturadas
1. endpoint mal escrito GET http://localhost:8080/api/v1/pokemons 404
2. PUT http://localhost:8080/api/v1/pokemon método no permitido 405 ({id})



