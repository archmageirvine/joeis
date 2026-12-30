package irvine.oeis.a376;

import java.util.HashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A376661 Frequency of the most common number among the multinomial coefficients n!/(x_1! * ... * x_k!) for all partitions (x_1, ..., x_k) of n.
 * @author Gregory Morse
 */
public class A376661 extends Sequence0 {

  private int mN = -1;
  private final boolean mLeast;

  /**
   * Construct the sequence.
   * @param least return the smallest maximizing coefficient instead of its frequency
   */
  protected A376661(final boolean least) {
    mLeast = least;
  }

  /** Construct the sequence. */
  public A376661() {
    this(false);
  }

  // Group by denominator, filling any remaining space with ones.
  private void count(final Map<Z, Integer> counts, final int n, final int max, final Z d) {
    counts.merge(d, 1, Integer::sum);
    for (int j = Math.min(max, n); j >= 2; --j) {
      count(counts, n - j, j, d.multiply(Functions.FACTORIAL.z(j)));
    }
  }

  @Override
  public Z next() {
    final Map<Z, Integer> counts = new HashMap<>();
    count(counts, ++mN, mN, Z.ONE);
    int best = 0;
    Z largest = Z.ONE;
    for (final Map.Entry<Z, Integer> e : counts.entrySet()) {
      if (e.getValue() > best || (e.getValue() == best && e.getKey().compareTo(largest) > 0)) {
        best = e.getValue();
        largest = e.getKey();
      }
    }
    return mLeast ? Functions.FACTORIAL.z(mN).divide(largest) : Z.valueOf(best);
  }
}
