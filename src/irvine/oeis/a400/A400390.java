package irvine.oeis.a400;

import irvine.math.z.Z;
import irvine.oeis.a380.A380600;

/**
 * A400390 Irregular table read by rows: T(n, k) = gcd(d(n, k), n/d(n, k)), where d(n, k) = A027750(n, k) is the k-th divisor of n.
 * @author Gregory Morse
 */
public class A400390 extends A380600 {

  @Override
  protected Z term(final Z n, final Z d) {
    return d.gcd(n.divide(d));
  }
}
