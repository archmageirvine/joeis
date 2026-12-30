package irvine.oeis.a132;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A132085 Number of partitions of n into distinct parts such that (u+1)^2 &lt;= v for all pairs (u,v) of parts with u&lt;v.
 * @author Gregory Morse
 */
public class A132085 extends Sequence1 {

  private int mN = 0;

  private Z count(final int n, final int min) {
    Z sum = Z.ONE; // The singleton partition.
    for (int k = min; (k + 1L) * (k + 1) <= n - k; ++k) {
      sum = sum.add(count(n - k, (k + 1) * (k + 1)));
    }
    return sum;
  }

  @Override
  public Z next() {
    return count(++mN, 1);
  }
}
