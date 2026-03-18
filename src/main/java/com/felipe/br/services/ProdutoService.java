package com.felipe.br.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.felipe.br.entities.Produto;
import com.felipe.br.repositories.ProdutoRepository;

@Service
public class ProdutoService {

	private final ProdutoRepository produtoRepository;

	public ProdutoService(ProdutoRepository produtoRepository) {
		this.produtoRepository = produtoRepository;
	}

	public Produto saveProduto(Produto produto) {
		return produtoRepository.save(produto);
	}

	public Produto getProdutoById(Long id) {
		return produtoRepository.findById(id).orElseThrow(() -> new RuntimeException("Produto não encontrado"));
	}

	public List<Produto> getAllProdutos() {
		return produtoRepository.findAll();
	}

	public void deleteProdutoById(Long id) {
		produtoRepository.deleteById(id);
	}

	public Produto updateProduto(Long id, Produto newProduto) {
		Optional<Produto> produtoOptional = produtoRepository.findById(id);

		if (produtoOptional.isEmpty()) {
			return null;
		} else {
			Produto produto = produtoOptional.get();

			produto.setName(newProduto.getName());
			produto.setDesc(newProduto.getDesc());
			produto.setBrand(newProduto.getBrand());
			produto.setPrice(newProduto.getPrice());
			produto.setCategory(newProduto.getCategory());
			produto.setStock(newProduto.getStock());
			produto.setImage(newProduto.getImage());

			return produtoRepository.save(produto);
		}
	}
}
