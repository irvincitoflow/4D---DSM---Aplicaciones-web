import express from 'express';
import inventarioRouter from './service/InventarioService.js';

const app = express();

app.use(express.json());
app.use('/api/inventario', inventarioRouter);

export default app;