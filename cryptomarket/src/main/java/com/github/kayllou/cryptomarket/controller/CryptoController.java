package com.github.kayllou.cryptomarket.controller;

import com.github.kayllou.cryptomarket.model.dto.CryptoResponse;
import com.github.kayllou.cryptomarket.service.CryptoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/cryptos")
public class CryptoController {

    private final CryptoService cryptoService;

    // Injeção de dependência via construtor (Boa prática)
    public CryptoController(CryptoService cryptoService) {
        this.cryptoService = cryptoService;
    }


    @GetMapping("/reload")
    public ResponseEntity<CryptoResponse> reloadPrice(@RequestParam(value = "id") String cryptoId) {
        // Alerta o Service para atualizar o preço da moeda específica
        CryptoResponse response = cryptoService.atualizarEBuscarPreco(cryptoId);

        // Retorna o JSON com status HTTP 200 (OK)
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<CryptoResponse>> listarTodas() {
        List<CryptoResponse> cryptos = cryptoService.listarTodasDoBanco();
        return ResponseEntity.ok(cryptos);
    }
}
