package irvine.oeis.triangle;

import java.util.function.BiPredicate;
import java.util.function.Function;

import irvine.math.z.Z;

/**
 * Count triples in an interval by the sum of two successive absolute differences.
 * @author Gregory Morse
 */
public class TripleDistanceTable extends LambdaTable {

  private static long count(final int n, final int k, final BiPredicate<Integer, Integer> test) {
    long sum = 0;
    // Fix p = y - x and q = y - z. Each admissible translation gives one triple.
    for (int p = -k; p <= k; ++p) {
      final int d = k - Math.abs(p);
      for (int q = -d; q <= d; q += Math.max(1, 2 * d)) {
        if (test.test(p, q)) {
          sum += Math.max(0, n - Math.max(0, Math.max(p, q)) + Math.min(0, Math.min(p, q)));
        }
      }
    }
    return sum;
  }

  /**
   * Construct the array.
   * @param start initial interval size
   * @param range column range for each interval size
   * @param reverse reverse each row
   * @param test restriction on the two signed differences
   */
  public TripleDistanceTable(final int start, final Function<Integer, Integer[]> range, final boolean reverse, final BiPredicate<Integer, Integer> test) {
    super(1, start, range, (n, k) -> Z.valueOf(count(n, reverse ? range.apply(n)[0] + range.apply(n)[1] - k : k, test)));
  }
}
