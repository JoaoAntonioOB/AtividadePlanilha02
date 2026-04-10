package org.example.service;

import org.example.model.ComparacaoPlanilha;
import org.example.model.HistoricoComparacaoPlanilhas;
import org.example.model.Planilha;
import org.example.model.ScoreComparacao;
import org.example.repository.ComparacaoPlanilhaRepository;
import org.example.repository.HistoricoComparacaoPlanilhaRepository;
import org.example.repository.PlanilhaRepository;
import org.example.repository.ScoreComparacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ComparacaoPlanilhaService {

    @Autowired
    private ComparacaoPlanilhaRepository comparacaoPlanilhaRepository;

    @Autowired
    private HistoricoComparacaoPlanilhaRepository historicoRepository;

    @Autowired
    private PlanilhaRepository planilhaRepository;

    public ComparacaoPlanilha save(ComparacaoPlanilha comparacao){

        String idInicial = comparacao.getPlanilhaInicial().getId();
        String idComparacao = comparacao.getPlanilhaComparacao().getId();

        Planilha planilhaInicialCompleta = planilhaRepository.findById(idInicial).orElse(null);
        Planilha planilhaComparacaoCompleta = planilhaRepository.findById(idComparacao).orElse(null);

        comparacao.setPlanilhaInicial(planilhaInicialCompleta);
        comparacao.setPlanilhaComparacao(planilhaComparacaoCompleta);

        int scoreValor = calcularScore(planilhaInicialCompleta, planilhaComparacaoCompleta);

        var score = new org.example.model.ScoreComparacao();
        score.setDescricao("Score automático");
        score.setScore(scoreValor);

        comparacao.setScoreComparacao(score);

        comparacao.setData(LocalDateTime.now().toString());

        ComparacaoPlanilha salva = comparacaoPlanilhaRepository.save(comparacao);

        HistoricoComparacaoPlanilhas historico = new HistoricoComparacaoPlanilhas();
        historico.setComparacaoPlanilha(salva);
        historico.setData(LocalDateTime.now().toString());

        historicoRepository.save(historico);

        return salva;
    }

    public List<ComparacaoPlanilha> findAll(){
        return comparacaoPlanilhaRepository.findAll();
    }

    private int calcularScore(Planilha p1, Planilha p2){
        int score = 0;

        if(p1.getQtdLinhas() == p2.getQtdLinhas()) score += 50;
        if(p1.getQtdColunas() == p2.getQtdColunas()) score += 50;

        return score;
    }
}