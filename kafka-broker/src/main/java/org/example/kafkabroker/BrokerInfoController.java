package org.example.kafkabroker;

import org.apache.kafka.clients.admin.Admin;
import org.apache.kafka.clients.admin.AdminClientConfig;
import org.apache.kafka.clients.admin.TopicDescription;
import org.apache.kafka.common.Node;
import org.springframework.kafka.test.EmbeddedKafkaBroker;
import org.springframework.kafka.test.EmbeddedKafkaZKBroker;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class BrokerInfoController {
    private final EmbeddedKafkaBroker broker;

    public BrokerInfoController(EmbeddedKafkaBroker broker) {
        this.broker = broker;
    }

    @GetMapping("/broker")
    public Map<String, Object> info() {
        return Map.of(
                "bootstrapServers", broker.getBrokersAsString(),
                "topics", broker.getTopics(),
                "partitionsPerTopic", broker.getPartitionsPerTopic());
    }

    @GetMapping("/broker/topics/{topic}")
    public List<Map<String, Object>> describe(@PathVariable String topic) throws Exception {
        try (Admin admin = Admin.create(Map.<String, Object>of(
                AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG, broker.getBrokersAsString()))) {

            TopicDescription desc = admin.describeTopics(List.of(topic))
                    .allTopicNames().get().get(topic);

            return desc.partitions().stream()
                    .map(p -> Map.<String, Object>of(
                            "partition", p.partition(),
                            "leader", p.leader() == null ? -1 : p.leader().id(),
                            "replicas", p.replicas().stream().map(Node::id).toList(),
                            "isr", p.isr().stream().map(Node::id).toList()))
                    .toList();
        }
    }

    @PostMapping("/broker/{id}/stop")
    public String stop(@PathVariable int id) {
        ((EmbeddedKafkaZKBroker) broker).getKafkaServer(id).shutdown();
        return "Đã dừng broker " + id;
    }
}
