import java.io.IOException;
import java.util.Locale;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

public class AccidentReducer
    extends Reducer<Text, LongWritable, Text, Text> {

    public void reduce(Text key,
            Iterable<LongWritable> values,
            Context context)
            throws IOException, InterruptedException {

        long total = 0;
        long count = 0;

        // Calculate total accidents and record count
        for (LongWritable value : values) {
            total += value.get();
            count++;
        }

        double average = count == 0 ? 0 : (double) total / count;

        String result = count + "\t" + total + "\t"
                + String.format(Locale.ROOT, "%.2f", average);

        context.write(key, new Text(result));
    }
}
