package common;

import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.clients.producer.RecordMetadata;
import org.apache.kafka.common.serialization.StringSerializer;

import java.util.Properties;

public class ProducerFactory {

    public static KafkaProducer<String, String> createProducer() {
        return new KafkaProducer<>(ProducerFactory.getProperties());
    }
    public static KafkaProducer<String, String> createProducerWithPartitioner() {
        return new KafkaProducer<>(ProducerFactory.getPropertiesWithPertitioner());
    }

    public static void send(
        KafkaProducer<String, String> producer,
        ProducerRecord<String, String> record,
        String key,
        String value
    ) {
        producer.send(record, (RecordMetadata md, Exception ex) -> {

            if (ex != null) {

                ex.printStackTrace();
            }
            else {
                System.out.printf(
                    "sent partition=%d offset=%d key=%s value=%s%n", md.partition(), md.offset(), key, value
                );
            }
        });
    }

    private static Properties getProperties() {

        Properties properties = new Properties();
        properties.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:3002");
        properties.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());
        properties.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());
        properties.put(ProducerConfig.ACKS_CONFIG, "all");

        return properties;
    }

    private static Properties getPropertiesWithPertitioner() {

        Properties properties = new Properties();
        properties.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:3002");
        properties.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());
        properties.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());
        properties.put(ProducerConfig.ACKS_CONFIG, "all");
        properties.put(ProducerConfig.PARTITIONER_CLASS_CONFIG, "hard.PartitionerExtension");

        return properties;
    }
}
