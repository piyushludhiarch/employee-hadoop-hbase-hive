import java.io.IOException;

import org.apache.hadoop.hbase.client.Put;
import org.apache.hadoop.hbase.io.ImmutableBytesWritable;
import org.apache.hadoop.hbase.mapreduce.TableMapReduceUtil;
import org.apache.hadoop.hbase.mapreduce.TableReducer;
import org.apache.hadoop.hbase.util.Bytes;

import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

public class EmployeeMapper
        extends Mapper<LongWritable, Text, ImmutableBytesWritable, Put> {

    @Override
    protected void map(LongWritable key, Text value, Context context)
            throws IOException, InterruptedException {

        String line = value.toString().trim();

        if (line.isEmpty()) {
            return;
        }

        String[] fields = line.split(",");

        if (fields.length != 4) {
            return;
        }

        String id = fields[0].trim();
        String name = fields[1].trim();
        String department = fields[2].trim();
        String salary = fields[3].trim();

        Put put = new Put(Bytes.toBytes(id));

        put.addColumn(
                Bytes.toBytes("personal"),
                Bytes.toBytes("name"),
                Bytes.toBytes(name)
        );

        put.addColumn(
                Bytes.toBytes("work"),
                Bytes.toBytes("department"),
                Bytes.toBytes(department)
        );

        put.addColumn(
                Bytes.toBytes("work"),
                Bytes.toBytes("salary"),
                Bytes.toBytes(salary)
        );

        context.write(
                new ImmutableBytesWritable(Bytes.toBytes(id)),
                put
        );
    }
}
