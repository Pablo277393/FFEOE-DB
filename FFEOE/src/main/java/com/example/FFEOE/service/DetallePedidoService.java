package com.example.FFEOE.service;

import com.example.FFEOE.model.DetallePedido;
import com.example.FFEOE.repository.DetallePedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DetallePedidoService {
    @Autowired
    private DetallePedidoRepository detallePedidoRepository;

    public List<DetallePedido> getAllDetalles() {
        return detallePedidoRepository.findAll();
    }

    public DetallePedido getDetalleById(Long id) {
        return detallePedidoRepository.findById(id).orElse(null);
    }

    public DetallePedido saveDetalle(DetallePedido detalle) {
        return detallePedidoRepository.save(detalle);
    }

    public void deleteDetalle(Long id) {
        detallePedidoRepository.deleteById(id);
    }
}
