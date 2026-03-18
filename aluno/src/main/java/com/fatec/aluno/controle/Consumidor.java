package com.fatec.aluno.controle;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.bind.annotation.PathVariable;
import com.fatec.aluno.dto.Resposta;

@RestController
public class Consumidor {
    
    @GetMapping("/alunosomador/{numero1}/{numero2}")
    public Resposta consumir(@PathVariable double numero1, @PathVariable double numero2){

        RestTemplate requisicao = new RestTemplate();

        ResponseEntity<Resposta> resposta = requisicao.getForEntity("http://localhost:8080/somar/"+numero1+"/"+numero2, Resposta.class);

        return resposta.getBody();
    }
}
