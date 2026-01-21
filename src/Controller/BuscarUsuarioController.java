package Controller;

import Model.ColeccionUsuarios;
import View.VentanaBuscarUsuario;
import java.util.List;

public class BuscarUsuarioController {

    private ColeccionUsuarios modelo;
    private VentanaBuscarUsuario vista;

    public BuscarUsuarioController(ColeccionUsuarios modelo) {
        this.modelo = modelo;
        this.vista = new VentanaBuscarUsuario(this);
        this.vista.setVisible(true);
    }

    // Métodos utilizados por la vista
    public String buscarCorreo(String nombre) {
        return modelo.buscarCorreoUsuario(nombre);
    }

    public String buscarRol(String nombre) {
        return modelo.buscarRolUsuario(nombre);
    }

    public int buscarEdad(String nombre) {
        return modelo.buscarEdadUsuario(nombre);
    }
    
    public List<String> listar(){
        return modelo.listarUsuarios();
    }
}
