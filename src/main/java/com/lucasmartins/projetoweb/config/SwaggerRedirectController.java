package com.lucasmartins.projetoweb.config;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SwaggerRedirectController {

    @GetMapping("/swagger-ui/index.html")
    public String redirectToSwaggerUi() {
        return "redirect:/swagger-ui.html";
    }

    @GetMapping("/swagger-ui")
    public String redirectToSwaggerUiRoot() {
        return "redirect:/swagger-ui.html";
    }
}
