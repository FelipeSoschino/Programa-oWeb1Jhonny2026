package com.senac.projeto.controller;

import com.senac.projeto.entity.Empresa;
import com.senac.projeto.service.EmpresaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/empresa")
@Tag(name = "Empresa", description = "Endpoints relacionados a empresa")
public class EmpresaController {

    private final EmpresaService empresaService;

    public EmpresaController(EmpresaService empresaService){
        this.empresaService = empresaService;
    }

    @GetMapping("/listar")
    @Operation(summary = "Listar Empresas",description = "Endpoint para listar todas as empresas")
    public List<Empresa> lista(){
        return empresaService.listarEmpresa();
    }

    @PostMapping("/criarEmpresa")
    public String criar(){
        return "Empresa Criada";
    }

}
