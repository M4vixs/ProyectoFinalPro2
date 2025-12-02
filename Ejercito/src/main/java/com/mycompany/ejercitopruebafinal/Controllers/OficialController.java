package com.mycompany.ejercitopruebafinal.Controllers;
import com.mycompany.ejercitopruebafinal.DAO.OficialDAO;
import com.mycompany.ejercitopruebafinal.DAO.SoldadoDAO;
import com.mycompany.ejercitopruebafinal.DAO.UsuarioDAO;
import com.mycompany.ejercitopruebafinal.Entidades.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.security.Principal;
import java.util.List;

@Controller
public class OficialController {

    private OficialDAO oficialDao = new OficialDAO();
    private UsuarioDAO usuarioDao = new UsuarioDAO();
    private SoldadoDAO soldadoDao = new SoldadoDAO();



    @GetMapping("/oficial/form-agregar-usuario")
    public String vistaAgregarUsuario(Model model, Principal principal) {
        String email = principal.getName();
        Usuario usuario = usuarioDao.buscarPorEmail(email);
        model.addAttribute("usuario", usuario);
        return "Agregar/AgregarUsuarioOficial";
    }

    @GetMapping("/oficial/form-agregar-cuerpo")
    public String vistaAgregarCuerpo(Model model, Principal principal) {
        String email = principal.getName();
        Usuario usuario = usuarioDao.buscarPorEmail(email);
        model.addAttribute("usuario", usuario);
        return "Agregar/AgregarCuerpo";
    }

    @GetMapping("/oficial/form-agregar-compania")
    public String vistaAgregarCompania(Model model, Principal principal) {
        String email = principal.getName();
        Usuario usuario = usuarioDao.buscarPorEmail(email);
        model.addAttribute("usuario", usuario);
        return "Agregar/AgregarCompania";
    }

    @GetMapping("/oficial/form-agregar-cuartel")
    public String vistaAgregarCuartel(Model model, Principal principal) {
        String email = principal.getName();
        Usuario usuario = usuarioDao.buscarPorEmail(email);
        model.addAttribute("usuario", usuario);
        return "Agregar/AgregarCuartel";
    }

    @GetMapping("/oficial/form-agregar-servicio")
    public String vistaAgregarServicio(Model model, Principal principal) {
        String email = principal.getName();
        Usuario usuario = usuarioDao.buscarPorEmail(email);
        model.addAttribute("usuario", usuario);

        return "Agregar/AgregarServicioOficial";
    }








    // -------------------------------------------------------------------------------------------------

    // - - - - ELIMINAR - - - -




    @GetMapping("/oficial/panel-eliminacion")
    public String vistaPanelEliminacion(Model model, Principal principal) {
        String email = principal.getName();
        Usuario usuario = usuarioDao.buscarPorEmail(email);
        model.addAttribute("usuario", usuario);

        return "Eliminar/EliminarEntidades";
    }

    // 2. Endpoints para PROCESAR la eliminación (POST)

    @PostMapping("/oficial/eliminar-usuario")
    public String eliminarUsuario(@RequestParam int idUsuario) {
        boolean exito = oficialDao.eliminarUsuario(idUsuario);
        return "redirect:/oficial/panel-eliminacion?" + (exito ? "exito" : "error");
    }

    @PostMapping("/oficial/eliminar-cuerpo")
    public String eliminarCuerpo(@RequestParam int idCuerpo) {
        boolean exito = oficialDao.eliminarCuerpo(idCuerpo);
        return "redirect:/oficial/panel-eliminacion?" + (exito ? "exito" : "error");
    }

    @PostMapping("/oficial/eliminar-compania")
    public String eliminarCompania(@RequestParam int idCompania) {
        boolean exito = oficialDao.eliminarCompania(idCompania);
        return "redirect:/oficial/panel-eliminacion?" + (exito ? "exito" : "error");
    }

    @PostMapping("/oficial/eliminar-cuartel")
    public String eliminarCuartel(@RequestParam int idCuartel) {
        boolean exito = oficialDao.eliminarCuartel(idCuartel);
        return "redirect:/oficial/panel-eliminacion?" + (exito ? "exito" : "error");
    }

    @PostMapping("/oficial/eliminar-servicio")
    public String eliminarServicio(@RequestParam int idServicio) {
        boolean exito = oficialDao.eliminarServicio(idServicio);
        return "redirect:/oficial/panel-eliminacion?" + (exito ? "exito" : "error");
    }

