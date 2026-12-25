package irvine.oeis.a220;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import java.util.Arrays;

/**
 * A220945 Number of partitions of n into non-consecutive distinct squares.
 * @author Gregory Morse
 */
public class A220945 extends Sequence0 {
  private Z[] mCounts = {};
  private int mN = -1;

  private void extend(final int limit) {
    Z[] previous = new Z[limit + 1];
    Arrays.fill(previous, Z.ZERO);
    previous[0] = Z.ONE;
    Z[] older = previous;
    for (int p = 1; p * p <= limit; ++p) {
      final int square = p * p;
      final Z[] next = previous.clone();
      for (int n = square; n <= limit; ++n) {
        next[n] = next[n].add(older[n - square]);
      }
      older = previous;
      previous = next;
    }
    mCounts = previous;
  }

  @Override
  public Z next() {
    if (++mN == mCounts.length) {
      extend(2 * mN);
    }
    return mCounts[mN];
  }
}
