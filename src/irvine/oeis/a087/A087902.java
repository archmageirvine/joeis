package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A087902 Least m such that A080256(m)=n and has a maximum number A000792(n) of divisors.
 * @author Sean A. Irvine
 */
public class A087902 extends Sequence2 {

  private long mN = 1;

  @Override
  public Z next() {
    final long x = (++mN + 2) / 3;
    Z prod = Z.ONE;
    long p = 1;
    for (long i = 1; i <= x; ++i) {
      p = Functions.NEXT_PRIME.l(p);
      prod = prod.multiply(p * p);
    }
    if (mN % 3 == 1) {
      prod = prod.divide(p).divide(Functions.PREV_PRIME.l(p));
    } else if (mN % 3 == 2) {
      prod = prod.divide(p);
    }
    return prod;
  }
}
