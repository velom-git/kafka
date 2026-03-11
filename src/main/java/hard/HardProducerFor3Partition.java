package hard;

import common.ProducerFactory;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerRecord;
import utils.NameGenerator;

public class HardProducerFor3Partition {

    private static final String TOPIC = "ipr2Topic";

    public static void main( String[] args ) throws Exception {

        try (KafkaProducer<String, String> producer = ProducerFactory.createProducer()) {

            long count = 0;

            while (true) {

                count++;
                String key = "id-" + count;
                String value = NameGenerator.randomSurname();

                ProducerRecord<String, String> record =
                    new ProducerRecord<>(TOPIC, getPartitionNumberByFirstLetter2(value), key, value);

                ProducerFactory.send(producer, record, key, value);

                Thread.sleep(1000);
            }
        }
    }

    static int getPartitionNumberByFirstLetter2(String name) {

        char c = Character.toUpperCase(name.trim().charAt(0));
        if (c >= 'А' && c <= 'Ж') return 0;
        if (c >= 'З' && c <= 'О') return 1;
        return 2;
    }
}
