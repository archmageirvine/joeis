package irvine.oeis.a398;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A398979 Number of strict partitions of n such that if k is the number of parts then no part is divisible by k.
 * @author Gregory Morse
 */
public class A398979 extends Sequence0 {

  private final boolean mStrict;
  private int mN = -1;

  protected A398979(final boolean strict) {
    mStrict = strict;
  }

  private Z count(final int k) {
    final Z[][] counts = new Z[k + 1][mN + 1];
    counts[0][0] = Z.ONE;
    for (int p = 1; p <= mN - k + 1; ++p) {
      if (p % k != 0) {
        // Descending length prevents reuse of a part in strict partitions.
        for (int j = 1; j <= k; ++j) {
          final int len = mStrict ? k - j + 1 : j;
          for (int s = len - 1; s <= mN - p; ++s) {
            final Z v = counts[len - 1][s];
            if (v != null) {
              final Z prev = counts[len][s + p];
              counts[len][s + p] = prev == null ? v : prev.add(v);
            }
          }
        }
      }
    }
    return counts[k][mN] == null ? Z.ZERO : counts[k][mN];
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 2; k <= mN && (!mStrict || (long) k * (k + 1) <= 2L * mN); ++k) {
      sum = sum.add(count(k));
    }
    return sum;
  }

  /** Construct the sequence. */
  public A398979() {
    this(true);
  }
}
