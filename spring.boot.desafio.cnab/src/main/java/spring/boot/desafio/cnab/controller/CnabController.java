package spring.boot.desafio.cnab.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import spring.boot.desafio.cnab.model.Transacao;
import spring.boot.desafio.cnab.service.CnabService;

@RestController
public class CnabController {

    private final CnabService cnabService;

    public CnabController(CnabService cnabService) {
        this.cnabService = cnabService;
    }

    @PostMapping("/upload-cnab")
    public String uploadCnab(@RequestParam("file") MultipartFile file) {
        cnabService.arquivoProcessar(file);
        return "Arquivo CNAB processado com sucesso!";
    }

    @GetMapping("/cnab")
    public List<Transacao> getCnab() {
        return cnabService.getCnab();
    }
}
