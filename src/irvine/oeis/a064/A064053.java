package irvine.oeis.a064;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A064053 Auxiliary sequence gamma(n) used to compute coefficients in series expansion of the mock theta function f(q) via A(n) = Sum_{r=0..n} p(r)*gamma(n-r), with p(r) the partition function A000041.
 * @author Sean A. Irvine
 */
public class A064053 extends Sequence0 {

  // After Michael Somos
  private long mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    long sum = 0;
    for (long k = 1; k * (3 * k + 1) / 2 <= mN; ++k) {
      final long r = mN - k * (3 * k + 1) / 2;
      if (r % k == 0) {
        sum += ((k + r / k) & 1) == 0 ? 1 : -1;
      }
    }
    return Z.valueOf(4 * sum);
  }
}
