package irvine.oeis.a133;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.a131.A131038;
import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A133565 a(1)=1. a(n+1) = sum{k=non-isolated divisors of n} a(k). A non-isolated divisor, k, of n is a positive divisor of n where (k-1) or (k+1) divides n.
 * @author Gregory Morse
 */
public class A133565 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A133565() {
    super(1, new long[] {1}, (n, earlier) -> {
      Z sum = Z.ZERO;
      for (final Z d : Jaguar.factor(n - 1).divisors()) {
        if (!A131038.isIsolated(n - 1, d.longValue())) {
          sum = sum.add(earlier.apply(d.longValue()));
        }
      }
      return sum;
    });
  }
}
