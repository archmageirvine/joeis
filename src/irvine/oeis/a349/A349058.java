package irvine.oeis.a349;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A349058 Number of weakly alternating patterns of length n.
 * @author Gregory Morse
 */
public class A349058 extends Sequence0 {
  private final List<Z[]> mWords = new ArrayList<>();
  private int mN = -1;

  private static Z[] extend(final Z[] previous, final boolean up) {
    final Z[] counts = new Z[previous.length];
    Z sum = Z.ZERO;
    for (int j = 0; j < previous.length; ++j) {
      final int k = up ? j : previous.length - j - 1;
      sum = sum.add(previous[k]);
      counts[k] = sum;
    }
    return counts;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      mWords.add(new Z[0]);
      return Z.ONE;
    }
    Z[] largest = new Z[mN];
    Arrays.fill(largest, Z.ONE);
    for (int length = 2; length <= mN; ++length) {
      largest = extend(largest, (length & 1) == 0);
    }
    mWords.add(largest);
    final Z[] values = new Z[mN + 1];
    values[0] = Z.ZERO;
    for (int k = 1; k <= mN; ++k) {
      final Z[] counts = k == mN ? largest : extend(mWords.get(k), (mN & 1) == 0);
      mWords.set(k, counts);
      Z total = Z.ZERO;
      for (final Z c : counts) {
        total = total.add(c);
      }
      values[k] = total;
    }
    // The kth forward difference at 0 counts words using all k letters.
    Z patterns = Z.ZERO;
    for (int k = mN; k > 0; --k) {
      for (int j = 0; j < k; ++j) {
        values[j] = values[j + 1].subtract(values[j]);
      }
      patterns = patterns.add(values[0]);
    }
    // Both alternating orientations include the single constant pattern.
    return patterns.multiply2().subtract(1);
  }
}
