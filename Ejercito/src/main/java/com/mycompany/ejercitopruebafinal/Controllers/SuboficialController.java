package com.mycompany.ejercitopruebafinal.Controllers;


import com.mycompany.ejercitopruebafinal.DAO.OficialDAO;
import com.mycompany.ejercitopruebafinal.DAO.SoldadoDAO;
import com.mycompany.ejercitopruebafinal.DAO.SuboficialDAO;
import com.mycompany.ejercitopruebafinal.DAO.UsuarioDAO;
import com.mycompany.ejercitopruebafinal.Entidades.Servicio;
import com.mycompany.ejercitopruebafinal.Entidades.Usuario;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.security.Principal;
import java.util.List;

@Controller
public class SuboficialController {
    private UsuarioDAO usuarioDao = new UsuarioDAO();
    private SoldadoDAO soldadoDao = new SoldadoDAO();
    private SuboficialDAO suboficialDao = new SuboficialDAO();
    private OficialDAO oficialDao = new OficialDAO();

    @GetMapping("/suboficial/form-crear-servicio")
    public String vistaCrearServicio(Model model, Principal principal) {

        String email = principal.getName();
        Usuario usuario = usuarioDao.buscarPorEmail(email);
        model.addAttribute("usuario", usuario);

        return "Agregar/AgregarServicioSuboficial";
    }

    @GetMapping("/suboficial/form-asignar-servicio")
    public String vistaAsignarServicio(Model model, Principal principal) {
        String email = principal.getName();
        Usuario usuario = usuarioDao.buscarPorEmail(email);
        model.addAttribute("usuario", usuario);
        return "Asignar/AsignarServicioUserSuboficial";
    }

    @GetMapping("/suboficial/panel-eliminacion")
    public String vistaPanelEliminacion(Model model, Principal principal) {
        String email = principal.getName();
        Usuario usuario = usuarioDao.buscarPorEmail(email);
        model.addAttribute("usuario", usuario);

        return "Eliminar/EliminarEntidadesSuboficial";
    }

    @PostMapping("/suboficial/eliminar-servicio")
    public String eliminarServicio(@RequestParam int idServicio) {
        // Reutilizamos el DAO del Oficial porque la lógica SQL es la misma
        OficialDAO oficialDao = new OficialDAO();
        boolean exito = oficialDao.eliminarServicio(idServicio);

        return "redirect:/suboficial/panel-eliminacion?" + (exito ? "exito" : "error");
    }

    @PostMapping("/suboficial/eliminar-usuario")
    public String eliminarUsuario(@RequestParam int idUsuario) {

        // 1. SEGURIDAD: Verificamos a quién quiere borrar
        Usuario objetivo = usuarioDao.buscarPorId(idUsuario);

        if (objetivo == null) {
            return "redirect:/suboficial/panel-eliminacion?error";
        }

        // Si intenta borrar a un OFICIAL -> Error
        if (objetivo.getTipoUser().equalsIgnoreCase("OFICIAL")) {
            // Podrías crear un mensaje específico, pero por ahora usamos el error genérico
            System.out.println("Intento de eliminar Oficial bloqueado.");
            return "redirect:/suboficial/panel-eliminacion?error";
        }

        // 2. SI ES VÁLIDO: Usamos el DAO del Oficial (reutilizamos su SQL de borrar)
        OficialDAO oficialDao = new OficialDAO();
        boolean exito = oficialDao.eliminarUsuario(idUsuario);

        return "redirect:/suboficial/panel-eliminacion?" + (exito ? "exito" : "error");
    }

    @PostMapping("/suboficial/marcar-realizado")
    public String marcarRealizado(@RequestParam int idUsuario, @RequestParam int idServicio) {
        soldadoDao.marcarComoRealizado(idUsuario, idServicio);
        return "redirect:/suboficial/dashboard";
    }





    @PostMapping("/suboficial/asignar-servicio")
    public String procesarAsignarServicio(@RequestParam int idUsuario, @RequestParam int idServicio) {

        // Llamamos al método inteligente del DAO
        String resultado = suboficialDao.asignarServicioRestringido(idUsuario, idServicio);

        if (resultado.equals("OK")) {
            return "redirect:/suboficial/form-asignar-servicio?exito";
        } else if (resultado.equals("ERROR_RANGO")) {
            // Redirigimos con un error específico de rango
            return "redirect:/suboficial/form-asignar-servicio?errorRango";
        } else {
            // Error genérico (usuario no existe o error BD)
            return "redirect:/suboficial/form-asignar-servicio?error";
        }
    }


    @GetMapping("/suboficial/consultar-tropa")
    public String vistaConsultarTropa(Model model, Principal principal) {

        // 1. DATOS DEL USUARIO LOGUEADO (Para que la Navbar no falle)
        String email = principal.getName();
        Usuario usuario = usuarioDao.buscarPorEmail(email);
        model.addAttribute("usuario", usuario);

        // 2. LISTA DE SOLDADOS (Para la tabla)
        List<Usuario> tropa = suboficialDao.obtenerListaSoldados();
        model.addAttribute("tropa", tropa);

        // 3. VISTA
        // Asegúrate que la carpeta sea correcta: 'ConsultarHTML' o 'Consultar'
        return "ListarSoldado";
    }



