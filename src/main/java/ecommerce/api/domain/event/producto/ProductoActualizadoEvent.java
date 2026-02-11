package ecommerce.api.domain.event.producto;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import ecommerce.api.domain.event.BaseEvent;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@JsonTypeInfo(
        use = JsonTypeInfo.Id.CLASS,
        include = JsonTypeInfo.As.PROPERTY,
        property = "@class"
)
public class ProductoActualizadoEvent extends BaseEvent {
    private Long productoId;
    private String nombre;
    private String categoria;
    private Double precio;
    private int cantidad;

    public ProductoActualizadoEvent(
            String eventId,
            Instant timestamp,
            Long productoId,
            String nombre,
            String categoria,
            Double precio,
            int cantidad
    ) {
        super(eventId, timestamp);
        this.productoId = productoId;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    @Override
    public String getTopic() {
        return "producto.actualizado";
    }

    @Override
    public String getKey() {
        return productoId.toString();
    }
}