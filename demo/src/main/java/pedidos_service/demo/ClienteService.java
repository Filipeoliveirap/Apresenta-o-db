package pedidos_service.demo;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class ClienteService {

    private final WebClient webClient;

    public ClienteService(WebClient webClient) {
        this.webClient = webClient;
    }

    public ClienteDTO buscarClientePorId(Long id) {
        return webClient.get()
                .uri("/clientes/{id}", id)
                .retrieve()
                .bodyToMono(ClienteDTO.class)
                .block();
    }
}