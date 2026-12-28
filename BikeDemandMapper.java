import java.io.IOException;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.Mapper;

public class BikeDemandMapper
    extends Mapper<LongWritable, Text, IntWritable, IntWritable> {

    public void map(LongWritable key, Text value, Context context)
        throws IOException, InterruptedException {

String[] data = value.toString().trim().split(",", -1);

        // Skip the header and incomplete records
        if (data.length != 14 || data[0].equals("Date"))
return;

        try {
            // Extract hour and rented bike count
            int hour = Integer.parseInt(data[2]);
            int bikes = Integer.parseInt(data[1]);

  // Write valid key-value pairs
            if (hour >= 0 && hour <= 23 && bikes >= 0)
                context.write(new IntWritable(hour),
                              new IntWritable(bikes));


  } catch (NumberFormatException e) {
            return;
        }
    }
}
