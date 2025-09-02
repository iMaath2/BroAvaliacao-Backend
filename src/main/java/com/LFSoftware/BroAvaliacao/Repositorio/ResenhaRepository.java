package com.LFSoftware.BroAvaliacao.Repositorio;

import com.LFSoftware.BroAvaliacao.Entidade.Resenha;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ResenhaRepository extends JpaRepository<Resenha, Long> {

    Page<Resenha> findAllByRestauranteId(Long restauranteId, Pageable pageable);
    Page<Resenha> findAllByItemId(Long itemId, Pageable pageable);
    Page<Resenha> findAllByAutorId(Long autorId, Pageable pageable);
}