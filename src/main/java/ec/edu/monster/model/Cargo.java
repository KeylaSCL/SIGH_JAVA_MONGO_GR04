package ec.edu.monster.model;

import java.io.Serializable;

public class Cargo implements Serializable {

    private static final long serialVersionUID = 1L;

    private String codigo;

    private String codigoDepartamento;

    private String descripcion;

    public Cargo() {
    }

    public Cargo(String codigo, String codigoDepartamento, String descripcion) {
        this.codigo = codigo;
        this.codigoDepartamento = codigoDepartamento;
        this.descripcion = descripcion;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getCodigoDepartamento() {
        return codigoDepartamento;
    }

    public void setCodigoDepartamento(String codigoDepartamento) {
        this.codigoDepartamento = codigoDepartamento;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
