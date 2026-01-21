package Controller;

import Model.ColeccionUsuarios;
import View.VentanaPrincipal;

public class PrincipalController {
    
    private ColeccionUsuarios modelo;
    private VentanaPrincipal vista;

    public PrincipalController() {
        modelo = new ColeccionUsuarios();
        vista = new VentanaPrincipal(this);
        vista.setVisible(true);
    }

    public PrincipalController(ColeccionUsuarios modelo) {
        this.modelo = modelo;
        vista = new VentanaPrincipal(this);
        vista.setVisible(true);
    }

    // ========================================================
    // MÉTODOS PARA ABRIR LAS OTRAS VENTANAS DESDE EL PRINCIPAL
    // ========================================================

    public void abrirVentanaNuevoUsuario() {
        new NuevoUsuarioController(modelo);
    }

    public void abrirVentanaModificarUsuario() {
        new ModificarUsuarioController(modelo);
    }

    public void abrirVentanaEliminarUsuario() {
        new EliminarUsuarioController(modelo);
    }

    public void abrirVentanaBuscarUsuario() {
        new BuscarUsuarioController(modelo);
    }
}
