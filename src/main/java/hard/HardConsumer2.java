package hard;

import common.ConsumerFactory;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.apache.kafka.clients.consumer.KafkaConsumer;

import java.time.Duration;
import java.util.List;

public class HardConsumer2 {

    private static final String TOPIC = "ipr2Topic";
    private static final String GROUP_ID = "consumer-group-1";

    public static void main( String[] args ) throws Exception {

        try (KafkaConsumer<String, String> consumer = ConsumerFactory.createConsumer(GROUP_ID)) {

            consumer.subscribe(List.of(TOPIC));

            while (true) {

                ConsumerRecords<String, String> records = consumer.poll(Duration.ofMillis(500));
                for (ConsumerRecord<String, String> record : records) {
                    System.out.printf(
                        "read partition=%d offset=%d key=%s value=%s%n",
                        record.partition(), record.offset(), record.key(), record.value()
                    );
                    Thread.sleep(1500);
                }
            }
        }
    }
}
