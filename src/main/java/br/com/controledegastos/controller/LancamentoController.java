package br.com.controledegastos.controller;

import br.com.controledegastos.entities.Lancamento;
import br.com.controledegastos.entities.enums.TipoLancamento;
import br.com.controledegastos.repository.LancamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.List;

@Controller
public class LancamentoController {

    private final LancamentoRepository repository;

    @Autowired
    public LancamentoController(LancamentoRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/")
    public String index(Model model) {
        List<Lancamento> lancamentos = repository.findAll();
        lancamentos.sort(Comparator.comparing(Lancamento::getData));
        model.addAttribute("lancamentos", lancamentos);
        model.addAttribute("novoLancamento", new Lancamento());
        model.addAttribute("tipos",  TipoLancamento.values());
        return "index";
    }


    // Método para adicionar um novo lançamento (via htmx)
    @PostMapping("/lancamentos")
    public String addLancamento(@ModelAttribute Lancamento novoLancamento, Model model) {
        repository.save(novoLancamento);

        // Após salvar, recarregamos a lista e a retornamos como um fragmento
        List<Lancamento> lancamentos = repository.findAll();
        lancamentos.sort(Comparator.comparing(Lancamento::getData).reversed());
        model.addAttribute("lancamentos", lancamentos);

        // Retorna apenas o fragmento da tabela, não a página inteira
        return "index :: lista-lancamentos";
    }

    // Método para excluir um lançamento (via htmx)
    @DeleteMapping("/lancamentos/{id}")
    public String deleteLancamento(@PathVariable Long id, Model model) {
        repository.deleteById(id);

        // Após deletar, recarregamos a lista e a retornamos como um fragmento
        List<Lancamento> lancamentos = repository.findAll();
        lancamentos.sort(Comparator.comparing(Lancamento::getData).reversed());
        model.addAttribute("lancamentos", lancamentos);

        // Retorna apenas o fragmento da tabela
        return "index :: lista-lancamentos";
    }
}

