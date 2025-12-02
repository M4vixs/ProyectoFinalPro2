/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.ejercitopruebafinal.Capacidades;

import com.mycompany.ejercitopruebafinal.Entidades.*;

/**
 *
 * @author enzol
 */
public interface CapacidadOficial {
   public boolean ReasignarUsuarioCuartel(int codigoUser, int codigoCuartel);
    public boolean ReasignarUsuarioCompania(int codigoUser, int codigoCompania);
    public boolean ReasignarUsuarioCuerpo(int codigoUser, int codigoCuerpo);
    public boolean CrearCuartel(String nombre_cuartel,String ubicacion);
    public boolean CrearCuerpo(String denominacion_cuerpo);
    public boolean CrearCompania(String denominacion_compania);
    public boolean crearServicio(String Nombre_servicio, String Descripcion);
    public boolean asignarServicioASoldado(int codigoUser,int codigoServ);
    public Class<?>[] obtenerServicios();
    //Class<?> clase, int codigo
    public void mostrarMenu();
    public boolean eliminarUsuario(int idUsuario);
    public boolean eliminarCuerpo(int idCuerpo);
    public boolean eliminarCompania(int idCompania);
    public boolean eliminarCuartel(int idCuartel);
    public boolean eliminarServicio(int idServicio);
    public boolean crearNuevoUsuario(String nombre, String apellido, String email, String password, String rol, int idCuerpo, int idCompania, int idCuartel);






}
