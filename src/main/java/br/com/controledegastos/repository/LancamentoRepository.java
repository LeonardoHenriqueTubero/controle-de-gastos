package br.com.controledegastos.repository;

import br.com.controledegastos.entities.Lancamento;
import org.springframework.data.jpa.repository.JpaRepository;


public interface LancamentoRepository extends JpaRepository<Lancamento, Long> {
}
