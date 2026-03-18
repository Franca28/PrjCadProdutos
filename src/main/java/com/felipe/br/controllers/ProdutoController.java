package com.felipe.br.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.felipe.br.entities.Produto;
import com.felipe.br.services.ProdutoService;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {
	
	private final ProdutoService produtoService;

	public ProdutoController(ProdutoService produtoService) {
		this.produtoService = produtoService;
	}
	
	@PostMapping("/salvar")
	public Produto salvarProduto(Produto produto) {
		return produtoService.saveProduto(produto);
	}
	
	@GetMapping("/buscar/{id}")
	public Produto buscarProdutoPorId(Long id) {
		return produtoService.getProdutoById(id);
	}
	
	@GetMapping("/buscar")
	public List<Produto> buscarTodosProdutos() {
		return produtoService.getAllProdutos();
	}
	
	@DeleteMapping("/deletar/{id}")
	public void deletarProdutoPorId(Long id) {
		produtoService.deleteProdutoById(id);
	}
	
	@PutMapping("/atualizar/{id}")
	public Produto atualizarProduto(Long id, Produto produto) {
		return produtoService.updateProduto(id, produto);
	}
}
