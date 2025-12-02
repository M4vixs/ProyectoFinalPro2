/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercitopruebafinal.DAO;

/**
 *
 * @author enzol
 */

import com.mycompany.ejercitopruebafinal.Capacidades.CapacidadOficial;
import static com.mycompany.ejercitopruebafinal.Conexion.Conexion.getConexion;

import com.mycompany.ejercitopruebafinal.Entidades.*;

import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 *
 * @author enzol
 */
public class OficialDAO implements CapacidadOficial {

    @Override
    public boolean ReasignarUsuarioCuartel(int codigoUser, int codigoCuartel) {
        System.out.println("Codigo user: "+codigoUser);
        System.out.println("Codigo cuartel: "+codigoCuartel);
        PreparedStatement ps;
        //ResultSet rs;
        Connection con = getConexion();
        //"INSERT INTO cuartel(nombre_cuartel, ubicacion)" + " Values(?,?)";
        var sql = "UPDATE usuario set id_cuartel=? where id_user=?;";
        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, codigoCuartel);
            ps.setInt(2, codigoUser);
            ps.execute();
            return true;
        } catch (Exception e) {
            System.out.println("Error al reasignar un cuartel " + e.getMessage());
        } finally {
            try {
                con.close();
            } catch (Exception e) {
                System.out.println("Error al cerrar conexion " + e.getMessage());
            }

        }
        return false;
    }

    @Override
    public boolean ReasignarUsuarioCompania(int codigoUser, int codigoCompania) {
        UsuarioDAO userDao = new UsuarioDAO();
        Scanner escaner = new Scanner(System.in);
        //UPDATE usuario set id_compania=10 where id_user=10;
//        Usuario userPrueba = new Usuario();
//        userPrueba = userDao.validarID(codigoUser);
//
//        if (userPrueba.getComp() != null) {
//
//        }
        System.out.println("Codigo user: "+codigoUser);
        System.out.println("Codigo compania: "+codigoCompania);
        PreparedStatement ps;
        //ResultSet rs;
        Connection con = getConexion();
        //"INSERT INTO cuartel(nombre_cuartel, ubicacion)" + " Values(?,?)";
        var sql = "UPDATE usuario set id_compania=? where id_user=?;";
        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, codigoCompania);
            ps.setInt(2, codigoUser);
            ps.execute();
            System.out.println("Cuartel");
            return true;
        } catch (Exception e) {
            System.out.println("Error al reasignar una compania " + e.getMessage());
        } finally {
            try {
                con.close();
            } catch (Exception e) {
                System.out.println("Error al cerrar conexion " + e.getMessage());
            }

        }
        return false;

    }

    @Override
    public boolean ReasignarUsuarioCuerpo(int codigoUser, int codigoCuerpo) {
        System.out.println("Codigo user: "+codigoUser);
        System.out.println("Codigo compania: "+codigoCuerpo);
        PreparedStatement ps;
        //ResultSet rs;
        Connection con = getConexion();
        //"INSERT INTO cuartel(nombre_cuartel, ubicacion)" + " Values(?,?)";
        var sql = "UPDATE usuario set id_cuerpo=? where id_user=?;";
        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, codigoCuerpo);
            ps.setInt(2, codigoUser);
            ps.execute();
            return true;
        } catch (Exception e) {
            System.out.println("Error al reasignar un cuerpo " + e.getMessage());
        } finally {
            try {
                con.close();
            } catch (Exception e) {
                System.out.println("Error al cerrar conexion " + e.getMessage());
            }

        }
        return false;
    }

    @Override
    public boolean CrearCuartel(String nombre_cuartel, String ubicacion) {
        PreparedStatement ps;
        //ResultSet rs;
        Connection con = getConexion();
        //"INSERT INTO cuartel(nombre_cuartel, ubicacion)" + " Values(?,?)";
        var sql = "INSERT INTO cuartel(nombre_cuartel, ubicacion)" + " Values(?,?)";;
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, nombre_cuartel);
            ps.setString(2, ubicacion);
            ps.execute();
            System.out.println("Cuartel");
            return true;
        } catch (Exception e) {
            System.out.println("Error al agregar un Cuartel " + e.getMessage());
        } finally {
            try {
                con.close();
            } catch (Exception e) {
                System.out.println("Error al cerrar conexion " + e.getMessage());
            }

        }
        return false;
    }

    @Override
    public boolean CrearCuerpo(String denominacion_cuerpo) {
        PreparedStatement ps;
        //ResultSet rs;
        Connection con = getConexion();
        //"INSERT INTO cuerpo(denominacion_cuerpo)"+ " Values(?)";
        var sql = "INSERT INTO cuerpo(denominacion_cuerpo)" + " Values(?)";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, denominacion_cuerpo);
            ps.execute();
            System.out.println("Cuerpo");
            return true;
        } catch (Exception e) {
            System.out.println("Error al agregar un cuerpo " + e.getMessage());
        } finally {
            try {
                con.close();
            } catch (Exception e) {
                System.out.println("Error al cerrar conexion " + e.getMessage());
            }

        }
        return false;
    }

    @Override
    public boolean CrearCompania(String denominacion_compania) {
        PreparedStatement ps;
        //ResultSet rs;
        Connection con = getConexion();
        //"INSERT INTO compania(denominacion_compania)"+ "Values(?);";
        var sql = "INSERT INTO compania(denominacion_compania)" + "Values(?);";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, denominacion_compania);
            ps.execute();
            System.out.println("Compania");
            return true;
        } catch (Exception e) {
            System.out.println("Error al agregar un Compania " + e.getMessage());
        } finally {
            try {
                con.close();
            } catch (Exception e) {
                System.out.println("Error al cerrar conexion " + e.getMessage());
            }

        }
        return false;
    }

    @Override
    public boolean asignarServicioASoldado(int codigoUser, int codigoServ) {
        // --- ¡AQUÍ VA LA NUEVA LÓGICA! ---

        // Asumo que tu tabla intermedia se llama 'usuario_servicios'
        String sql = "INSERT INTO realizaservicio (id_user, id_servicio, fecha_realizacion) VALUES (?, ?, ?)";

        Connection con = getConexion();
        PreparedStatement ps = null;

        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, codigoUser);
            ps.setInt(2, codigoServ);

            ps.setDate(3, new java.sql.Date(System.currentTimeMillis()));

            // executeUpdate() se usa para INSERT, UPDATE, DELETE
            // Devuelve el número de filas afectadas (debería ser 1)
            int filasAfectadas = ps.executeUpdate();

            return filasAfectadas > 0; // Devuelve true si se insertó con éxito

        } catch (Exception e) {
            System.out.println("Error al asignar servicio: " + e.getMessage());
            return false;
        } finally {
            // Cerramos todas las conexiones
            try {
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (Exception e) {
                System.out.println("Error al cerrar conexion: " + e.getMessage());
            }
        }
    }



    @Override
    public Class<?>[] obtenerServicios() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    //Class<?> clase, int codigo
    public boolean crearServicio(String Nombre_servicio, String Descripcion) {
        var sql = "INSERT INTO servicios(nombre_servicio,descripcion)" + "Values(?,?);";

        Connection con = getConexion();
        PreparedStatement ps = null;

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, Nombre_servicio);
            ps.setString(2, Descripcion);
            ps.execute();
            System.out.println("Servicio");
            return true;
        } catch (Exception e) {
            System.out.println("Error al agregar un servicio " + e.getMessage());
        } finally {
            try {
                con.close();
            } catch (Exception e) {
                System.out.println("Error al cerrar conexion " + e.getMessage());
            }

        }
        return false;
    }

    @Override
    public boolean crearNuevoUsuario(String nombre, String apellido, String email, String password, String rol, int idCuerpo, int idCompania, int idCuartel) {

        // 1. Hasheamos la contraseña (Seguridad)
        PasswordEncoder encoder = new BCryptPasswordEncoder();
        String passwordHasheado = encoder.encode(password);

        // 2. SQL para insertar
        String sql = "INSERT INTO usuario (nombre, apellido, email, contrasenia, rol, id_cuerpo, id_compania, id_cuartel) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        Connection con = getConexion();
        PreparedStatement ps = null;

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, nombre);
            ps.setString(2, apellido);
            ps.setString(3, email);
            ps.setString(4, passwordHasheado); // Guardamos el hash, no el texto plano
            ps.setString(5, rol);       // Ej: "SOLDADO", "SUBOFICIAL"
            ps.setInt(6, idCuerpo);
            ps.setInt(7, idCompania);
            ps.setInt(8, idCuartel);

            ps.execute();
            return true;

        } catch (Exception e) {
            System.out.println("Error al crear usuario: " + e.getMessage());
            return false;
        } finally {
            try { if(con!=null) con.close(); } catch(Exception e){}
        }
    }

    @Override
    public void mostrarMenu() {
        System.out.println("\n");
        System.out.println("---Menu Oficial---\n");
    }






    public List<Usuario> obtenerTodosLosUsuarios() {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT u.*, c.denominacion_cuerpo, com.denominacion_compania, cua.nombre_cuartel " +
                "FROM usuario u " +
                "LEFT JOIN cuerpo c ON u.id_cuerpo = c.id_cuerpo " +
                "LEFT JOIN compania com ON u.id_compania = com.id_compania " +
                "LEFT JOIN cuartel cua ON u.id_cuartel = cua.id_cuartel";

        try (Connection con = getConexion(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Usuario u = new Usuario();
                u.setCodigo(rs.getInt("id_user"));
                u.setNombre(rs.getString("nombre"));
                u.setApellido(rs.getString("apellido"));
                u.setEmail(rs.getString("email"));
                u.setTipoUser(rs.getString("rol"));

                // Usamos los métodos "mentirosos" o setters normales para llenar los objetos
                u.setNombreCuerpo(rs.getString("denominacion_cuerpo"));
                u.setNombreCompania(rs.getString("denominacion_compania"));
                u.setNombreCuartel(rs.getString("nombre_cuartel"));

                lista.add(u);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    // 2. LISTAR CUERPOS
    public List<Cuerpo> obtenerTodosLosCuerpos() {
        List<Cuerpo> lista = new ArrayList<>();
        String sql = "SELECT * FROM cuerpo";
        try (Connection con = getConexion(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Cuerpo c = new Cuerpo();
                c.setCodigo(rs.getInt("id_cuerpo"));
                c.setDenominacion_cuerpo(rs.getString("denominacion_cuerpo"));
                lista.add(c);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return lista;
    }

    // 3. LISTAR CUARTELES
    public List<Cuartel> obtenerTodosLosCuarteles() {
        List<Cuartel> lista = new ArrayList<>();
        String sql = "SELECT * FROM cuartel";
        try (Connection con = getConexion(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Cuartel c = new Cuartel();
                c.setCodigo(rs.getInt("id_cuartel"));
                c.setNombre_cuartel(rs.getString("nombre_cuartel"));
                c.setUbicacion(rs.getString("ubicacion"));
                lista.add(c);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return lista;
    }

    // 4. LISTAR COMPAÑÍAS
    public List<Compania> obtenerTodasLasCompanias() {
        List<Compania> lista = new ArrayList<>();
        String sql = "SELECT * FROM compania";
        try (Connection con = getConexion(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Compania c = new Compania();
                c.setCodigo(rs.getInt("id_compania"));
                c.setDenominacion_compania(rs.getString("denominacion_compania"));
                lista.add(c);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return lista;
    }


    public Usuario buscarPorId(int id) {
        Connection con = getConexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Usuario user = null;

        String sql = "SELECT u.*, c.denominacion_cuerpo, com.denominacion_compania, cua.nombre_cuartel " +
                "FROM usuario u " +
                "LEFT JOIN cuerpo c ON u.id_cuerpo = c.id_cuerpo " +
                "LEFT JOIN compania com ON u.id_compania = com.id_compania " +
                "LEFT JOIN cuartel cua ON u.id_cuartel = cua.id_cuartel " +
                "WHERE u.id_user = ?"; // <--- CAMBIO AQUÍ

        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();

            if (rs.next()) {
                user = new Usuario();
                user.setCodigo(rs.getInt("id_user"));
                user.setNombre(rs.getString("nombre"));
                user.setApellido(rs.getString("apellido"));
                user.setTipoUser(rs.getString("rol"));
                user.setEmail(rs.getString("email"));
                // Usamos los métodos "mentirosos" que creamos antes para simplificar
                user.setNombreCuerpo(rs.getString("denominacion_cuerpo"));
                user.setNombreCompania(rs.getString("denominacion_compania"));
                user.setNombreCuartel(rs.getString("nombre_cuartel"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if(con!=null) con.close(); } catch(Exception e){}
        }
        return user;
    }


    // ELIMINAR

    @Override
    public boolean eliminarUsuario(int idUsuario) {
        String sql = "DELETE FROM usuario WHERE id_user = ?";
        return ejecutarDelete(sql, idUsuario);
    }

    @Override
    public boolean eliminarCuerpo(int idCuerpo) {
        String sql = "DELETE FROM cuerpo WHERE id_cuerpo = ?";
        return ejecutarDelete(sql, idCuerpo);
    }

    @Override
    public boolean eliminarCompania(int idCompania) {
        String sql = "DELETE FROM compania WHERE id_compania = ?";
        return ejecutarDelete(sql, idCompania);
    }

    public boolean eliminarCuartel(int idCuartel) {
        String sql = "DELETE FROM cuartel WHERE id_cuartel = ?";
        return ejecutarDelete(sql, idCuartel);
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








    public Cuerpo buscarCuerpoPorId(int id) {
        String sql = "SELECT * FROM cuerpo WHERE id_cuerpo = ?";

        // Llamamos al método genérico y le hacemos CASTING ((Cuerpo))
        return (Cuerpo) buscarEntidad(sql, id, rs -> {
            Cuerpo c = new Cuerpo();
            c.setCodigo(rs.getInt("id_cuerpo"));
            c.setDenominacion_cuerpo(rs.getString("denominacion_cuerpo"));
            return c;
        });
    }

    public Compania buscarCompaniaPorId(int id) {
        String sql = "SELECT * FROM compania WHERE id_compania = ?";
        // Casting a (Compania)
        return (Compania) buscarEntidad(sql, id, rs -> {
            Compania c = new Compania();
            c.setCodigo(rs.getInt("id_compania"));
            c.setDenominacion_compania(rs.getString("denominacion_compania"));
            return c;
        });
    }

    public Cuartel buscarCuartelPorId(int id) {
        String sql = "SELECT * FROM cuartel WHERE id_cuartel = ?";
        // Casting a (Cuartel)
        return (Cuartel) buscarEntidad(sql, id, rs -> {
            Cuartel c = new Cuartel();
            c.setCodigo(rs.getInt("id_cuartel"));
            c.setNombre_cuartel(rs.getString("nombre_cuartel"));
            c.setUbicacion(rs.getString("ubicacion"));
            return c;
        });
    }

    public Servicio buscarServicioPorId(int id) {
        String sql = "SELECT * FROM servicios WHERE id_servicio = ?";
        // Casting a (Servicios)
        return (Servicio) buscarEntidad(sql, id, rs -> {
            Servicio s = new Servicio();
            s.setCodigo(rs.getInt("id_servicio"));
            s.setNombre_servicio(rs.getString("nombre_servicio"));
            s.setDescripcion(rs.getString("descripcion"));
            return s;
        });
    }

    private Object buscarEntidad(String sql, int id, Mapper mapper) {
        Connection con = getConexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();

            if (rs.next()) {
                // Usamos el mapper para convertir los datos en un Objeto
                return mapper.map(rs);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if(con!=null) con.close(); } catch(Exception e){}
        }
        return null;
    }

    interface Mapper {
        Object map(ResultSet rs) throws java.sql.SQLException;
    }






}