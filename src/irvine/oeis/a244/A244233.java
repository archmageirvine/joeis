package irvine.oeis.a244;

import irvine.math.z.Z;

/**
 * A244233 Product of "digit values" in Semigreedy Catalan Representation of n, A244159.
 * @author Gregory Morse
 */
public class A244233 extends A244159 {

  @Override
  public Z next() {
    Z res = Z.ONE;
    for (final int d : nextDigits()) {
      res = res.multiply(d);
    }
    return res;
  }
}
