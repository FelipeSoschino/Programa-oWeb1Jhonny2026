package com.senac.projeto.service;

import com.senac.projeto.entity.Empresa;
import com.senac.projeto.repository.EmpresaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpresaService {
    private final EmpresaRepository empresaRepository;

    public EmpresaService(EmpresaRepository empresaRepository){
        this.empresaRepository = empresaRepository;
    }

    public List<Empresa> listarEmpresa(){
        return empresaRepository.findAll();
    }
}


