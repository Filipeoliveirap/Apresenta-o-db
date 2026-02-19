package pedidos_service.demo;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "pedidos")
public class Pedido {
    @Id
    private String id;
    private String descricao;
    private Double valor;
    private Long clienteId;
    private String clienteNome;
}
