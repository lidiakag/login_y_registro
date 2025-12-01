package com.tunombre.loginregistro.controllers;

import com.tunombre.loginregistro.models.LoginUser;
import com.tunombre.loginregistro.models.User;
import com.tunombre.loginregistro.services.UserService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class MainController {

    @Autowired
    private UserService userService;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("newUser", new User());
        model.addAttribute("loginUser", new LoginUser());
        return "index";
    }

    @PostMapping("/procesa/registro")
    public String procesarRegistro(
            @Valid @ModelAttribute("newUser") User newUser,
            BindingResult result,
            @ModelAttribute("loginUser") LoginUser loginUser,
            Model model,
            HttpSession session
    ) {

        User usuarioRegistrado = userService.registrar(newUser, result);

        if(result.hasErrors()) {
            model.addAttribute("loginUser", new LoginUser());
            return "index";
        }

        session.setAttribute("userId", usuarioRegistrado.getId());
        return "redirect:/inicio";
    }

    @PostMapping("/procesa/login")
    public String procesarLogin(
            @Valid @ModelAttribute("loginUser") LoginUser loginUser,
            BindingResult result,
            @ModelAttribute("newUser") User newUser,
            Model model,
            HttpSession session
    ) {

        User usuarioLogueado = userService.login(loginUser, result);

        if(result.hasErrors()) {
            model.addAttribute("newUser", new User());
            return "index";
        }

        session.setAttribute("userId", usuarioLogueado.getId());
        return "redirect:/inicio";
    }

    @GetMapping("/inicio")
    public String inicio(HttpSession session) {
        if(session.getAttribute("userId") == null){
            return "redirect:/";
        }
        return "inicio";
    }
}