    @GetMapping("/suboficial/auditoria-servicios")
    public String vistaAuditoria(
            @RequestParam(required = false) Integer idBusqueda,
            Model model,
            Principal principal) {

        // 1. NAVBAR: Datos del Suboficial logueado
        String email = principal.getName();
        Usuario usuario = usuarioDao.buscarPorEmail(email);
        model.addAttribute("usuario", usuario);

        // 2. LÓGICA DE BÚSQUEDA (Solo si escribió un ID)
        if (idBusqueda != null) {
            // A) Buscamos quién es el dueño de ese ID
            Usuario objetivo = usuarioDao.buscarPorId(idBusqueda);

            if (objetivo == null) {
                model.addAttribute("error", "No se encontró ningún usuario con el ID: " + idBusqueda);
            }
            // B) SEGURIDAD: Si es Oficial, bloqueamos
            else if ("OFICIAL".equalsIgnoreCase(objetivo.getTipoUser())) {
                model.addAttribute("error", "ACCESO DENEGADO: No tienes rango para auditar a un Oficial.");
            }
            else if ("SUBOFICIAL".equalsIgnoreCase(objetivo.getTipoUser())) {
                model.addAttribute("error", "ACCESO DENEGADO: No tienes rango para auditar a un Suboficial.");
            }
            // C) ÉXITO: Buscamos sus servicios
            else {
                List<Servicio> servicios = soldadoDao.getServiciosAsignados(idBusqueda);
                model.addAttribute("resultadoUsuario", objetivo); // Para mostrar el nombre
                model.addAttribute("listaServicios", servicios);  // Para la tabla
            }
        }

        // 3. Devolvemos la vista
        return "Consultar/ConsultarServiciosSoldado";
    }

    @GetMapping("/suboficial/form-agregar-usuario")
    public String vistaAgregarUsuario(Model model, Principal principal) {
        String email = principal.getName();
        Usuario usuario = usuarioDao.buscarPorEmail(email);
        model.addAttribute("usuario", usuario);
        return "Agregar/AgregarUsuarioSuboficial"; // Asegúrate de la ruta
    }




        // LÓGICA POST (PROCESAR FORMULARIOS)

        // 1. CREAR SERVICIO (Reciclando del OficialDAO)
        @PostMapping("/suboficial/crear-servicio")
        public String procesarCrearServicio(@RequestParam String nombreServicio, @RequestParam String descripcionServicio) {
            // Usamos el método del Oficial, ¡es el mismo SQL!
            boolean exito = oficialDao.crearServicio(nombreServicio, descripcionServicio);
            return "redirect:/suboficial/form-crear-servicio?" + (exito ? "exito" : "error");
        }

        // 2. CREAR USUARIO (Reciclando del OficialDAO)
        @PostMapping("/suboficial/crear-usuario")
        public String procesarCrearUsuario(
                @RequestParam String nombre, @RequestParam String apellido,
                @RequestParam String email, @RequestParam String password,
                @RequestParam String rol, @RequestParam int idCuerpo,
                @RequestParam int idCompania, @RequestParam int idCuartel) {

            if ("OFICIAL".equals(rol)) {
                return "redirect:/suboficial/form-agregar-usuario?errorRango";
            }

            boolean exito = oficialDao.crearNuevoUsuario(nombre, apellido, email, password, rol, idCuerpo, idCompania, idCuartel);
            return "redirect:/suboficial/form-agregar-usuario?" + (exito ? "exito" : "error");
        }


    @GetMapping("/suboficial/consultar-soldado")
    public String vistaConsultarSoldado(
            @RequestParam(required = false) Integer idBusqueda,
            Model model,
            Principal principal) {

        // 1. NAVBAR (Siempre necesario)
        String email = principal.getName();
        Usuario usuario = usuarioDao.buscarPorEmail(email);
        model.addAttribute("usuario", usuario);

        // 2. LÓGICA DE BÚSQUEDA
        if (idBusqueda != null) {
            // Usamos buscarPorId del UsuarioDAO (que ya trae Cuerpo, Cía, Cuartel con JOINs)
            Usuario objetivo = usuarioDao.buscarPorId(idBusqueda);

            if (objetivo == null) {
                model.addAttribute("error", "No se encontró ningún usuario con ese ID.");
            }
            // --- LA RESTRICCIÓN DE SEGURIDAD ---
            else if (!"SOLDADO".equalsIgnoreCase(objetivo.getTipoUser())) {
                model.addAttribute("error", "ACCESO DENEGADO: Solo puedes consultar perfiles de SOLDADOS.");
            }
            // -----------------------------------
            else {
                // Si es soldado, lo mostramos
                model.addAttribute("resultado", objetivo);
            }
        }

        return "Consultar/ConsultarSoldadoSuboficial";
    }

    @GetMapping("/suboficial/consultar-servicio")
    public String vistaConsultarServicio(
            @RequestParam(required = false) Integer idBusqueda,
            Model model,
            Principal principal) {

        // 1. Navbar
        String email = principal.getName();
        Usuario usuario = usuarioDao.buscarPorEmail(email);
        model.addAttribute("usuario", usuario);

        // 2. Búsqueda (También usa OficialDAO, es válido reciclarlo)
        if (idBusqueda != null) {
            Servicio resultado = oficialDao.buscarServicioPorId(idBusqueda);
            if (resultado != null) {
                model.addAttribute("resultado", resultado);
            } else {
                model.addAttribute("error", "No se encontró Servicio con ID: " + idBusqueda);
            }
        }

        // 3. TRUCO: El formulario apuntará aquí
        model.addAttribute("urlAccion", "/suboficial/consultar-servicio");

        return "Consultar/ConsultarServicios";
    }




}
