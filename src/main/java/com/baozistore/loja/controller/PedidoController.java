package com.baozistore.loja.controller;

import com.baozistore.loja.model.Pedido;
import com.baozistore.loja.repository.PedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final PedidoRepository pedidoRepository;

    @PostMapping
    public ResponseEntity<Pedido> criar(@RequestBody Pedido pedido) {
        Pedido salvo = pedidoRepository.save(pedido);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @GetMapping
    public List<Pedido> listarTodos() {
        return pedidoRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pedido> buscarPorId(@PathVariable Long id) {
        return pedidoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pedido> atualizar(@PathVariable Long id, @RequestBody Pedido dadosAtualizados) {
        return pedidoRepository.findById(id)
                .map(pedido -> {
                    pedido.setClienteId(dadosAtualizados.getClienteId());
                    pedido.setProdutoId(dadosAtualizados.getProdutoId());
                    pedido.setQuantidade(dadosAtualizados.getQuantidade());
                    return ResponseEntity.ok(pedidoRepository.save(pedido));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Pedido> atualizarParcial(@PathVariable Long id, @RequestBody Pedido dadosParciais) {
        return pedidoRepository.findById(id)
                .map(pedido -> {
                    if (dadosParciais.getClienteId() != null) {
                        pedido.setClienteId(dadosParciais.getClienteId());
                    }
                    if (dadosParciais.getProdutoId() != null) {
                        pedido.setProdutoId(dadosParciais.getProdutoId());
                    }
                    if (dadosParciais.getQuantidade() != null) {
                        pedido.setQuantidade(dadosParciais.getQuantidade());
                    }
                    return ResponseEntity.ok(pedidoRepository.save(pedido));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (!pedidoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        pedidoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}