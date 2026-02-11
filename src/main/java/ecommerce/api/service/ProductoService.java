package ecommerce.api.service;

import ecommerce.api.domain.event.producto.ProductoActualizadoEvent;
import ecommerce.api.domain.event.producto.ProductoEliminadoEvent;
import ecommerce.api.dto.ProductoDTO;
import ecommerce.api.domain.event.producto.ProductoCreadoEvent;
import ecommerce.api.application.publisher.IKafkaEventPublisher;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.UUID;

@Service
public class ProductoService implements IProductoService{

    private final IKafkaEventPublisher publisher;

    public ProductoService(IKafkaEventPublisher publisher) {
        this.publisher = publisher;
    }

    public ProductoDTO crearProducto(ProductoDTO dto) {

        if (dto.getPrecio() <= 0) {
            throw new IllegalArgumentException("Precio inválido");
        }

        Long productoId = UUID.randomUUID().getMostSignificantBits() & Long.MAX_VALUE;

        ProductoCreadoEvent event = new ProductoCreadoEvent(
                UUID.randomUUID().toString(),
                Instant.now(),
                productoId,
                dto.getNombre(),
                dto.getCategoria(),
                dto.getPrecio(),
                dto.getCantidad()
        );

        publisher.publish(event);
        dto.setId(productoId);

        return dto;
    }


    @Override
    public ProductoDTO actualizarProducto(Long id, ProductoDTO productoDto) {

        if(productoDto.getCantidad() < 0 || productoDto.getPrecio() < 0){
            throw new IllegalArgumentException("Precio o cantidad inválidos");
        }

        ProductoActualizadoEvent event = new ProductoActualizadoEvent(
                UUID.randomUUID().toString(),
                Instant.now(),
                id,
                productoDto.getNombre(),
                productoDto.getCategoria(),
                productoDto.getPrecio(),
                productoDto.getCantidad()
        );

        publisher.publish(event);
        productoDto.setId(id);

        return productoDto;

    }

    @Override
    public void eliminarProducto(Long productoId) {
        ProductoEliminadoEvent event = new ProductoEliminadoEvent(
                UUID.randomUUID().toString(),
                Instant.now(),
                productoId
        );

        publisher.publish(event);
    }
}
