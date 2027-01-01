package irvine.oeis.a244;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a001.A001358;

/**
 * A244175 Semiprimes s = p*q such that (p+q)^2 - s is prime.
 * @author Gregory Morse
 */
public class A244175 extends A001358 {

  @Override
  protected boolean accept(final long x, final long y, final Z n, final Z prev) {
    final Z p = Functions.PRIME.z(x);
    final Z q = Functions.PRIME.z(y);
    return p.add(q).square().subtract(n).isProbablePrime();
  }
}
