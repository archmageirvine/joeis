package irvine.oeis.a330;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a001.A001358;

/**
 * A330441 Semiprimes p*q such that the concatenations of p and q in both orders are prime.
 * @author Gregory Morse
 */
public class A330441 extends A001358 {

  @Override
  protected boolean accept(final long x, final long y, final Z n, final Z prev) {
    final Z p = Functions.PRIME.z(x);
    final Z q = Functions.PRIME.z(y);
    return new Z(p.toString() + q).isProbablePrime() && new Z(q.toString() + p).isProbablePrime();
  }
}
