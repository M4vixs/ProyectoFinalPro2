/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.ejercitopruebafinal.Capacidades;

import com.mycompany.ejercitopruebafinal.Entidades.Servicio;
import com.mycompany.ejercitopruebafinal.Entidades.Usuario;

import java.util.List;

/**
 *
 * @author enzol
 */
public interface CapacidadSuboficial {
     public Servicio AgregarServicios(Servicio s);
     public void MostrarDatos();
     public void asignarServicioASoldado();
     public Class<?>[] obtenerServicios();
     public Servicio crearServicio(Class<?> clase, int codigo);
     public void mostrarSoldados();
     public void mostrarMenu();
     public boolean eliminarUsuario(int idUsuario);
     public boolean eliminarServicio(int idServicio);
     public List<Usuario> obtenerListaSoldados();
}
