package Controller;

import Model.ColeccionUsuarios;
import View.VentanaEliminarUsuario;
import java.util.List;

public class EliminarUsuarioController {

    private ColeccionUsuarios modelo;
    private VentanaEliminarUsuario vista;

    public EliminarUsuarioController(ColeccionUsuarios modelo) {
        this.modelo = modelo;
        this.vista = new VentanaEliminarUsuario(this);
        this.vista.setVisible(true);
    }

    // Métodos para la vista
    public boolean eliminarUsuario(String nombre) {
        return modelo.eliminarUsuario(nombre);
    }
    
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
