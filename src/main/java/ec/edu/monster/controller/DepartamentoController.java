package ec.edu.monster.controller;

import com.mongodb.MongoException;

import ec.edu.monster.dao.CargoDAO;
import ec.edu.monster.dao.DepartamentoDAO;
import ec.edu.monster.model.Departamento;

import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;

@Named("departamentoController")
@ViewScoped
public class DepartamentoController implements Serializable {

    private static final long serialVersionUID = 1L;

    private static final Logger LOGGER =
            Logger.getLogger(DepartamentoController.class.getName());

    private List<Departamento> lista = new ArrayList<>();

    private Departamento nuevo = new Departamento();

    // Solo tiene valor cuando la ventana de modificación está abierta.
    private Departamento edicion;

    @PostConstruct
    public void iniciar() {
        cargar();
    }

    private void cargar() {
        try {
            lista = new DepartamentoDAO().listar();
        } catch (MongoException ex) {
            registrarError(ex, "No se pudo cargar la información.");
        }
    }

    public String registrar() {
        String codigo = limpiar(nuevo.getCodigo()).toUpperCase(Locale.ROOT);
        nuevo.setCodigo(codigo);
        nuevo.setDescripcion(limpiar(nuevo.getDescripcion()));

        if (codigo.length() != 3) {
            error("El código debe tener exactamente 3 caracteres.");
            return null;
        }

        if (!validar(nuevo)) {
            return null;
        }

        try {
            if (!new DepartamentoDAO().insertar(nuevo)) {
                error("Ya existe un departamento con el código " + codigo + ".");
                return null;
            }

            info("Departamento " + codigo + " registrado correctamente.");
            nuevo = new Departamento();
            cargar();
        } catch (MongoException ex) {
            registrarError(ex, "No se pudo registrar el departamento.");
        }

        return null;
    }

    public String editar(Departamento departamento) {
        // Copia: la tabla no cambia mientras no se guarde.
        edicion = new Departamento(
                departamento.getCodigo(),
                departamento.getDescripcion());
        return null;
    }

    public String actualizar() {
        if (edicion == null) {
            return null;
        }

        edicion.setDescripcion(limpiar(edicion.getDescripcion()));

        if (!validar(edicion)) {
            return null;
        }

        try {
            if (new DepartamentoDAO().actualizar(edicion)) {
                info("Departamento " + edicion.getCodigo() + " actualizado correctamente.");
            } else {
                error("El departamento " + edicion.getCodigo() + " ya no existe.");
            }

            edicion = null;
            cargar();
        } catch (MongoException ex) {
            registrarError(ex, "No se pudo actualizar el departamento.");
        }

        return null;
    }

    public String eliminar(Departamento departamento) {
        String codigo = departamento.getCodigo();

        try {
            // MongoDB no tiene claves foráneas: se comprueba aquí.
            if (new CargoDAO().hayEnDepartamento(codigo)) {
                error("No se puede eliminar " + codigo + ": tiene cargos asignados.");
                return null;
            }

            if (new DepartamentoDAO().eliminar(codigo)) {
                info("Departamento " + codigo + " eliminado correctamente.");
            } else {
                error("El departamento " + codigo + " ya no existe.");
            }

            cargar();
        } catch (MongoException ex) {
            registrarError(ex, "No se pudo eliminar el departamento.");
        }

        return null;
    }

    /** Vuelve a abrir la página: vacía el formulario y cierra la ventana. */
    public String reiniciar() {
        return "/departamentos.xhtml?faces-redirect=true";
    }

    private boolean validar(Departamento departamento) {
        if (departamento.getDescripcion().isEmpty()) {
            error("Ingrese la descripción del departamento.");
            return false;
        }

        if (departamento.getDescripcion().length() > 50) {
            error("La descripción no puede superar 50 caracteres.");
            return false;
        }

        return true;
    }

    private static String limpiar(String texto) {
        return texto == null ? "" : texto.trim();
    }

    private void registrarError(MongoException ex, String mensaje) {
        LOGGER.log(Level.SEVERE, mensaje, ex);
        error(mensaje);
    }

    private void info(String mensaje) {
        agregarMensaje(FacesMessage.SEVERITY_INFO, mensaje);
    }

    private void error(String mensaje) {
        agregarMensaje(FacesMessage.SEVERITY_ERROR, mensaje);
    }

    private void agregarMensaje(FacesMessage.Severity nivel, String mensaje) {
        FacesContext.getCurrentInstance().addMessage(
                null, new FacesMessage(nivel, mensaje, null));
    }

    public List<Departamento> getLista() {
        return lista;
    }

    public Departamento getNuevo() {
        return nuevo;
    }

    public Departamento getEdicion() {
        return edicion;
    }
}
