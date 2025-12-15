package workshop.task_1_2;

import java.util.stream.LongStream;

/**
 * Created by olenasyrota on 6/28/16.
 */
public class Factorial {


    public static long factorial(long i) {
        if (i <= 1) {
            return 1;
        }

        // Non-recursive factorial using streams.
        return LongStream.rangeClosed(2, i)
                .reduce(1L, (acc, x) -> acc * x);

    }
}
