package com.gerencia.produtos.sevice;

import com.gerencia.produtos.entity.Produto;
import com.gerencia.produtos.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {
    @Autowired
    public ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public Produto criarProduto(Produto produto){
        return produtoRepository.save(produto);
    }

    public List<Produto> listarTodos() {
        return produtoRepository.findAll();
    }

    public Optional<Produto> buscarPorId(long id){
        return produtoRepository.findById(id);
    }

    public Produto atualizarProduto(Long id, Produto produto) {
        Produto produtoAtualizada = produtoRepository.findById(id).get();
        produtoAtualizada.setNome(produto.getNome());
        produtoAtualizada.setDescricao(produto.getDescricao());
        produtoAtualizada.setStatus(produto.getStatus());
        return produtoRepository.save(produtoAtualizada);
    }

    public boolean deletarPorId(Long id){
        if (produtoRepository.existsById(id)){
            produtoRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
