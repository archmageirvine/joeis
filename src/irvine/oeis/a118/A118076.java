package irvine.oeis.a118;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a066.A066292;

/**
 * A118076 Numbers n such that n divides sigma_(2^k)(n), the sum of the 2^k powers of the divisors of n, for all k&gt;0.
 * @author Gregory Morse
 */
public class A118076 extends A066292 {

  @Override
  public Z next() {
    while (true) {
      final Z n = super.next();
      if (Functions.SIGMA.z(2, n).mod(n).isZero()) {
        return n;
      }
    }
  }
}
