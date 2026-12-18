package ec.edu.monster.controller;

import com.mongodb.MongoException;

import ec.edu.monster.dao.CargoDAO;
import ec.edu.monster.dao.DepartamentoDAO;
import ec.edu.monster.model.Cargo;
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

@Named("cargoController")
@ViewScoped
public class CargoController implements Serializable {

    private static final long serialVersionUID = 1L;

    private static final Logger LOGGER =
            Logger.getLogger(CargoController.class.getName());

    private List<Cargo> lista = new ArrayList<>();
    private List<Departamento> departamentos = new ArrayList<>();

    private Cargo nuevo = new Cargo();

    // Solo tiene valor cuando la ventana de modificación está abierta.
    private Cargo edicion;

    @PostConstruct
    public void iniciar() {
        cargar();
    }

    private void cargar() {
        try {
            departamentos = new DepartamentoDAO().listar();
            lista = new CargoDAO().listar();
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

        try {
            if (!validar(nuevo)) {
                return null;
            }

            if (!new CargoDAO().insertar(nuevo)) {
                error("Ya existe un cargo con el código " + codigo + ".");
                return null;
            }

            info("Cargo " + codigo + " registrado correctamente.");
            nuevo = new Cargo();
            cargar();
        } catch (MongoException ex) {
            registrarError(ex, "No se pudo registrar el cargo.");
        }

        return null;
    }

    public String editar(Cargo cargo) {
        // Copia: la tabla no cambia mientras no se guarde.
        edicion = new Cargo(
                cargo.getCodigo(),
                cargo.getCodigoDepartamento(),
                cargo.getDescripcion());
        return null;
    }

    public String actualizar() {
        if (edicion == null) {
            return null;
        }

        edicion.setDescripcion(limpiar(edicion.getDescripcion()));

        try {
            if (!validar(edicion)) {
                return null;
            }

            if (new CargoDAO().actualizar(edicion)) {
                info("Cargo " + edicion.getCodigo() + " actualizado correctamente.");
            } else {
                error("El cargo " + edicion.getCodigo() + " ya no existe.");
            }

            edicion = null;
            cargar();
        } catch (MongoException ex) {
            registrarError(ex, "No se pudo actualizar el cargo.");
        }

        return null;
    }

    public String eliminar(Cargo cargo) {
        String codigo = cargo.getCodigo();

        try {
            if (new CargoDAO().eliminar(codigo)) {
                info("Cargo " + codigo + " eliminado correctamente.");
            } else {
                error("El cargo " + codigo + " ya no existe.");
            }

            cargar();
        } catch (MongoException ex) {
            registrarError(ex, "No se pudo eliminar el cargo.");
        }

        return null;
    }

    /** Vuelve a abrir la página: vacía el formulario y cierra la ventana. */
    public String reiniciar() {
        return "/cargos.xhtml?faces-redirect=true";
    }

    public String nombreDepartamento(String codigo) {
        for (Departamento departamento : departamentos) {
            if (departamento.getCodigo().equals(codigo)) {
                return departamento.getDescripcion();
            }
        }
        return "(no existe)";
    }

    private boolean validar(Cargo cargo) {
        if (cargo.getDescripcion().isEmpty()) {
            error("Ingrese la descripción del cargo.");
            return false;
        }

        if (cargo.getDescripcion().length() > 50) {
            error("La descripción no puede superar 50 caracteres.");
            return false;
        }

        if (!new DepartamentoDAO().existe(cargo.getCodigoDepartamento())) {
            error("El departamento seleccionado ya no existe.");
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

    public List<Cargo> getLista() {
        return lista;
    }

    public List<Departamento> getDepartamentos() {
        return departamentos;
    }

    public Cargo getNuevo() {
        return nuevo;
    }

    public Cargo getEdicion() {
        return edicion;
    }
}
