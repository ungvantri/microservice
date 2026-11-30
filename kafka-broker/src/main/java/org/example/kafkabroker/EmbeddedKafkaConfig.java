package org.example.kafkabroker;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.test.EmbeddedKafkaBroker;
import org.springframework.kafka.test.EmbeddedKafkaZKBroker;

@Configuration
public class EmbeddedKafkaConfig {

    @Bean
    public EmbeddedKafkaBroker embeddedKafkaBroker() {
        //(số broker, không controlled shutdown, số partition mỗi topic)
        return new EmbeddedKafkaZKBroker(3, false, 3, "order-created", "inventory-result")
                .zkPort(2181)
                .kafkaPorts(9092, 9093, 9094)
                .brokerProperty("offsets.topic.replication.factor", "3")
                .brokerProperty("transaction.state.log.replication.factor", "3")
                .brokerProperty("transaction.state.log.min.isr", "2")
                .brokerProperty("default.replication.factor", "3")
                .brokerProperty("min.insync.replicas", "2");
    }
}
