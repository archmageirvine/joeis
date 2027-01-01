package irvine.oeis.a108;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a001.A001358;

/**
 * A108164 Semiprimes p*q where both p and q are primes of the form 6n+1 (A002476).
 * @author Gregory Morse
 */
public class A108164 extends A001358 {

  @Override
  protected boolean accept(final long x, final long y, final Z n, final Z prev) {
    final Z p = Functions.PRIME.z(x);
    final Z q = Functions.PRIME.z(y);
    return p.mod(6) == 1 && q.mod(6) == 1;
  }
}
