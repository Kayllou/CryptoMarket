package com.github.kayllou.cryptomarket.service;

import com.github.kayllou.cryptomarket.model.dto.CryptoResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CryptoService {

        private final CoinGeckoApiService coinGeckoApiService;
        private final CryptoRepository cryptoRepository;

        public CryptoService(CoinGeckoApiService coinGeckoApiService, CryptoRepository cryptoRepository) {
            this.coinGeckoApiService = coinGeckoApiService;
            this.cryptoRepository = cryptoRepository;
        }

        @Transactional
        public CryptoResponse atualizarEBuscarPreco(String cryptoId) {
            // 1. Busca o preço atualizado na API da CoinGecko (sempre em USD neste exemplo)
            Double precoAtual = coinGeckoApiService.buscarPrecoAtual(cryptoId, "usd");

            // 2. Tenta buscar a moeda no banco. Se não existir, cria uma nova instância.
            Crypto crypto = cryptoRepository.findById(cryptoId)
                    .orElseGet(() -> {
                        Crypto novaCrypto = new Crypto();
                        novaCrypto.setId(cryptoId);
                        // Define um nome padrão baseado no ID (ex: bitcoin -> Bitcoin)
                        novaCrypto.setName(cryptoId.substring(0, 1).toUpperCase() + cryptoId.substring(1));
                        return novaCrypto;
                    });

            // 3. Atualiza os dados de preço e data da última atualização
            crypto.setPriceInUsd(precoAtual);
            crypto.setLastUpdated(LocalDateTime.now());

            // 4. Salva (ou atualiza) no banco de dados
            Crypto cryptoSalva = cryptoRepository.save(crypto);

            // 5. Converte a Entity salva para o DTO de resposta
            return mapearParaResponse(cryptoSalva);
        }

        @Transactional(readOnly = true)
        public List<CryptoResponse> listarTodasDoBanco() {
            return cryptoRepository.findAll()
                    .stream()
                    .map(this::mapearParaResponse)
                    .collect(Collectors.toList());
        }

        private CryptoResponse mapearParaResponse(Crypto crypto) {
            return new CryptoResponse(
                    crypto.getId(),
                    crypto.getName(),
                    crypto.getPriceInUsd(),
                    crypto.getLastUpdated()
            );
        }
}
