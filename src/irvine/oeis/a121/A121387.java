package irvine.oeis.a121;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a001.A001358;

/**
 * A121387 Semiprimes p*q with p and q primes of the form 4k+1 (A002144).
 * @author Gregory Morse
 */
public class A121387 extends A001358 {

  @Override
  protected boolean accept(final long x, final long y, final Z n, final Z prev) {
    final Z p = Functions.PRIME.z(x);
    final Z q = Functions.PRIME.z(y);
    return p.mod(4) == 1 && q.mod(4) == 1;
  }
}
