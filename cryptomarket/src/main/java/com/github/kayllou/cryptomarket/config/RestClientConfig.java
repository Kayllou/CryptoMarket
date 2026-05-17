package com.github.kayllou.cryptomarket.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    // Injeta a chave da API a partir do arquivo application.properties (opcional)
    @Value("${coingecko.api.key:}")
    private String apiKey;

    @Bean
    public RestClient coinGeckoClient() {

        RestClient.Builder builder = RestClient.builder()
                .baseUrl("https://api.coingecko.com/api/v3")
                .defaultHeader("Accept", "application/json");

        // Se você gerou uma API Key Demo gratuita no site da CoinGecko, configure o Header dela aqui
        if (!apiKey.isEmpty()) {
            // Para a API pública/demo, o header padrão é x-cg-demo-api-key
            builder.defaultHeader("x-cg-demo-api-key", apiKey);
        }

        return builder.build();
    }
}
