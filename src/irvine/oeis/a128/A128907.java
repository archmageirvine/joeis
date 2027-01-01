package irvine.oeis.a128;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a001.A001358;

/**
 * A128907 Semiprimes pq such that p, q are odd primes and p &lt; q &lt;= 4p+11.
 * @author Gregory Morse
 */
public class A128907 extends A001358 {

  @Override
  protected boolean accept(final long x, final long y, final Z n, final Z prev) {
    final Z p = Functions.PRIME.z(x);
    final Z q = Functions.PRIME.z(y);
    return p.isOdd() && x < y && q.compareTo(p.multiply(4).add(11)) <= 0;
  }
}
