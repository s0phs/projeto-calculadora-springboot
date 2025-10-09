package br.fiap.calculadora.service;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class CalculadoraService {

    public BigDecimal calcular(String valor1, String valor2, String operacao){
        BigDecimal v1 = toBigDecimal(valor1);
        BigDecimal v2 = toBigDecimal(valor2);

        //switch case diferentão
        return switch(operacao) {
           case "soma" -> v1.add(v2);
           case "subtracao" -> v1.subtract(v2);
           case "multiplicacao" -> v1.multiply(v2);
           case "divisao" -> {
               //compareTo, retorna um int
               //se 0, são valores iguais
               //se > 0, o primeiro valor é maior
               //se < 0, o primeiro vaor é menor
               //nesse caso, compara se v2 é igual a 0, depois verifica se o retorno do compareTo é zero
               if(v2.compareTo(BigDecimal.ZERO) == 0){
                   throw new IllegalArgumentException("Não existe divisão por zero");
               }
               yield v1.divide(v2,6, RoundingMode.HALF_UP);
           }
            default -> throw new IllegalArgumentException("Operação inválida: ");
        };
    }

    private BigDecimal toBigDecimal(String valor) {
        String aux = valor.trim().replace(",",".");

        try {
            return new BigDecimal(aux);
        }
        catch (Exception e) {
            throw new IllegalArgumentException("Você deve informar apenas números");
        }
    }
}

