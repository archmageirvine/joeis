package irvine.oeis.a162;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a001.A001358;

/**
 * A162730 Semiprimes n = pq such that q = kp - k + 1, where p,q primes and k &gt; 1.
 * @author Gregory Morse
 */
public class A162730 extends A001358 {

  @Override
  protected boolean accept(final long x, final long y, final Z n, final Z prev) {
    final Z p = Functions.PRIME.z(x);
    final Z q = Functions.PRIME.z(y);
    return x < y && q.subtract(1).mod(p.subtract(1)).isZero();
  }
}
