package ecommerce.api.domain.event.venta;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import ecommerce.api.domain.event.BaseEvent;
import ecommerce.api.dto.DetalleVentaDTO;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@JsonTypeInfo(
        use = JsonTypeInfo.Id.CLASS,
        include = JsonTypeInfo.As.PROPERTY,
        property = "@class"
)
public class VentaCreadaEvent extends BaseEvent {
    private Long ventaId;
    private Long sucursalId;
    private List<DetalleVentaDTO> detalles;
    private BigDecimal total;

    public VentaCreadaEvent(
            String eventId,
            Instant timestamp,
            Long ventaId,
            Long sucursalId,
            List<DetalleVentaDTO> detalles,
            BigDecimal total
    ){
        super(eventId,timestamp);
        this.ventaId = ventaId;
        this.sucursalId = sucursalId;
        this.detalles = detalles;
        this.total = total;
    }

    @Override
    public String getTopic() {
        return "venta.creada";
    }

    @Override
    public String getKey() {
        return sucursalId.toString();
    }
}
