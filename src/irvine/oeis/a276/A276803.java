package irvine.oeis.a276;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a001.A001358;

/**
 * A276803 Semiprimes k such that the concatenation of its prime factors is prime.
 * @author Gregory Morse
 */
public class A276803 extends A001358 {

  @Override
  protected boolean accept(final long x, final long y, final Z n, final Z prev) {
    final Z p = Functions.PRIME.z(x);
    final Z q = Functions.PRIME.z(y);
    return new Z(p.toString() + q).isProbablePrime();
  }
}
