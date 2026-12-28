import java.io.IOException;
import java.util.Locale;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.Reducer;
public class BikeDemandReducer
    extends Reducer<IntWritable, IntWritable, IntWritable, Text> {
    public void reduce(IntWritable hour, Iterable<IntWritable> values,
        Context context) throws IOException, InterruptedException {
        long total = 0;
        long count = 0;

        // Calculate total rentals and record count
        for (IntWritable value : values) {
            total += value.get();
            count++;
        }
        // Calculate the average
        if (count > 0) {
            double average = (double) total / count;
            String result = String.format(Locale.US,
                "Average rented bikes = %.2f; Records = %d",
                average, count);
            context.write(hour, new Text(result));
        }
    }
}
