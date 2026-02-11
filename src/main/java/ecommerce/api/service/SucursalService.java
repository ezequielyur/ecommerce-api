package ecommerce.api.service;

import ecommerce.api.application.publisher.IKafkaEventPublisher;
import ecommerce.api.domain.event.sucursal.SucursalActualizadaEvent;
import ecommerce.api.domain.event.sucursal.SucursalCreadaEvent;
import ecommerce.api.domain.event.sucursal.SucursalEliminadaEvent;
import ecommerce.api.dto.SucursalDTO;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
public class SucursalService implements ISucursalService{

    private final IKafkaEventPublisher publisher;

    public SucursalService(IKafkaEventPublisher publisher) { this.publisher = publisher; }

    @Override
    public SucursalDTO crearSucursal(SucursalDTO sucursalDto) {
        Long sucursalId = UUID.randomUUID().getMostSignificantBits() & Long.MAX_VALUE;

        SucursalCreadaEvent event = new SucursalCreadaEvent(
                UUID.randomUUID().toString(),
                Instant.now(),
                sucursalId,
                sucursalDto.getNombre(),
                sucursalDto.getDireccion()
        );

        publisher.publish(event);

        sucursalDto.setId(sucursalId);

        return sucursalDto;
    }

    @Override
    public SucursalDTO actualizarSucursal(Long sucursalId, SucursalDTO sucursalDto) {

        SucursalActualizadaEvent event = new SucursalActualizadaEvent(
                UUID.randomUUID().toString(),
                Instant.now(),
                sucursalId,
                sucursalDto.getNombre(),
                sucursalDto.getDireccion()
        );

        publisher.publish(event);

        sucursalDto.setId(sucursalId);

        return sucursalDto;
    }

    @Override
    public void eliminarSucursal(Long id) {
        SucursalEliminadaEvent event = new SucursalEliminadaEvent(
                UUID.randomUUID().toString(),
                Instant.now(),
                id
        );

        publisher.publish(event);
    }
}
