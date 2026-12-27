package irvine.oeis.a035;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.LongUtils;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A035138 Integers that are equal to the sum of ascending numbers raised to their digits powers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A035138 extends FiniteSequence {

  private static long sum(final int n, final int position, final int length) {
    long sum = 0;
    int m = n;
    for (int k = 0; k < length; ++k) {
      sum += LongUtils.pow(position - k, m % 10);
      m /= 10;
    }
    return sum;
  }

  /** Construct the sequence. */
  public A035138() {
    super(1, FINITE, new Z[0]);
    // For d = 11, sum(i^9, i=1..d) < 10^10; for d >= 12, d^10 < 10^(d-1).
    for (int d = 1; d <= 10; ++d) {
      final int split = d / 2;
      final int scale = (int) LongUtils.pow(10, split);
      final Map<Long, List<Integer>> tails = new HashMap<>();
      for (int k = 0; k < scale; ++k) {
        tails.computeIfAbsent(sum(k, d, split) - k, key -> new ArrayList<>()).add(k);
      }
      final int high = (int) LongUtils.pow(10, d - split);
      for (int k = high / 10; k < high; ++k) {
        final long prefix = (long) k * scale;
        final List<Integer> matches = tails.get(prefix - sum(k, d - split, d - split));
        if (matches != null) {
          for (final int t : matches) {
            add(Z.valueOf(prefix + t));
          }
        }
      }
    }
  }
}
