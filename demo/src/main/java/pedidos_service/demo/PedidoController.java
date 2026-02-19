package pedidos_service.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoRepository repository;
    @Autowired
    private ClienteService clienteService;

    public PedidoController(PedidoRepository repository, ClienteService clienteService) {
        this.repository = repository;
        this.clienteService = clienteService;
    }

    @PostMapping
    public Pedido criarPedido(@RequestParam Long clienteId, @RequestBody Pedido pedido) {
        ClienteDTO cliente = clienteService.buscarClientePorId(clienteId);
        pedido.setClienteId(cliente.id());
        pedido.setClienteNome(cliente.nome());
        return repository.save(pedido);
    }

    @GetMapping
    public List<Pedido> listarPedidos() {
        return repository.findAll();
    }

}
