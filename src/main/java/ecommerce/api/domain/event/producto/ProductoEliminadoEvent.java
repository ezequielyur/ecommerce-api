package ecommerce.api.domain.event.producto;

import ecommerce.api.domain.event.BaseEvent;
import lombok.Getter;

import java.time.Instant;

@Getter
public class ProductoEliminadoEvent extends BaseEvent {
    private Long productoId;

    public ProductoEliminadoEvent(String eventId, Instant timestamp, Long productoId){
        super(eventId, timestamp);
        this.productoId = productoId;
    }

    @Override
    public String getTopic() {
        return "producto.eliminado";
    }

    @Override
    public String getKey() {
        return productoId.toString();
    }
}
