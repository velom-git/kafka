package hard;

import common.ProducerFactory;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerRecord;
import utils.NameGenerator;

public class HardProducerWithPartitioner {

    private static final String TOPIC = "ipr2Topic";

    public static void main( String[] args ) throws Exception {

        try (KafkaProducer<String, String> producer = ProducerFactory.createProducerWithPartitioner()) {

            long count = 0;

            while (true) {

                count++;
                String key = "id-" + count;
                String value = NameGenerator.randomSurname();

                ProducerRecord<String, String> record =
                    new ProducerRecord<>(TOPIC, key, value);

                ProducerFactory.send(producer, record, key, value);

                Thread.sleep(1000);
            }
        }
    }
}
