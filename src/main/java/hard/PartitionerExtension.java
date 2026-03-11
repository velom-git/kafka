package hard;

import org.apache.kafka.clients.producer.Partitioner;
import org.apache.kafka.common.Cluster;
import org.apache.kafka.common.utils.Utils;

import java.util.Map;

public class PartitionerExtension implements Partitioner {

    @Override
    public int partition(String topic, Object key, byte[] keyBytes, Object value, byte[] valueBytes, Cluster cluster) {

        int partitions = cluster.partitionsForTopic(topic).size();
        int hash = Utils.murmur2(valueBytes);
        int positiveHash = Utils.toPositive(hash);

        return positiveHash % partitions;
    }

    @Override
    public void close() {

    }

    @Override
    public void configure(Map<String, ?> configs) {

    }
}
