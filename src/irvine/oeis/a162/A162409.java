package irvine.oeis.a162;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a001.A001358;

/**
 * A162409 Semiprimes of the form p*(k*p-1) where k &gt; 1 (and p prime).
 * @author Gregory Morse
 */
public class A162409 extends A001358 {

  @Override
  protected boolean accept(final long x, final long y, final Z n, final Z prev) {
    final Z p = Functions.PRIME.z(x);
    final Z q = Functions.PRIME.z(y);
    return q.add(1).mod(p).isZero();
  }
}
