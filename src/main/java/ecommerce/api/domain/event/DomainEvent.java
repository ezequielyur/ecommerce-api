package ecommerce.api.domain.event;

import java.time.Instant;

public interface DomainEvent {
    String getEventId();
    Instant getTimestamp();
    String getTopic();
    String getKey();
}
