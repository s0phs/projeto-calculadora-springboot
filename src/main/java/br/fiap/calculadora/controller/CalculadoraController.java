package br.fiap.calculadora.controller;

import br.fiap.calculadora.service.CalculadoraService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;

@Controller
public class CalculadoraController {
    private CalculadoraService service;

    public CalculadoraController(CalculadoraService service) {

        this.service = service;
    }

    @PostMapping("/calcular")
    public String calcular(@RequestParam String valor1, @RequestParam String valor2, @RequestParam String operacao, Model model) {
    //a quantidade de parametros que precisa passar é indicada por quantos "name" diferentes tem no index
    //o  Model é para caso o retorno do metodo precise ser devolvido no html

        BigDecimal resultado = null;
        String erro = "";

        try{
            resultado = service.calcular(valor1, valor2, operacao);
        }
        catch (Exception e){
            erro = e.getMessage();
        }

        model.addAttribute("resultado", resultado);
        model.addAttribute("erro", erro);
        model.addAttribute("valor1", valor1);
        model.addAttribute("valor2", valor2);
        model.addAttribute("operacao", operacao);
        return "index";
    }

}
