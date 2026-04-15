package com.example.projeto;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.projeto.model.Produto;
import com.example.projeto.service.ProdutoService;

@RestController
@RequestMapping("/api")
public class ProdutoController {

    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService){
        this.produtoService = produtoService;
    }

    // LISTAR TODOS
    @GetMapping("/produtos")
    public List<Produto> listar(){
        return produtoService.listarProdutos();
    }

    // BUSCAR POR ID
    @GetMapping("/produtos/{id}")
    public Produto buscarPorId(@PathVariable Long id){
        return produtoService.buscarPorId(id);
    }

    // CRIAR
    @PostMapping("/produtos")
    public Produto criar(@RequestBody Produto produto){
        return produtoService.salvar(produto);
    }

    // ATUALIZAR
    @PutMapping("/produtos/{id}")
    public Produto atualizar(@PathVariable Long id, @RequestBody Produto produto){
        return produtoService.atualizar(id, produto);
    }

    // DELETAR
    @DeleteMapping("/produtos/{id}")
    public void deletar(@PathVariable Long id){
        produtoService.deletar(id);
    }
}