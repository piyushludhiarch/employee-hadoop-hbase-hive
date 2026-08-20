import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.hbase.HBaseConfiguration;
import org.apache.hadoop.hbase.client.Put;
import org.apache.hadoop.hbase.io.ImmutableBytesWritable;
import org.apache.hadoop.hbase.mapreduce.TableMapReduceUtil;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;

public class EmployeeDriver {

    public static void main(String[] args) throws Exception {

        if (args.length != 1) {
            System.err.println("Usage: EmployeeDriver <input-path>");
            System.exit(2);
        }

        Configuration config = HBaseConfiguration.create();

        Job job = Job.getInstance(config, "Employee CSV to HBase");

        job.setJarByClass(EmployeeDriver.class);

        job.setMapperClass(EmployeeMapper.class);

        job.setMapOutputKeyClass(ImmutableBytesWritable.class);
        job.setMapOutputValueClass(Put.class);

        TableMapReduceUtil.initTableReducerJob(
                "employees",
                null,
                job
        );

        job.setNumReduceTasks(0);

        FileInputFormat.addInputPath(
                job,
                new Path(args[0])
        );

        System.exit(
                job.waitForCompletion(true) ? 0 : 1
        );
    }
}