    // -------------------------------------------------------------------------------------------------
    // - - - - CONSULTAR - - - -
    @GetMapping("/oficial/consultar-usuario")
    public String vistaConsultarUsuario(
            @RequestParam(name = "idBusqueda", required = false) Integer idBusqueda, // El ID a buscar (opcional)
            Model model,
            Principal principal) {

        // 1. Datos del Oficial Logueado (Para que la Navbar funcione)
        String email = principal.getName();
        Usuario oficialLogueado = usuarioDao.buscarPorEmail(email);
        model.addAttribute("usuario", oficialLogueado);

        // 2. Lógica de Búsqueda (Solo si escribieron un ID)
        if (idBusqueda != null) {
            Usuario usuarioEncontrado = usuarioDao.buscarPorId(idBusqueda);
            if (usuarioEncontrado != null) {
                model.addAttribute("resultado", usuarioEncontrado);
            } else {
                model.addAttribute("error", "No se encontró ningún usuario con el ID: " + idBusqueda);
            }
        }

        // 3. Retorna tu archivo en la carpeta correcta
        return "Consultar/ConsultarUsuario";
    }

    // 1. CONSULTAR CUERPO
    @GetMapping("/oficial/consultar-cuerpo")
    public String vistaConsultarCuerpo(@RequestParam(required = false) Integer idBusqueda, Model model, Principal principal) {
        Usuario usuario = usuarioDao.buscarPorEmail(principal.getName());
        model.addAttribute("usuario", usuario);

        if (idBusqueda != null) {
            Cuerpo resultado = oficialDao.buscarCuerpoPorId(idBusqueda);
            if (resultado != null) model.addAttribute("resultado", resultado);
            else model.addAttribute("error", "No se encontró Cuerpo con ID: " + idBusqueda);
        }
        return "Consultar/ConsultarCuerpo";
    }

    // 2. CONSULTAR COMPAÑÍA
    @GetMapping("/oficial/consultar-compania")
    public String vistaConsultarCompania(@RequestParam(required = false) Integer idBusqueda, Model model, Principal principal) {
        Usuario usuario = usuarioDao.buscarPorEmail(principal.getName());
        model.addAttribute("usuario", usuario);

        if (idBusqueda != null) {
            Compania resultado = oficialDao.buscarCompaniaPorId(idBusqueda);
            if (resultado != null) model.addAttribute("resultado", resultado);
            else model.addAttribute("error", "No se encontró Compañía con ID: " + idBusqueda);
        }
        return "Consultar/ConsultarCompania";
    }

    // 3. CONSULTAR CUARTEL
    @GetMapping("/oficial/consultar-cuartel")
    public String vistaConsultarCuartel(@RequestParam(required = false) Integer idBusqueda, Model model, Principal principal) {
        Usuario usuario = usuarioDao.buscarPorEmail(principal.getName());
        model.addAttribute("usuario", usuario);

        if (idBusqueda != null) {
            Cuartel resultado = oficialDao.buscarCuartelPorId(idBusqueda);
            if (resultado != null) model.addAttribute("resultado", resultado);
            else model.addAttribute("error", "No se encontró Cuartel con ID: " + idBusqueda);
        }
        return "Consultar/ConsultarCuartel";
    }

    // 4. CONSULTAR SERVICIO
    @GetMapping("/oficial/consultar-servicio")
    public String vistaConsultarServicio(@RequestParam(required = false) Integer idBusqueda, Model model, Principal principal) {
        Usuario usuario = usuarioDao.buscarPorEmail(principal.getName());
        model.addAttribute("usuario", usuario);

        if (idBusqueda != null) {
            Servicio resultado = oficialDao.buscarServicioPorId(idBusqueda);
            if (resultado != null) model.addAttribute("resultado", resultado);
            else model.addAttribute("error", "No se encontró Servicio con ID: " + idBusqueda);
        }
        model.addAttribute("urlAccion", "/oficial/consultar-servicio");
        return "Consultar/ConsultarServicios";
    }



    // -------------------------------------------------------------------------------------------------
    // - - - - CREAR - - - -

    // 1. PROCESAR CREAR CUERPO
    @PostMapping("/oficial/crear-cuerpo")
    public String procesarCrearCuerpo(@RequestParam String denominacion_cuerpo) {
        // Spring llena el objeto 'cuerpo' automáticamente con los datos del form
        boolean exito = oficialDao.CrearCuerpo(denominacion_cuerpo);
        return "redirect:/oficial/form-agregar-cuerpo?" + (exito ? "exito" : "error");
    }

    // 2. PROCESAR CREAR COMPAÑÍA
    @PostMapping("/oficial/crear-compania")
    public String procesarCrearCompania(@RequestParam String denominacion_compania) {
        boolean exito = oficialDao.CrearCompania(denominacion_compania);
        return "redirect:/oficial/form-agregar-compania?" + (exito ? "exito" : "error");
    }

    // 3. PROCESAR CREAR CUARTEL
    @PostMapping("/oficial/crear-cuartel")
    public String procesarCrearCuartel(@RequestParam String nombre_cuartel,@RequestParam String ubicacion) {
        boolean exito = oficialDao.CrearCuartel(nombre_cuartel,ubicacion);
        return "redirect:/oficial/form-agregar-cuartel?" + (exito ? "exito" : "error");
    }

