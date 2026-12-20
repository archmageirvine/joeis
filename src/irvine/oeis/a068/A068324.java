package irvine.oeis.a068;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A068324 Number of nondecreasing arithmetic progressions of positive odd integers with sum n.
 * @author Sean A. Irvine
 */
public class A068324 extends Sequence1 {

  private long mN = 0;

  protected long minStep() {
    return 0;
  }

  @Override
  public Z next() {
    ++mN;
    long count = mN & 1;
    for (final Z d : Jaguar.factor(mN).divisors()) {
      final long k = d.longValueExact();
      if (k > 1) {
        // For k terms, n/k = 1 + 2a + (k-1)b with a >= 0 and common difference 2b.
        final long r = mN / k - 1;
        final long max = r / (k - 1);
        if ((k & 1) == 0) {
          final long first = minStep() + ((r - minStep()) & 1);
          if (first <= max) {
            count += (max - first) / 2 + 1;
          }
        } else if ((r & 1) == 0) {
          count += max - minStep() + 1;
        }
      }
    }
    return Z.valueOf(count);
  }
}
