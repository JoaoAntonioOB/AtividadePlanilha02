package org.example.service;

import org.example.model.ImportUser;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class ImportUserService {

    private final RestTemplate restTemplate = new RestTemplate();
    private final String URL_USUARIO = "http://localhost:8081/usuario";
    private final String URL_PLANILHA = "http://localhost:8084/planilha";

    public Object processarImportacao(ImportUser user) {
        Map<String, Object> endereco = new HashMap<>();
        endereco.put("logradouro", user.logradouro);
        endereco.put("numero", user.numero);
        endereco.put("cep", user.cep);
        endereco.put("bairro", user.bairro);
        endereco.put("cidade", user.cidade);

        Map<String, Object> usuario = new HashMap<>();
        usuario.put("nome", user.nome);
        usuario.put("telefone", user.telefone);
        usuario.put("endereco", endereco);

        Map<String, Object> usuarioSalvo = restTemplate.postForObject(URL_USUARIO, usuario, Map.class);
        String idUsuario = (String) usuarioSalvo.get("id");

        Map<String, Object> planilha = new HashMap<>();
        planilha.put("nomePlanilha", "Importação Automática - " + user.nome);
        planilha.put("tamanhoArquivo", 10.5);
        planilha.put("qtdLinhas", 100);
        planilha.put("qtdColunas", 10);
        planilha.put("status", true);

        Map<String, String> usuarioRef = new HashMap<>();
        usuarioRef.put("id", idUsuario);
        planilha.put("usuarioCadastro", usuarioRef);

        return restTemplate.postForObject(URL_PLANILHA, planilha, Map.class);
    }
}