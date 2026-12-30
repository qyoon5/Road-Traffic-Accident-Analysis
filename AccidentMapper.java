import java.io.IOException;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

public class AccidentMapper
    extends Mapper<LongWritable, Text, Text, LongWritable> {

    public void map(LongWritable key, Text value, Context context)
            throws IOException, InterruptedException {

        String line = value.toString().trim();

        // Skip the header
        if (line.startsWith("urban_area")) {
            return;
        }

        String[] fields = line.split(",");

        if (fields.length == 2) {
            String area = fields[0].trim();

            try {
                long accidents = Long.parseLong(fields[1].trim());

                if (accidents >= 0 && area.equals("1")) {
                    context.write(new Text("Urban"),
                                  new LongWritable(accidents));
                } else if (accidents >= 0 && area.equals("0")) {
                    context.write(new Text("Rural"),
                                  new LongWritable(accidents));
                }
            } catch (NumberFormatException e) {
                // Skip invalid records
            }
        }
    }
}
