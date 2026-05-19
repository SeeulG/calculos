package com.upiiz.calculos.controller;


import com.upiiz.calculos.service.CalculosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CalculosController {

    @Autowired
    private CalculosService service;

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @PostMapping("/calcular")
    public String calcular(
            @RequestParam int numero,
            @RequestParam String operacion,
            Model model) {

        String resultado = switch (operacion) {
            case "primo"        -> service.esPrimo(numero);
            case "par"          -> service.esPar(numero);
            case "factorial"    -> service.factorial(numero);
            case "sumaPares"    -> service.sumaPares(numero);
            case "sumaImpares"  -> service.sumaImpares(numero);
            default             -> "Operación no reconocida";
        };

        model.addAttribute("resultado", resultado);
        model.addAttribute("numero", numero);
        model.addAttribute("operacion", operacion);
        return "index";
    }
}
