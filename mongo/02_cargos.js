// Ejecutar con:  mongosh mongo/02_cargos.js
// Departamentos de ejemplo, necesarios para registrar cargos.
const base = db.getSiblingDB('sigh_gr04');

[['D01', 'Administración'], ['D02', 'Emergencias'], ['D03', 'Enfermería']].forEach(([codigo, descripcion]) =>
    base.PEDEP_DEPAR.updateOne(
        { _id: codigo },
        { $setOnInsert: { PEDEP_DESCRI: descripcion } },
        { upsert: true }
    ));

printjson(base.PEDEP_DEPAR.find().toArray());
