package ec.edu.monster.model;

import java.io.Serializable;

public class Usuario implements Serializable {
    
    private String codigo;
    
    private String codigoPersona;
    
    private String codigoEstado;
    
    private String contrasenaAlmacenada;
    
    private int intentosFallidos;
    
    public Usuario() {
    }
    
    public Usuario(String codigo, String codigoPersona, String codigoEstado, String contrasenaAlmacenada, int intentosFallidos) {
        this.codigo = codigo;
        this.codigoPersona = codigoPersona;
        this.codigoEstado = codigoEstado;
        this.contrasenaAlmacenada = contrasenaAlmacenada;
        this.intentosFallidos = intentosFallidos;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getCodigoPersona() {
        return codigoPersona;
    }

    public void setCodigoPersona(String codigoPersona) {
        this.codigoPersona = codigoPersona;
    }

    public String getCodigoEstado() {
        return codigoEstado;
    }

    public void setCodigoEstado(String codigoEstado) {
        this.codigoEstado = codigoEstado;
    }

    public String getContrasenaAlmacenada() {
        return contrasenaAlmacenada;
    }

    public void setContrasenaAlmacenada(String contrasenaAlmacenada) {
        this.contrasenaAlmacenada = contrasenaAlmacenada;
    }

    public int getIntentosFallidos() {
        return intentosFallidos;
    }

    public void setIntentosFallidos(int intentosFallidos) {
        this.intentosFallidos = intentosFallidos;
    }
}