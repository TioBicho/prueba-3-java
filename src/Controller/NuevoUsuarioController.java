package Controller;

import Model.ColeccionUsuarios;
import View.VentanaNuevoUsuario;

public class NuevoUsuarioController {

    private ColeccionUsuarios modelo;
    private VentanaNuevoUsuario vista;

    public NuevoUsuarioController(ColeccionUsuarios modelo) {
        this.modelo = modelo;
        this.vista = new VentanaNuevoUsuario(this);
        this.vista.setVisible(true);
    }

    // Aquí podrás agregar los métodos que la vista llame:
    public boolean agregarUsuario(String nombre, String correo, String pass, String rol, int edad) {
        return modelo.agregarUsuario(nombre, correo, pass, rol, edad);
    }
}
