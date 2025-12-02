package com.mycompany.ejercitopruebafinal.Controllers;
import com.mycompany.ejercitopruebafinal.DAO.SuboficialDAO;
import com.mycompany.ejercitopruebafinal.DAO.OficialDAO;
import com.mycompany.ejercitopruebafinal.DAO.SoldadoDAO;
import com.mycompany.ejercitopruebafinal.DAO.UsuarioDAO;
import com.mycompany.ejercitopruebafinal.DAO.UsuarioDAO;
import com.mycompany.ejercitopruebafinal.Entidades.Servicio;
import com.mycompany.ejercitopruebafinal.Entidades.Usuario;
import java.security.Principal; // Para saber quién está logueado
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model; // La "caja" de datos
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MenuController {

    // Instanciamos los DAOs (idealmente inyectados, pero así funciona por ahora)
    private final UsuarioDAO usuarioDao = new UsuarioDAO();
    private final SoldadoDAO soldadoDao = new SoldadoDAO();

    @GetMapping("/soldado/dashboard")
    public String menuSoldado(Model model, Principal principal) {
        // 1. ¿Quién es el usuario logueado? (Spring nos da el email en 'principal')
        String email = principal.getName();

        // 2. Buscamos sus datos completos en la BD
        Usuario usuario = usuarioDao.buscarPorEmail(email);

        // 3. Buscamos sus servicios asignados
        List<Servicio> servicios = soldadoDao.getServiciosAsignados(usuario.getCodigo());

        // 4. Metemos todo en la "caja" (Model) para que el HTML lo use
        model.addAttribute("usuario", usuario);
        model.addAttribute("servicios", servicios);

        return "menuSoldado"; // Retorna menuSoldado.html
    }

    @GetMapping("/oficial/dashboard")
    public String menuOficial(Model model, Principal principal) {
        String email = principal.getName();
        Usuario usuario = usuarioDao.buscarPorEmail(email);

        // El oficial también puede tener servicios asignados (auditoría propia)
        List<Servicio> servicios = soldadoDao.getServiciosAsignados(usuario.getCodigo());

        model.addAttribute("usuario", usuario);
        model.addAttribute("servicios", servicios);
        return "menuOficial";
    }

    @GetMapping("/suboficial/dashboard")
    public String menuSuboficial(Model model, Principal principal) {
        String email = principal.getName();
        Usuario usuario = usuarioDao.buscarPorEmail(email);
        List<Servicio> servicios = soldadoDao.getServiciosAsignados(usuario.getCodigo());

        model.addAttribute("usuario", usuario);
        model.addAttribute("servicios", servicios);
        return "menuSuboficial";
    }
}
