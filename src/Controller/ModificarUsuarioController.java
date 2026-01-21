
package Controller;

import Model.ColeccionUsuarios;
import View.VentanaModificarUsuario;
import java.util.List;

public class ModificarUsuarioController {

    private ColeccionUsuarios modelo;
    private VentanaModificarUsuario vista;

    public ModificarUsuarioController(ColeccionUsuarios modelo) {
        this.modelo = modelo;
        this.vista = new VentanaModificarUsuario(this);
        this.vista.setVisible(true);
    }

    // Métodos expuestos para la vista:
    public boolean actualizarUsuario(String nombre, String correo, String pass, String rol, int edad) {
        return modelo.actualizarUsuario(nombre, correo, pass, rol, edad);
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
    
    public String buscarPass(String nombre){
        return modelo.buscarPassUsuario(nombre);
    }
    
    public List<String> listar(){
        return modelo.listarUsuarios();
    }
}
