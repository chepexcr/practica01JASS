
package com.practica01.controller;
import com.practica01.domain.Suculenta;
import com.practica01.service.SuculentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
@Controller
public class SuculentaController {
    @Autowired private SuculentaService suculentaService;
    @GetMapping("/suculenta/listado")
    public String listado(Model model) {
        var suculentas = suculentaService.getSuculentas();
        model.addAttribute("suculentas", suculentas);
        model.addAttribute("totalSuculentas", suculentas.size());
        return "/suculenta/listado";
    }
    @GetMapping("/suculenta/nuevo") public String nuevo(Suculenta suculenta) { return "/suculenta/modifica"; }
    @PostMapping("/suculenta/guardar") public String guardar(Suculenta suculenta) { suculentaService.save(suculenta); return "redirect:/suculenta/listado"; }
    @GetMapping("/suculenta/modificar/{idSuculenta}")
    public String modificar(Suculenta suculenta, Model model) { suculenta = suculentaService.getSuculenta(suculenta); model.addAttribute("suculenta", suculenta); return "/suculenta/modifica"; }
    @GetMapping("/suculenta/eliminar/{idSuculenta}") public String eliminar(Suculenta suculenta) { suculentaService.delete(suculenta); return "redirect:/suculenta/listado"; }
}
