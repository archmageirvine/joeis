package irvine.oeis.a243;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A243103 Product of numbers m with 2 &lt;= m &lt;= n whose prime divisors all divide n.
 * @author Gregory Morse
 */
public class A243103 extends Sequence1 {

  private long mN = 0;

  private Z product(final Z[] primes, final int k, final long value) {
    if (k == primes.length) {
      return Z.valueOf(value);
    }
    final long p = primes[k].longValueExact();
    Z res = product(primes, k + 1, value);
    for (long v = value; v <= mN / p; v *= p) {
      res = res.multiply(product(primes, k + 1, v * p));
    }
    return res;
  }

  @Override
  public Z next() {
    return product(Jaguar.factor(++mN).toZArray(), 0, 1);
  }
}
