package ec.edu.monster.dao;

import com.mongodb.ErrorCategory;
import com.mongodb.MongoWriteException;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Sorts;
import com.mongodb.client.model.Updates;

import ec.edu.monster.model.Cargo;
import ec.edu.monster.util.ConexionBD;

import org.bson.Document;

import java.util.ArrayList;
import java.util.List;

public class CargoDAO {

    private MongoCollection<Document> coleccion() {
        return ConexionBD.obtenerBase().getCollection("PECAR_CARGO");
    }

    public List<Cargo> listar() {
        List<Cargo> lista = new ArrayList<>();

        for (Document d : coleccion().find().sort(Sorts.ascending("_id"))) {
            lista.add(new Cargo(
                    d.getString("_id"),
                    d.getString("PEDEP_CODIGO"),
                    d.getString("PECAR_DESCRI")));
        }

        return lista;
    }

    public boolean hayEnDepartamento(String codigoDepartamento) {
        return coleccion()
                .find(Filters.eq("PEDEP_CODIGO", codigoDepartamento))
                .first() != null;
    }

    /** Devuelve false si ya existe un cargo con ese código. */
    public boolean insertar(Cargo cargo) {
        try {
            coleccion().insertOne(new Document("_id", cargo.getCodigo())
                    .append("PEDEP_CODIGO", cargo.getCodigoDepartamento())
                    .append("PECAR_DESCRI", cargo.getDescripcion()));
            return true;
        } catch (MongoWriteException ex) {
            if (ex.getError().getCategory() == ErrorCategory.DUPLICATE_KEY) {
                return false;
            }
            throw ex;
        }
    }

    /** Modifica descripción y departamento; el código no cambia. */
    public boolean actualizar(Cargo cargo) {
        return coleccion().updateOne(
                Filters.eq("_id", cargo.getCodigo()),
                Updates.combine(
                        Updates.set("PEDEP_CODIGO", cargo.getCodigoDepartamento()),
                        Updates.set("PECAR_DESCRI", cargo.getDescripcion())))
                .getMatchedCount() > 0;
    }

    public boolean eliminar(String codigo) {
        return coleccion()
                .deleteOne(Filters.eq("_id", codigo))
                .getDeletedCount() > 0;
    }
}
