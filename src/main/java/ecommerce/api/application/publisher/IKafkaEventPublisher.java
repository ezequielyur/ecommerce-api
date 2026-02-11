package ecommerce.api.application.publisher;

import ecommerce.api.domain.event.DomainEvent;

public interface IKafkaEventPublisher {
    void publish(DomainEvent event);
}

