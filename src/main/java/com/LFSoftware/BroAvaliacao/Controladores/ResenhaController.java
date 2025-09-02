package com.LFSoftware.BroAvaliacao.Controladores;

import com.LFSoftware.BroAvaliacao.Controladores.DTO.request.ResenhaDTO;
import com.LFSoftware.BroAvaliacao.Controladores.DTO.response.ResenhaResponse;
import com.LFSoftware.BroAvaliacao.Servicos.ResenhaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "api/v1/resenha")
public class ResenhaController {

	@Autowired
	private ResenhaService service;

	@Operation(summary = "escrever resenha sobre restaurante")
	@PostMapping(value = "/escrever/restaurante/{restauID}")
	public ResponseEntity<ResenhaResponse> escreverParaRestaurante(
			JwtAuthenticationToken token,
			@RequestBody ResenhaDTO dto,
			@PathVariable Long restauID) {

		Long usuarioID = Long.parseLong(token.getName());
		ResenhaResponse resposta = service.criarParaRestaurante(restauID, usuarioID, dto);
		return ResponseEntity.ok(resposta);
	}

	@Operation(summary = "Listar resenhas de um restaurante")
	@GetMapping(value = "/listar/restaurantes/{restauID}")
	public ResponseEntity<Page<ResenhaResponse>> listarResenhasRestaurantes(
			@RequestParam(value = "pagina", defaultValue = "0") Integer pagina,
			@RequestParam(value = "linhas", defaultValue = "10") Integer linhas,
			@RequestParam(value = "ordarPor", defaultValue = "criacao") String ordarPor,
			@RequestParam(value = "ordem", defaultValue = "DESC") String ordem,
			@PathVariable Long restauID) {

		Pageable pageable = PageRequest.of(pagina, linhas, Direction.valueOf(ordem), ordarPor);
		Page<ResenhaResponse> resposta = service.listarPorRestaurante(restauID, pageable);
		return ResponseEntity.ok(resposta);
	}

	@Operation(summary = "escrever resenha sobre Item")
	@PostMapping(value = "/escrever/item/{itemID}")
	public ResponseEntity<ResenhaResponse> escreverParaItem(
			JwtAuthenticationToken token,
			@RequestBody ResenhaDTO dto,
			@PathVariable Long itemID) {

		Long usuarioID = Long.parseLong(token.getName());
		ResenhaResponse resposta = service.criarParaItem(itemID, usuarioID, dto);
		return ResponseEntity.ok(resposta);
	}

	@Operation(summary = "Listar resenhas de um Item")
	@GetMapping(value = "/listar/item/{itemID}")
	public ResponseEntity<Page<ResenhaResponse>> listarResenhaItem(
			@RequestParam(value = "pagina", defaultValue = "0") Integer pagina,
			@RequestParam(value = "linhas", defaultValue = "10") Integer linhas,
			@RequestParam(value = "ordem", defaultValue = "DESC") String ordem,
			@RequestParam(value = "ordarPor", defaultValue = "criacao") String ordarPor,
			@PathVariable Long itemID) {

		Pageable pageable = PageRequest.of(pagina, linhas, Direction.valueOf(ordem), ordarPor);
		Page<ResenhaResponse> resposta = service.listarPorItem(itemID, pageable);
		return ResponseEntity.ok(resposta);
	}
	
	@Operation(summary = "Listar minhas resenhas", description = "Retorna lista paginada das minhas resenhas.")
	@ApiResponse(responseCode = "200", description = "operação bem sucedida")
	@ApiResponse(responseCode = "404", description = "Restaurante ou usuario não encontrados")
	@GetMapping(value = "/listar/minhas")
	public ResponseEntity<Page<ResenhaResponse>> listarMinhasResenhas(
			@RequestParam(value = "pagina", defaultValue = "0") Integer pagina,
			@RequestParam(value = "linhas", defaultValue = "10") Integer linhas,
			@RequestParam(value = "ordarPor", defaultValue = "criacao") String ordarPor,
			@RequestParam(value = "ordem", defaultValue = "ASC") String ordem,
			JwtAuthenticationToken token){
		PageRequest request = PageRequest.of(pagina, linhas, Direction.valueOf(ordem), ordarPor);

		
		return null;
	}
	
	@Operation(summary = "Listar resenhas de outro usuario", description = "Retorna lista paginada de resenhas de outro usuario.")
	@ApiResponse(responseCode = "200", description = "operação bem sucedida")
	@ApiResponse(responseCode = "404", description = "Restaurante ou usuario não encontrados")
	@GetMapping(value = "/listar/usuario/{userID}")
	public ResponseEntity<Page<ResenhaResponse>> listarResenhasAlguem(
			@RequestParam(value = "pagina", defaultValue = "0") Integer pagina,
			@RequestParam(value = "linhas", defaultValue = "10") Integer linhas,
			@RequestParam(value = "ordarPor", defaultValue = "criacao") String ordarPor,
			@RequestParam(value = "ordem", defaultValue = "ASC") String ordem,
			 @PathVariable Long userID,
			JwtAuthenticationToken token){
		PageRequest request = PageRequest.of(pagina, linhas, Direction.valueOf(ordem), ordarPor);

		
		return null;
	}
	
	
	@Operation(summary = "Listar todas as resenhas", description = "Retorna lista paginada detodas as resenhas.")
	@ApiResponse(responseCode = "200", description = "operação bem sucedida")
	@ApiResponse(responseCode = "404", description = "Restaurante ou usuario não encontrados")
	@GetMapping(value = "/listar")
	public ResponseEntity<Page<ResenhaResponse>> listarResenhas(
			@RequestParam(value = "pagina", defaultValue = "0") Integer pagina,
			@RequestParam(value = "linhas", defaultValue = "10") Integer linhas,
			@RequestParam(value = "ordarPor", defaultValue = "criacao") String ordarPor,
			@RequestParam(value = "ordem", defaultValue = "ASC") String ordem,
			JwtAuthenticationToken token){
		PageRequest request = PageRequest.of(pagina, linhas, Direction.valueOf(ordem), ordarPor);

		
		return null;
	}
}
