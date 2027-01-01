package irvine.oeis.a362;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a001.A001358;

/**
 * A362910 Semiprimes p*q for which p &lt;= q &lt; p^3.
 * @author Gregory Morse
 */
public class A362910 extends A001358 {

  @Override
  protected boolean accept(final long x, final long y, final Z n, final Z prev) {
    final Z p = Functions.PRIME.z(x);
    final Z q = Functions.PRIME.z(y);
    return q.compareTo(p.pow(3)) < 0;
  }
}
