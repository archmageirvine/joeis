package irvine.oeis.a168;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A168173 Number of partitions of n in which the sum of reciprocals of parts is less than 1.
 * @author Gregory Morse
 */
public class A168173 extends Sequence1 {

  private int mN = 0;

  private Z count(final int n, final int min, final Q remaining) {
    Z sum = Z.ZERO;
    for (int k = min; k <= n; ++k) {
      final Q rest = remaining.subtract(new Q(1, k));
      if (rest.signum() > 0) {
        sum = sum.add(k == n ? Z.ONE : count(n - k, k, rest));
      }
    }
    return sum;
  }

  @Override
  public Z next() {
    return count(++mN, 2, Q.ONE);
  }
}
