// Filtra las filas de la tabla mientras se escribe (sin distinguir mayúsculas ni tildes).
(function () {
    'use strict';

    var caja = document.getElementById('buscador');
    if (!caja) {
        return; // La lista está vacía
    }

    function normalizar(texto) {
        return texto.toLowerCase().normalize('NFD').replace(/[\u0300-\u036f]/g, '').trim();
    }

    function filtrar() {
        var termino = normalizar(caja.value);
        var visibles = 0;

        document.querySelectorAll('table.tabla tbody tr').forEach(function (fila) {
            // La última celda son los botones: no se busca en ella.
            var texto = Array.prototype.slice.call(fila.cells, 0, -1)
                .map(function (celda) { return celda.textContent; })
                .join(' ');
            var coincide = normalizar(texto).indexOf(termino) !== -1;
            fila.classList.toggle('oculto', !coincide);
            if (coincide) {
                visibles++;
            }
        });

        document.getElementById('sinResultados').classList.toggle('oculto', visibles > 0);
    }

    caja.addEventListener('input', filtrar);
    filtrar();
})();
