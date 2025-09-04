package br.com.laura.jasperResport.controller;

import br.com.laura.jasperResport.model.Aluno;
import br.com.laura.jasperResport.service.JasperReportService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/jasper-report")
public class JasperReportController {
    private final JasperReportService jasperReportService;

    public JasperReportController(JasperReportService jasperReportService){
        this.jasperReportService = jasperReportService;

    }

    @PostMapping("/gerar-certificado")
    public void gerar(@RequestBody Aluno aluno)  throws IOException {
        this.jasperReportService.gerar(aluno);
    }

    @GetMapping("/gerar-certificado")
    public int check(){
        return HttpStatus.OK.value();
    }
}
