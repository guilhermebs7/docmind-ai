package br.com.contratos.repository;

import br.com.contratos.entity.Organizacao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrganizacaoRepository  extends JpaRepository<Organizacao, Long> {
}
