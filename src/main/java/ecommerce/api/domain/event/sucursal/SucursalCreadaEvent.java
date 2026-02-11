package ecommerce.api.domain.event.sucursal;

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
public class SucursalCreadaEvent extends BaseEvent {
    private Long sucursalId;
    private String nombre;
    private String direccion;

    public SucursalCreadaEvent(
            String eventId,
            Instant timestamp,
            Long sucursalId,
            String nombre,
            String direccion
    ) {
        super(eventId, timestamp);
        this.sucursalId = sucursalId;
        this.nombre = nombre;
        this.direccion = direccion;
    }

    @Override
    public String getTopic() {
        return "sucursal.creada";
    }

    @Override
    public String getKey() {
        return sucursalId.toString();
    }
}
