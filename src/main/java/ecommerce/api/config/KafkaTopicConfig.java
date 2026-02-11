package ecommerce.api.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.apache.kafka.common.config.TopicConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.KafkaAdmin;
import java.util.HashMap;
import java.util.Map;

@Configuration
public class KafkaTopicConfig {

    private Map<String, String> baseConfig() {
        Map<String, String> configs = new HashMap<>();
        configs.put(TopicConfig.CLEANUP_POLICY_CONFIG, TopicConfig.CLEANUP_POLICY_DELETE);
        configs.put(TopicConfig.RETENTION_MS_CONFIG, "86400000");
        configs.put(TopicConfig.SEGMENT_BYTES_CONFIG, "1073741824");
        configs.put(TopicConfig.MAX_MESSAGE_BYTES_CONFIG, "1000012");
        return configs;
    }

    @Bean
    public KafkaAdmin.NewTopics topics() {
        return new KafkaAdmin.NewTopics(
                build("producto.creado"),
                build("producto.actualizado"),
                build("producto.eliminado"),
                build("sucursal.creada"),
                build("sucursal.actualizada"),
                build("sucursal.eliminada")
        );
    }

    private NewTopic build(String name) {
        return TopicBuilder.name(name)
                .partitions(2)
                .replicas(1)
                .configs(baseConfig())
                .build();
    }
}


