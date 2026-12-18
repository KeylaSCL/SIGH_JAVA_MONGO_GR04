package ec.edu.monster.dao;

import com.mongodb.client.model.Collation;
import com.mongodb.client.model.CollationStrength;
import com.mongodb.client.model.Filters;

import ec.edu.monster.model.Usuario;
import ec.edu.monster.util.ConexionBD;

import org.bson.Document;

public class UsuarioDAO {

    // El usuario no distingue mayúsculas de minúsculas, igual que en la versión SQL.
    private static final Collation SIN_MAYUSCULAS = Collation.builder()
            .locale("es")
            .collationStrength(CollationStrength.SECONDARY)
            .build();

    public Usuario buscarPorCodigo(String codigo) {

        Document documento = ConexionBD.obtenerBase()
                .getCollection("XEUSU_USUAR")
                .find(Filters.eq("_id", codigo))
                .collation(SIN_MAYUSCULAS)
                .first();

        if (documento == null) {
            return null;
        }

        return new Usuario(
                documento.getString("_id"),
                documento.getString("PEPER_CODIGO"),
                documento.getString("XEEST_CODIGO"),
                documento.getString("XEUSU_PASWD"),
                documento.getInteger("XEUSU_INTFAL", 0));
    }
}
