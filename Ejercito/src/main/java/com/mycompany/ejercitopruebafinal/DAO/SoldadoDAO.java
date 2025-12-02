/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercitopruebafinal.DAO;

/**
 *
 * @author enzol
 */
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import com.mycompany.ejercitopruebafinal.Capacidades.CapacidadSoldado;
import static com.mycompany.ejercitopruebafinal.Conexion.Conexion.getConexion;

import com.mycompany.ejercitopruebafinal.Entidades.*;

import java.sql.Date;
import java.sql.Timestamp;
import java.time.LocalDate;


public class SoldadoDAO implements CapacidadSoldado {


    public List<Servicio> getServiciosAsignados(int idSoldado) {
        List<Servicio> servicios = new ArrayList<>();
        String sql = "SELECT s.id_servicio, s.nombre_servicio, s.descripcion, r.estado, r.fecha_realizacion, r.fecha_completado " +
                "FROM servicios s " +
                "JOIN realizaservicio r ON s.id_servicio = r.id_servicio " +
                "WHERE r.id_user = ?";

        try (Connection con = getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idSoldado);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Servicio s = new Servicio();
                s.setCodigo(rs.getInt("id_servicio"));
                s.setNombre_servicio(rs.getString("nombre_servicio"));

                // --- LÓGICA DE ESTADO (CALCULADORA) ---
                boolean realizado = rs.getBoolean("estado");
                Date fechaAsignacionSQL = rs.getDate("fecha_realizacion");
                Timestamp fechaCompletadoSQL = rs.getTimestamp("fecha_completado");
                LocalDate hoy = LocalDate.now();

                String estadoTexto = "";

                if (realizado) {
                    // Si ya lo hizo, vemos si fue a tiempo
                    if (fechaCompletadoSQL != null) {
                        LocalDate fechaCompletado = fechaCompletadoSQL.toLocalDateTime().toLocalDate();
                        LocalDate fechaAsignacion = fechaAsignacionSQL.toLocalDate();

                        if (fechaCompletado.isAfter(fechaAsignacion)) {
                            estadoTexto = "[REALIZADO CON DEMORA]";
                        } else {
                            estadoTexto = "[REALIZADO EN FECHA]";
                        }
                    } else {
                        estadoTexto = "[REALIZADO]"; // Por si falta la fecha
                    }
                } else {
                    // Si NO lo hizo, vemos si se le pasó la fecha
                    LocalDate fechaAsignacion = fechaAsignacionSQL.toLocalDate();
                    if (hoy.isAfter(fechaAsignacion)) {
                        estadoTexto = "[NO REALIZADO - VENCIDO]";
                    } else {
                        estadoTexto = "[PENDIENTE]";
                    }
                }

                // Guardamos el estado en la descripción para mostrarlo en el HTML
                s.setDescripcion(rs.getString("descripcion") + " " + estadoTexto);
                // ---------------------------------------

                servicios.add(s);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return servicios;
    }

    // Método para MARCAR como realizado
    public boolean marcarComoRealizado(int idSoldado, int idServicio) {
        String sql = "UPDATE realizaservicio SET estado = ?, fecha_completado = ? WHERE id_user = ? AND id_servicio = ?";
        try (Connection con = getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setBoolean(1, true); // Estado = true
            ps.setTimestamp(2, new java.sql.Timestamp(System.currentTimeMillis())); // Fecha = Ahora
            ps.setInt(3, idSoldado);
            ps.setInt(4, idServicio);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public void verServiciosAsignados() {throw new UnsupportedOperationException("Not supported yet.");}

    @Override
    public void MostrarDatos() {throw new UnsupportedOperationException("Not supported yet.");}

    @Override
    public void mostrarMenu() {throw new UnsupportedOperationException("Not supported yet.");}

    @Override
    public String toString() {
        return "SoldadoDao{" + '}';
    }


}