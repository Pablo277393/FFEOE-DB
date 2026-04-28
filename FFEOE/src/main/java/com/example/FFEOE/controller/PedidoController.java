package com.example.FFEOE.controller;

import com.example.FFEOE.model.DetallePedido;
import com.example.FFEOE.model.Pedido;
import com.example.FFEOE.model.Producto;
import com.example.FFEOE.service.ClienteService;
import com.example.FFEOE.service.PedidoService;
import com.example.FFEOE.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    @Autowired
    private ClienteService clienteService;

    @Autowired
    private ProductoService productoService;

    @GetMapping
    public String listPedidos(Model model) {
        model.addAttribute("pedidos", pedidoService.getAllPedidos());
        return "pedidos/list";
    }

    @GetMapping("/nuevo")
    public String showCreateForm(Model model) {
        Pedido pedido = new Pedido();
        pedido.setFecha(LocalDate.now());
        model.addAttribute("pedido", pedido);
        model.addAttribute("clientes", clienteService.getAllClientes());
        model.addAttribute("productos", productoService.getAllProductos());
        return "pedidos/form";
    }

    @PostMapping("/guardar")
    public String savePedido(@ModelAttribute Pedido pedido, @RequestParam Long productoId, @RequestParam Integer cantidad) {
        // Guardar el pedido primero
        Pedido savedPedido = pedidoService.savePedido(pedido);
        
        // Crear el detalle
        Producto producto = productoService.getProductoById(productoId);
        if (producto != null) {
            DetallePedido detalle = DetallePedido.builder()
                    .pedido(savedPedido)
                    .producto(producto)
                    .cantidad(cantidad)
                    .build();
            // Necesitamos DetallePedidoService para guardar esto, o guardarlo vía cascada si configuramos bien las relaciones.
            // Para simplicidad, vamos a añadirlo a la lista del pedido y guardar de nuevo.
            if (savedPedido.getDetalles() == null) {
                savedPedido.setDetalles(new java.util.ArrayList<>());
            }
            savedPedido.getDetalles().add(detalle);
            pedidoService.savePedido(savedPedido);
        }
        
        return "redirect:/pedidos";
    }

    @GetMapping("/eliminar/{id}")
    public String deletePedido(@PathVariable Long id) {
        pedidoService.deletePedido(id);
        return "redirect:/pedidos";
    }
}
