package com.teste.teste

import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/produtos")
@CrossOrigin(origins = ["*"])
class ProdutoController {

    private val produtos = mutableListOf<Produto>()
    private var contadorId = 1L

    @GetMapping
    fun listar(): List<Produto> = produtos

    @PostMapping
    fun cadastrar(@RequestBody produto: Produto): Produto {
        produto.id = contadorId++
        produtos.add(produto)
        return produto
    }

    @DeleteMapping("/{id}")
    fun remover(@PathVariable id: Long): Boolean {
        return produtos.removeIf { it.id == id }
    }
}