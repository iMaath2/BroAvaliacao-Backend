package com.LFSoftware.BroAvaliacao.Servicos;

import com.LFSoftware.BroAvaliacao.Controladores.DTO.request.ResenhaDTO;
import com.LFSoftware.BroAvaliacao.Controladores.DTO.response.ResenhaResponse;
import com.LFSoftware.BroAvaliacao.Entidade.Item;
import com.LFSoftware.BroAvaliacao.Entidade.Resenha;
import com.LFSoftware.BroAvaliacao.Entidade.Restaurante;
import com.LFSoftware.BroAvaliacao.Entidade.Usuario;
import com.LFSoftware.BroAvaliacao.Excecoes.EntidadeNaoEncontradaException;
import com.LFSoftware.BroAvaliacao.Repositorio.ItemRepository;
import com.LFSoftware.BroAvaliacao.Repositorio.ResenhaRepository;
import com.LFSoftware.BroAvaliacao.Repositorio.RestauranteRepository;
import com.LFSoftware.BroAvaliacao.Repositorio.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class ResenhaService {

    @Autowired
    private ResenhaRepository resenhaRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private RestauranteRepository restauranteRepository;

    @Autowired
    private ItemRepository itemRepository;

    @Transactional
    public ResenhaResponse criarParaRestaurante(Long restauID, Long usuarioID, ResenhaDTO dto) {
        Usuario autor = usuarioRepository.findById(usuarioID)
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Usuário com ID " + usuarioID + " não encontrado."));

        Restaurante restaurante = restauranteRepository.findById(restauID)
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Restaurante com ID " + restauID + " não encontrado."));

        Resenha novaResenha = new Resenha();
        novaResenha.setTitulo(dto.titulo());
        novaResenha.setConteudo(dto.conteudo());
        novaResenha.setAutor(autor);
        novaResenha.setRestaurante(restaurante);
        novaResenha.setCriacao(LocalDateTime.now());

        Resenha resenhaSalva = resenhaRepository.save(novaResenha);

        return convertToResponse(resenhaSalva);

    }
    @Transactional
    public ResenhaResponse criarParaItem(Long itemID, Long usuarioID, ResenhaDTO dto) {
        Usuario autor = usuarioRepository.findById(usuarioID)
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Usuário com ID " + usuarioID + " não encontrado."));

        Item item = itemRepository.findById(itemID)
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Item com ID " + itemID + " não encontrado."));

        Resenha novaResenha = new Resenha();
        novaResenha.setTitulo(dto.titulo());
        novaResenha.setConteudo(dto.conteudo());
        novaResenha.setAutor(autor);
        novaResenha.setItem(item); // Associa ao item
        novaResenha.setCriacao(LocalDateTime.now());

        Resenha resenhaSalva = resenhaRepository.save(novaResenha);

        return convertToResponse(resenhaSalva);
    }

    @Transactional(readOnly = true)
    public Page<ResenhaResponse> listarPorItem(Long itemID, Pageable pageable) {
        if (!itemRepository.existsById(itemID)) {
            throw new EntidadeNaoEncontradaException("Item com ID " + itemID + " não encontrado.");
        }

        Page<Resenha> paginaDeResenhas = resenhaRepository.findAllByItemId(itemID, pageable);

        return paginaDeResenhas.map(this::convertToResponse);
    }


    @Transactional(readOnly = true)
    public Page<ResenhaResponse> listarPorRestaurante(Long restauID, Pageable pageable) {
        if (!restauranteRepository.existsById(restauID)) {
            throw new EntidadeNaoEncontradaException("Restaurante com ID " + restauID + " não encontrado.");
        }

        Page<Resenha> paginaDeResenhas = resenhaRepository.findAllByRestauranteId(restauID, pageable);

        return paginaDeResenhas.map(this::convertToResponse);
    }

    private ResenhaResponse convertToResponse(Resenha resenha) {
        String nomeDoAlvo;
        boolean isRestaurante = false;

        if (resenha.getRestaurante() != null) {
            nomeDoAlvo = resenha.getRestaurante().getNome();
            isRestaurante = true;
        } else if (resenha.getItem() != null) {
            nomeDoAlvo = resenha.getItem().getNome();
            isRestaurante = false;
        } else {
            nomeDoAlvo = "N/A";
        }

        return new ResenhaResponse(
                resenha.getId(),
                resenha.getTitulo(),
                resenha.getConteudo(),
                resenha.getAutor().getUsuario(),
                nomeDoAlvo,
                resenha.getCriacao().toString(),
                isRestaurante
        );
    }
}