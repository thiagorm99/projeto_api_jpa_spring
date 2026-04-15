package com.example.projeto;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.projeto.service.MensagemService;


@RestController
@RequestMapping("/api")
public class HelloController {

    private final MensagemService mensagemService;

    public HelloController(MensagemService mensagemService){
        this.mensagemService = mensagemService;

    }
    
    @GetMapping("/mensagem")
    public String get(){
        return mensagemService.obterMensagem();
    }
}
