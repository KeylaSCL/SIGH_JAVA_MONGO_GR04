package ec.edu.monster.dao;

import com.mongodb.ErrorCategory;
import com.mongodb.MongoWriteException;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Sorts;
import com.mongodb.client.model.Updates;

import ec.edu.monster.model.Departamento;
import ec.edu.monster.util.ConexionBD;

import org.bson.Document;

import java.util.ArrayList;
import java.util.List;

public class DepartamentoDAO {

    private MongoCollection<Document> coleccion() {
        return ConexionBD.obtenerBase().getCollection("PEDEP_DEPAR");
    }

    public List<Departamento> listar() {
        List<Departamento> lista = new ArrayList<>();

        for (Document d : coleccion().find().sort(Sorts.ascending("_id"))) {
            lista.add(new Departamento(
                    d.getString("_id"),
                    d.getString("PEDEP_DESCRI")));
        }

        return lista;
    }

    public boolean existe(String codigo) {
        return coleccion().find(Filters.eq("_id", codigo)).first() != null;
    }

    /** Devuelve false si ya existe un departamento con ese código. */
    public boolean insertar(Departamento departamento) {
        try {
            coleccion().insertOne(new Document("_id", departamento.getCodigo())
                    .append("PEDEP_DESCRI", departamento.getDescripcion()));
            return true;
        } catch (MongoWriteException ex) {
            if (ex.getError().getCategory() == ErrorCategory.DUPLICATE_KEY) {
                return false;
            }
            throw ex;
        }
    }

    /** Modifica la descripción; el código no cambia. */
    public boolean actualizar(Departamento departamento) {
        return coleccion().updateOne(
                Filters.eq("_id", departamento.getCodigo()),
                Updates.set("PEDEP_DESCRI", departamento.getDescripcion()))
                .getMatchedCount() > 0;
    }

    public boolean eliminar(String codigo) {
        return coleccion()
                .deleteOne(Filters.eq("_id", codigo))
                .getDeletedCount() > 0;
    }
}
