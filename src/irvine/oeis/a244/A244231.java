package irvine.oeis.a244;

import irvine.math.z.Z;

/**
 * A244231 Maximum "digit" value in Semigreedy Catalan Representation of n, A244159.
 * @author Gregory Morse
 */
public class A244231 extends A244159 {

  @Override
  public Z next() {
    Z res = Z.ZERO;
    for (final int d : nextDigits()) {
      res = res.max(Z.valueOf(d));
    }
    return res;
  }
}
