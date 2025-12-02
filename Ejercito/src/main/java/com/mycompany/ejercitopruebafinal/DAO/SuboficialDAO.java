/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercitopruebafinal.DAO;

/**
 *
 * @author enzol
 */
import com.mycompany.ejercitopruebafinal.Capacidades.CapacidadSuboficial;
import static com.mycompany.ejercitopruebafinal.Conexion.Conexion.getConexion;
import com.mycompany.ejercitopruebafinal.Entidades.Servicio;
import com.mycompany.ejercitopruebafinal.Entidades.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class SuboficialDAO implements CapacidadSuboficial {


    @Override
    public Servicio crearServicio(Class<?> clase, int codigo) {
        return null;
    }

    // Método real que usaremos
    public boolean crearNuevoServicio(Servicio servicio) {
        String sql = "INSERT INTO servicios (nombre_servicio, descripcion) VALUES (?, ?)";
        Connection con = getConexion();
        PreparedStatement ps = null;
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, servicio.getNombre_servicio());
            ps.setString(2, servicio.getDescripcion());
            ps.execute();
            return true;
        } catch (Exception e) {
            System.out.println("Error al crear servicio: " + e.getMessage());
            return false;
        } finally {
            try { if(con!=null) con.close(); } catch(Exception e){}
        }
    }

    // --- 2. MOSTRAR SOLDADOS ---
    @Override
    public void mostrarSoldados() {
        // Este método de la interfaz era void (para consola).
        // Crearemos uno nuevo que devuelva una lista para la web.
    }

    // --- Métodos de interfaz no usados en web ---
    @Override
    public Servicio AgregarServicios(Servicio s) { return null; }
    @Override
    public void MostrarDatos() {}
    @Override
    public void asignarServicioASoldado() {}
    @Override
    public Class<?>[] obtenerServicios() { return null; }
    @Override
    public void mostrarMenu() {}



    public boolean asignarServicioAUsuario(int idUsuarioDestino, int idServicio) throws Exception {

        UsuarioDAO usuarioDao = new UsuarioDAO();
        String rolDestino = usuarioDao.getRolById(idUsuarioDestino);

        if (rolDestino.trim().toUpperCase().equals("OFICIAL")) {
            throw new Exception("No tiene permiso para asignar servicios a un Oficial.");
        }

        if (rolDestino.equals("NOT_FOUND")) {
            throw new Exception("El ID de usuario destino no existe.");
        }

        String sql = "INSERT INTO realizaservicio (id_user, id_servicio, fecha_realizacion, estado) VALUES (?, ?, ?, ?)";
        Connection con = getConexion();
        PreparedStatement ps = null;

        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, idUsuarioDestino);
            ps.setInt(2, idServicio);
            ps.setDate(3, new java.sql.Date(System.currentTimeMillis())); // Fecha actual
            ps.setBoolean(4, false); // Estado PENDIENTE (false)

            ps.execute();
            return true;
        } catch (Exception e) {
            System.out.println("Error al asignar servicio (DAO): " + e.getMessage());
            throw e; // Relanza el error
        } finally {
            try { if(con!=null) con.close(); } catch(Exception e){}
        }
    }

    @Override
    public boolean eliminarUsuario(int idUsuario) {
        String sql = "DELETE FROM usuario WHERE id_user = ?";
        return ejecutarDelete(sql, idUsuario);
    }

    public boolean eliminarServicio(int idServicio) {
        String sql = "DELETE FROM servicios WHERE id_servicio = ?";
        return ejecutarDelete(sql, idServicio);
    }


    private boolean ejecutarDelete(String sql, int id) {
        Connection con = getConexion();
        PreparedStatement ps = null;
        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            int filas = ps.executeUpdate();
            return filas > 0;
        } catch (Exception e) {
            System.out.println("Error al eliminar ID " + id + ": " + e.getMessage());
            return false; // Falló (probablemente por clave foránea)
        } finally {
            try { if(con!=null) con.close(); } catch(Exception e){}
        }
    }


    public String asignarServicioRestringido(int idUsuarioDestino, int idServicio) {

        // 1. BUSCAMOS AL USUARIO DESTINO PARA VER QUIÉN ES
        UsuarioDAO usuarioDao = new UsuarioDAO();
        Usuario destino = usuarioDao.buscarPorId(idUsuarioDestino);

        // 2. VALIDACIONES DE SEGURIDAD
        if (destino == null) {
            return "Usuario no encontrado";
        }

        // REGLA DE ORO: Si es OFICIAL, bloqueamos.
        if ("OFICIAL".equalsIgnoreCase(destino.getTipoUser())) {
            return "ERROR_RANGO"; // Código de error especial
        }
        if ("SUBOFICIAL".equalsIgnoreCase(destino.getTipoUser())) {
            return "ERROR_RANGO"; // Código de error especial
        }

        // 3. SI PASA, HACEMOS LA ASIGNACIÓN (INSERT)
        String sql = "INSERT INTO realizaservicio (id_user, id_servicio, fecha_realizacion, estado) VALUES (?, ?, ?, ?)";
        Connection con = getConexion();
        PreparedStatement ps = null;

        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, idUsuarioDestino);
            ps.setInt(2, idServicio);
            // Fecha de hoy
            ps.setDate(3, new java.sql.Date(System.currentTimeMillis()));
            // Estado false (Pendiente)
            ps.setBoolean(4, false);

            ps.execute();
            return "OK"; // Éxito

        } catch (Exception e) {
            System.out.println("Error SQL: " + e.getMessage());
            return "ERROR_BD";
        } finally {
            try { if(con!=null) con.close(); } catch(Exception e){}
        }
    }

    @Override
    public List<Usuario> obtenerListaSoldados() {
        List<Usuario> lista = new ArrayList<>();

        // SQL simple: Trae todo el que tenga rol SOLDADO
        String sql = "SELECT * FROM usuario WHERE rol = 'SOLDADO'";

        Connection con = getConexion();
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Usuario u = new Usuario();
                u.setCodigo(rs.getInt("id_user"));
                u.setNombre(rs.getString("nombre"));
                u.setApellido(rs.getString("apellido"));
                u.setEmail(rs.getString("email"));
                u.setTipoUser(rs.getString("rol"));
                // No hace falta cargar cuerpo/cuartel aquí para un listado simple

                lista.add(u);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if(con!=null) con.close(); } catch(Exception e){}
        }
        return lista;
    }


}




/*

public class SuboficialDao implements CapacidadSubOficial{
    
    
    @Override
    public Servicios AgregarServicios(Servicios s) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void MostrarDatos() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void asignarServicioASoldado() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Class<?>[] obtenerServicios() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Servicios crearServicio(Class<?> clase, int codigo) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void mostrarSoldados() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void mostrarMenu() {
        System.out.println("\n");
        System.out.println("---Menu Suboficial---\n");
        
    }
    
}
*/
