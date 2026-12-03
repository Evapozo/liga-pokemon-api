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

## paso 4