    // 4. PROCESAR CREAR SERVICIO
    @PostMapping("/oficial/crear-servicio")
    public String procesarCrearServicio(@RequestParam String Nombre_servicio,  @RequestParam String Descripcion) { // Ojo: revisa si tu clase es Servicio o Servicios
        boolean exito = oficialDao.crearServicio(Nombre_servicio, Descripcion);
        return "redirect:/oficial/form-agregar-servicio?" + (exito ? "exito" : "error");
    }

    // 5. PROCESAR CREAR USUARIO (Este es especial por el DTO/Parametros)
    // Como este es más complejo, lo dejamos con @RequestParam para no fallar
    @PostMapping("/oficial/crear-usuario")
    public String procesarCrearUsuario(
            @RequestParam String nombre, @RequestParam String apellido,
            @RequestParam String email, @RequestParam String password,
            @RequestParam String rol, @RequestParam int idCuerpo,
            @RequestParam int idCompania, @RequestParam int idCuartel) {

        boolean exito = oficialDao.crearNuevoUsuario(nombre, apellido, email, password, rol, idCuerpo, idCompania, idCuartel);
        return "redirect:/oficial/form-agregar-usuario?" + (exito ? "exito" : "error");
    }




    // -------------------------------------------------------------------------------------------------
    // - - - - ASIGNAR (NAVEGACIÓN GET) - - - -
    // Importante: Siempre enviamos el 'usuario' para que la Navbar no falle.
    @GetMapping("/oficial/form-asignar-cuartel")
    public String vistaAsignarCuartel(Model model, Principal principal) {
        Usuario usuario = usuarioDao.buscarPorEmail(principal.getName());
        model.addAttribute("usuario", usuario);
        return "Asignar/AsignarCuartelUser";
    }

    @GetMapping("/oficial/form-asignar-compania")
    public String vistaAsignarCompania(Model model, Principal principal) {
        Usuario usuario = usuarioDao.buscarPorEmail(principal.getName());
        model.addAttribute("usuario", usuario);
        return "Asignar/AsignarCompaniaUser";
    }

    @GetMapping("/oficial/form-asignar-cuerpo")
    public String vistaAsignarCuerpo(Model model, Principal principal) {
        Usuario usuario = usuarioDao.buscarPorEmail(principal.getName());
        model.addAttribute("usuario", usuario);
        return "Asignar/AsignarCuerpoUser";
    }

    @GetMapping("/oficial/form-asignar-servicio")
    public String vistaAsignarServicio(Model model, Principal principal) {
        Usuario usuario = usuarioDao.buscarPorEmail(principal.getName());
        model.addAttribute("usuario", usuario);
        return "Asignar/AsignarServicioUserOficial";
    }

    // -------------------------------------------------------------------------------------------------
    // - - - - ASIGNAR (LÓGICA POST) - - - -

    // 1. ASIGNAR CUARTEL (Update)
    @PostMapping("/oficial/asignar-cuartel")
    public String procesarAsignarCuartel(@RequestParam int idUsuario, @RequestParam int idCuartel) {
        boolean exito = oficialDao.ReasignarUsuarioCuartel(idUsuario, idCuartel);
        return "redirect:/oficial/form-asignar-cuartel?" + (exito ? "exito" : "error");
    }

    // 2. ASIGNAR COMPAÑÍA (Update)
    @PostMapping("/oficial/asignar-compania")
    public String procesarAsignarCompania(@RequestParam int idUsuario, @RequestParam int idCompania) {
        boolean exito = oficialDao.ReasignarUsuarioCompania(idUsuario, idCompania);
        return "redirect:/oficial/form-asignar-compania?" + (exito ? "exito" : "error");
    }

    // 3. ASIGNAR CUERPO (Update)
    @PostMapping("/oficial/asignar-cuerpo")
    public String procesarAsignarCuerpo(@RequestParam int idUsuario, @RequestParam int idCuerpo) {
        boolean exito = oficialDao.ReasignarUsuarioCuerpo(idUsuario, idCuerpo);
        return "redirect:/oficial/form-asignar-cuerpo?" + (exito ? "exito" : "error");
    }

    // 4. ASIGNAR SERVICIO (Insert)
    @PostMapping("/oficial/asignar-servicio")
    public String procesarAsignarServicio(@RequestParam int idUsuario, @RequestParam int idServicio) {
        boolean exito = oficialDao.asignarServicioASoldado(idUsuario, idServicio);
        return "redirect:/oficial/form-asignar-servicio?" + (exito ? "exito" : "error");
    }



    @PostMapping("/oficial/marcar-realizado")
    public String marcarRealizado(@RequestParam int idUsuario, @RequestParam int idServicio) {
        soldadoDao.marcarComoRealizado(idUsuario, idServicio);
        return "redirect:/oficial/dashboard";
    }

}
