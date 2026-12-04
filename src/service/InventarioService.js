import { Router } from 'express';

const router = Router();

let inventario = [
    {
        id: 1,
        nombre: "Poción de vida",
        tipo: "CONSUMIBLE",
        cantidad: 5,
        valor: 50
    },
    {
        id: 2,
        nombre: "Espada de hierro",
        tipo: "ARMA",
        cantidad: 1,
        valor: 250
    },
    {
        id: 3,
        nombre: "Escudo de madera",
        tipo: "ARMADURA",
        cantidad: 1,
        valor: 100
    }
];

const TIPOS_PERMITIDOS = ['ARMA', 'ARMADURA', 'CONSUMIBLE'];

// 1. Obtener todos los objetos disponibles
router.get('/', (req, res) => {
    res.status(200).json(inventario);
});

// 2. Agregar un nuevo objeto al inventario
router.post('/', (req, res) => {
    const { nombre, tipo, cantidad, valor } = req.body;

    if (!nombre || !tipo || cantidad === undefined || valor === undefined) {
        return res.status(400).json({ mensaje: 'Todos los campos son obligatorios (nombre, tipo, cantidad, valor).' });
    }

    const tipoNormalizado = tipo.toUpperCase();
    if (!TIPOS_PERMITIDOS.includes(tipoNormalizado)) {
        return res.status(400).json({ mensaje: 'El tipo debe ser ARMA, ARMADURA o CONSUMIBLE.' });
    }

    if (typeof cantidad !== 'number' || cantidad <= 0) {
        return res.status(400).json({ mensaje: 'La cantidad debe ser mayor a cero.' });
    }

    if (typeof valor !== 'number' || valor < 0) {
        return res.status(400).json({ mensaje: 'El valor no puede ser negativo.' });
    }

    const nuevoId = inventario.length > 0
        ? Math.max(...inventario.map(item => item.id)) + 1
        : 1;

    const nuevoObjeto = {
        id: nuevoId,
        nombre,
        tipo: tipoNormalizado,
        cantidad,
        valor
    };

    inventario.push(nuevoObjeto);
    res.status(201).json(nuevoObjeto);
});

// 3. Usar un objeto por su ID
router.patch('/:id/usar', (req, res) => {
    const idBuscado = parseInt(req.params.id);
    const indice = inventario.findIndex(item => item.id === idBuscado);

    if (indice === -1) {
        return res.status(404).json({ mensaje: 'Objeto no encontrado en el inventario.' });
    }

    const objeto = inventario[indice];

    if (objeto.cantidad <= 0) {
        return res.status(400).json({ mensaje: 'No se puede utilizar un objeto con cantidad igual a cero.' });
    }

    objeto.cantidad -= 1;

    if (objeto.cantidad === 0) {
        inventario.splice(indice, 1);
        return res.status(200).json({
            mensaje: `Usaste "${objeto.nombre}". Su cantidad llegó a 0 y fue eliminado del inventario.`
        });
    }

    res.status(200).json({
        mensaje: `Usaste "${objeto.nombre}".`,
        objeto
    });
});

export default router;