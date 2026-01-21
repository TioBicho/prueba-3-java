package Model;

import java.util.ArrayList;
import java.util.List;

public class ColeccionUsuarios {
    
    private List<Usuarios> lista;

    public ColeccionUsuarios() {
        lista = new ArrayList<>();
    }

    // -------------------------------
    // AGREGAR
    // -------------------------------
    public boolean agregarUsuario(String nombre, String correo, String pass, String rol, int edad){
        // Evitar duplicados por nombre
        if (buscarUsuario(nombre) != null) {
            return false; 
        }

        Usuarios usr = new Usuarios(nombre , correo, pass, rol, edad);
        return lista.add(usr);
    }

    // -------------------------------
    // LISTAR SOLO NOMBRES
    // -------------------------------
    public List<String> listarUsuarios(){
        ArrayList<String> listaNombres = new ArrayList<>();
        for(Usuarios usr: lista){
            listaNombres.add(usr.getNombre());
        }
        return listaNombres;
    }

    // -------------------------------
    // MÉTODO PRIVADO (no se expone el objeto Usuarios)
    // -------------------------------
    private Usuarios buscarUsuario(String nombre){
        for(Usuarios usr: lista){
            if(usr.getNombre().equalsIgnoreCase(nombre)){
                return usr;
            }
        }
        return null;
    }

    // -------------------------------
    // BUSCAR CORREO (sin retornar objeto)
    // -------------------------------
    public String buscarCorreoUsuario(String nombre){
        Usuarios usr = buscarUsuario(nombre);
        return (usr != null) ? usr.getCorreo() : "";
    }

    // -------------------------------
    // BUSCAR ROL
    // -------------------------------
    public String buscarRolUsuario(String nombre){
        Usuarios usr = buscarUsuario(nombre);
        return (usr != null) ? usr.getRol() : "";
    }

    // -------------------------------
    // BUSCAR EDAD
    // -------------------------------
    public int buscarEdadUsuario(String nombre){
        Usuarios usr = buscarUsuario(nombre);
        return (usr != null) ? usr.getEdad() : -1;
    }
    
    public String buscarPassUsuario(String nombre){
        Usuarios usr = buscarUsuario(nombre);
        return (usr != null) ? usr.getPass() : "";
    }

    // -------------------------------
    // ACTUALIZAR USUARIO
    // -------------------------------
    public boolean actualizarUsuario(String nombre, String nuevoCorreo, 
                                     String nuevaPass, String nuevoRol, int nuevaEdad){
        Usuarios usr = buscarUsuario(nombre);
        if (usr == null) {
            return false;
        }

        // Actualizamos sus campos
        usr.setCorreo(nuevoCorreo);
        usr.setPass(nuevaPass);
        usr.setRol(nuevoRol);
        usr.setEdad(nuevaEdad);

        return true;
    }

    // -------------------------------
    // ELIMINAR USUARIO
    // -------------------------------
    public boolean eliminarUsuario(String nombre){
        Usuarios usr = buscarUsuario(nombre);
        if (usr != null) {
            return lista.remove(usr);
        }
        return false;
    }
}
