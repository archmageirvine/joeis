package irvine.oeis.a367;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a001.A001358;

/**
 * A367576 Semiprimes p*q such that 2*p divides q-1.
 * @author Gregory Morse
 */
public class A367576 extends A001358 {

  @Override
  protected boolean accept(final long x, final long y, final Z n, final Z prev) {
    final Z p = Functions.PRIME.z(x);
    final Z q = Functions.PRIME.z(y);
    return q.subtract(1).mod(p.multiply2()).isZero();
  }
}
