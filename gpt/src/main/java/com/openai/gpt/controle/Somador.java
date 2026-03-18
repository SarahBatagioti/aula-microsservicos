package com.openai.gpt.controle;

import org.springframework.web.bind.annotation.RestController;

import com.openai.gpt.dto.Resposta;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
public class Somador {

    @GetMapping("/somar/{numero1}/{numero2}")
    public Resposta somar(@PathVariable double numero1, @PathVariable double numero2){
        double resultado = numero1 + numero2;
        
        Resposta resposta = new Resposta();
        resposta.setResultado(resultado);

        return resposta;
    }

}
