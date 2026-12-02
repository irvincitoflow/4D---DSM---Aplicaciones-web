import {Router} from "express";
//instancia del router
const tareasRouter = Router();

//simulacion de una base de datos
const tareas  = [
    {id:1,nombre:"Tarea 1", completada:false}
]

// contador para los ids nuevos, empieza en el siguiente al ultimo que ya existe
// como solo sube y nunca baja, un id eliminado no se vuelve a repetir
let siguienteId = Math.max(...tareas.map(t => t.id)) + 1

// funcion para validar que el id de la ruta sea un numero entero positivo
const idValido = (valor) => /^\d+$/.test(valor) && parseInt(valor) > 0

// servicios

// consultar todas las tareas
tareasRouter.get("/", (req,res) => {
    res.status(200).json(tareas)
});

// consultar una tarea por id
tareasRouter.get("/:id", (req, res) => {
    const id = req.params.id

    if (!idValido(id)){
        return res.status(400).json({error: "El id debe ser un numero entero positivo"})
    }

    const tarea = tareas.find(tarea => tarea.id === parseInt(id))

    if (!tarea){
        return res.status(404).json({error: "Tarea no encontrada"})
    }

    res.status(200).json(tarea)
})

// registrar una tarea, solo recibe el nombre y completada siempre empieza en false
tareasRouter.post("/", (req, res) => {
    const {nombre} = req.body ?? {}

    if (nombre === undefined || nombre === null){
        return res.status(400).json({error: "El nombre es requerido"})
    }

    if (typeof nombre !== "string"){
        return res.status(400).json({error: "El nombre debe ser texto"})
    }

    if (nombre.trim() === ""){
        return res.status(400).json({error: "El nombre no puede estar vacio"})
    }

    const nuevaTarea = {
        id: siguienteId++,
        nombre: nombre.trim(),
        completada: false
    }

    tareas.push(nuevaTarea)

    res.status(201).json(nuevaTarea)
})

// actualizar una tarea
tareasRouter.patch("/:id", (req, res) =>{
    // con req.params se sacan los datos de la ruta
    const id = req.params.id

    if (!idValido(id)){
        return res.status(400).json({error: "El id debe ser un numero entero positivo"})
    }

    // desestructuracion del objeto, saca los datos del body en constantes independientes
    const {nombre, completada} = req.body ?? {}

    //validar los datos
    if (typeof nombre !== "string" || nombre.trim() === ""){
        return res.status(400).json({error: "El nombre es requerido y debe ser texto"})
    }

    if (typeof completada !== "boolean"){
        return res.status(400).json({error: "La completada es requerida y debe ser true o false"})
    }

    // el .find encuentra la tarea que tenga el id que se mando
    const tarea = tareas.find(tarea => tarea.id === parseInt(id))

    if (!tarea){
        return res.status(404).json({error: "Tarea no encontrada"})
    }

    // en caso de que exista se actualiza el objeto que esta en el arreglo
    tarea.nombre = nombre.trim()
    tarea.completada = completada

    res.status(200).json(tarea)
})

// eliminar una tarea
tareasRouter.delete("/:id", (req, res) => {
    const id = req.params.id

    if (!idValido(id)){
        return res.status(400).json({error: "El id debe ser un numero entero positivo"})
    }

    // findIndex regresa la posicion en el arreglo, o -1 si no existe
    const posicion = tareas.findIndex(tarea => tarea.id === parseInt(id))

    if (posicion === -1){
        return res.status(404).json({error: "Tarea no encontrada"})
    }

    const eliminada = tareas.splice(posicion, 1)[0]

    res.status(200).json({mensaje: "Tarea eliminada", tarea: eliminada})
})

export default tareasRouter;