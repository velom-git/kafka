package simple;

import common.ProducerFactory;
import org.apache.kafka.clients.producer.*;

import java.util.UUID;

public class Producer {

    private static final String TOPIC = "iprTopic";

    public static void main( String[] args ) throws Exception {

        try (KafkaProducer<String, String> producer = ProducerFactory.createProducer()) {

            long count = 0;

            while (true) {

                int partition = (count % 2 == 0) ? 0 : 1;
                count++;

                String key = "id-" + count;
                String value = "text=" + UUID.randomUUID();

                ProducerRecord<String, String> record = new ProducerRecord<>(TOPIC, partition, key, value);

                ProducerFactory.send(producer, record, key, value);

                Thread.sleep(1000);
            }
        }
    }
}
