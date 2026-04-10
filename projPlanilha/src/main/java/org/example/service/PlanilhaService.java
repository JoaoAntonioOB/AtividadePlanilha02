package org.example.service;

import org.example.model.Planilha;
import org.example.model.Usuario;
import org.example.repository.PlanilhaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class PlanilhaService {

    @Autowired
    private PlanilhaRepository planilhaRepository;

    private final String URL_USUARIO = "http://localhost:8081/usuario/";

    private RestTemplate restTemplate = new RestTemplate();

    public Planilha save(Planilha planilha){

        // 🔥 1. PEGAR ID DO USUÁRIO
        String idUsuario = planilha.getUsuarioCadastro().getId();

        // 🔥 2. BUSCAR USUÁRIO COMPLETO NO OUTRO MICRO
        Usuario usuarioCompleto = restTemplate.getForObject(
                URL_USUARIO + idUsuario,
                Usuario.class
        );

        // 🔥 3. SETAR USUÁRIO COMPLETO
        planilha.setUsuarioCadastro(usuarioCompleto);

        // 🔥 4. SALVAR PLANILHA
        return planilhaRepository.save(planilha);
    }

    public List<Planilha> findAll(){
        return planilhaRepository.findAll();
    }
}
