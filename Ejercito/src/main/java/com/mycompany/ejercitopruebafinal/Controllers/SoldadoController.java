package com.mycompany.ejercitopruebafinal.Controllers;


import com.mycompany.ejercitopruebafinal.DAO.SoldadoDAO;
import com.mycompany.ejercitopruebafinal.Entidades.Compania;
import com.mycompany.ejercitopruebafinal.Entidades.Cuartel;
import com.mycompany.ejercitopruebafinal.Entidades.Cuerpo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import com.mycompany.ejercitopruebafinal.DAO.UsuarioDAO;
import com.mycompany.ejercitopruebafinal.Entidades.Usuario;
import java.security.Principal;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class SoldadoController {


    // ... (Asegúrate de tener inyectado o instanciado el UsuarioDao) ...
    private UsuarioDAO usuarioDao = new UsuarioDAO();
    private SoldadoDAO soldadoDao = new SoldadoDAO();

    // ==========================================
    // NAVEGACIÓN: CONSULTAS DEL SOLDADO
    // ==========================================

    // 1. VER MI CUERPO
    @GetMapping("/soldado/consultar-cuerpo")
    public String verMiCuerpo(Model model, Principal principal) {
        Usuario usuario = usuarioDao.buscarPorEmail(principal.getName());

        // Enviamos específicamente el objeto CUERPO
        Cuerpo cuerpo=new Cuerpo();
        cuerpo=usuarioDao.consultarCuerpoDeUsuario(usuario.getCodigo());

        //cuerpo=soldadoDao.consultarCuartelDeUsuario(usuario.getCodigo());
        model.addAttribute("cuerpo", cuerpo);
        model.addAttribute("usuario", usuario);

        return "Consultar/ConsultarCuerpoSoldado";
    }

    // 2. VER MI COMPAÑÍA
    @GetMapping("/soldado/consultar-compania")
    public String verMiCompania(Model model, Principal principal) {
        String email = principal.getName();
        Usuario usuario = usuarioDao.buscarPorEmail(principal.getName());
        Compania compania =new Compania();
        compania=usuarioDao.consultarCompaniaDeUsuario(usuario.getCodigo());

        // Enviamos específicamente el objeto COMPAÑÍA
        model.addAttribute("compania", compania);
        model.addAttribute("usuario", usuario);

        return "Consultar/ConsultarCompaniaSoldado";
    }

    // 3. VER MI CUARTEL
    @GetMapping("/soldado/consultar-cuartel")
    public String verMiCuartel(Model model, Principal principal) {
        String email = principal.getName();
        Usuario usuario = usuarioDao.buscarPorEmail(email);

        Cuartel cuartel=new Cuartel();

        cuartel=usuarioDao.consultarCuartelDeUsuario(usuario.getCodigo());
        model.addAttribute("cuartel", cuartel);
        model.addAttribute("usuario", usuario);
        return "Consultar/ConsultarCuartelSoldado";
    }


    @PostMapping("/soldado/marcar-realizado")
    public String marcarRealizado(@RequestParam int idUsuario, @RequestParam int idServicio) {

        // Llamamos al DAO para actualizar la base de datos
        soldadoDao.marcarComoRealizado(idUsuario, idServicio);

        // Redirigimos al dashboard para que la página se recargue y se vea el cambio
        return "redirect:/soldado/dashboard";
    }


}
