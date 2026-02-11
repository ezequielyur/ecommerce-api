package ecommerce.api.application.publisher;
import ecommerce.api.domain.event.DomainEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class KafkaEventPublisher implements IKafkaEventPublisher {

    private final KafkaTemplate<Object, Object> kafkaTemplate;

    public KafkaEventPublisher(KafkaTemplate<Object, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void publish(DomainEvent event) {
        kafkaTemplate.send(
                event.getTopic(),
                event.getKey(),
                event
        );
    }
}

