package ecommerce.api.domain.event.sucursal;

import ecommerce.api.domain.event.BaseEvent;
import lombok.Getter;

import java.time.Instant;

@Getter
public class SucursalEliminadaEvent extends BaseEvent {
    private Long sucursalId;


    public SucursalEliminadaEvent(String eventId, Instant timestamp, Long sucursalId){
        super(eventId, timestamp);
        this.sucursalId = sucursalId;
    }

    @Override
    public String getTopic() {
        return "sucursal.eliminada";
    }

    @Override
    public String getKey() {
        return sucursalId.toString();
    }
}

