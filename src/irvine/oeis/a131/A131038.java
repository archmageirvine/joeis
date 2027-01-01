package irvine.oeis.a131;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A131038 a(1)=1. For n &gt;= 2, Sum_{k|n, neither (k+1) nor (k-1) divides n} a(k) = 0. (The sum is over the isolated divisors of n. A divisor, k, of n is isolated if neither (k-1) nor (k+1) divides n.).
 * @author Gregory Morse
 */
public class A131038 extends EarlierTermRecurrence {

  /**
   * Test whether a positive divisor has no neighboring divisor.
   * @param n number
   * @param d divisor
   * @return true for an isolated divisor
   */
  public static boolean isIsolated(final long n, final long d) {
    return (d == 1 || n % (d - 1) != 0) && n % (d + 1) != 0;
  }

  /** Construct the sequence. */
  public A131038() {
    super(1, new long[] {1, 0}, (n, earlier) -> {
      Z sum = Z.ZERO;
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (d.longValue() < n && isIsolated(n, d.longValue())) {
          sum = sum.subtract(earlier.apply(d.longValue()));
        }
      }
      return sum;
    });
  }
}
