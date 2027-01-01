package irvine.oeis.a244;

import irvine.math.z.Z;

/**
 * A244232 Sum of "digit values" in Semigreedy Catalan Representation of n, A244159.
 * @author Gregory Morse
 */
public class A244232 extends A244159 {

  @Override
  public Z next() {
    Z res = Z.ZERO;
    for (final int d : nextDigits()) {
      res = res.add(d);
    }
    return res;
  }
}
