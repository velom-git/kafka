package simple;

import common.ConsumerFactory;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.apache.kafka.clients.consumer.KafkaConsumer;

import java.time.Duration;
import java.util.List;

public class Consumer1 {

/*    ~/Programs/kafka_2.12-2.4.1/bin/kafka-topics.sh \
        --bootstrap-server localhost:3002 \
        --delete --topic iprTopic

      ~/Programs/kafka_2.12-2.4.1/bin/kafka-topics.sh \
        --bootstrap-server localhost:3002 \
        --create --topic iprTopic --partitions 2 --replication-factor 1

        ~/Programs/kafka_2.12-2.4.1/bin/kafka-topics.sh \
         --bootstrap-server localhost:3002 \
         --alter --topic ipr2Topic --partitions 3
*/
    private static final String TOPIC = "iprTopic";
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
