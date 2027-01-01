package irvine.oeis.a319;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a001.A001358;

/**
 * A319386 Semiprimes k = pq with primes p &lt; q such that p-1 does not divide q-1.
 * @author Gregory Morse
 */
public class A319386 extends A001358 {

  @Override
  protected boolean accept(final long x, final long y, final Z n, final Z prev) {
    final Z p = Functions.PRIME.z(x);
    final Z q = Functions.PRIME.z(y);
    return x < y && !q.subtract(1).mod(p.subtract(1)).isZero();
  }
}
