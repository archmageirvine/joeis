package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A403524 a(n) is the sum of divisors d for which d divides a(n-d), beginning with a(1)=2.
 * @author Sean A. Irvine
 */
public class A403524 extends CachedSequence {

  /** Construct the sequence. */
  public A403524() {
    super(1, Long.class, (self, n) -> {
      if (n == 1) {
        return Z.TWO;
      }
      Z sum = Z.ZERO;
      for (long d = 1; d < n; ++d) {
        if (self.a(n - d).mod(d) == 0) {
          sum = sum.add(d);
        }
      }
      return sum;
    });
  }
}
