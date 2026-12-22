package irvine.oeis.a134;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A134658 Triangle read by rows, giving coefficients of extended Jacobsthal recurrence.
 * @author Gregory Morse
 */
public class A134658 extends Triangle {

  /** Construct the sequence. */
  public A134658() {
    setOffset(0);
  }

  @Override
  public Z compute(final int n, final int k) {
    return Z.valueOf(n).equals(Z.ZERO) ? Z.THREE : (Z.valueOf(k).equals(Z.valueOf(n)) ? Z.TWO : (Z.valueOf(k).equals(Z.ZERO) ? Z.valueOf(n) : (Z.valueOf(k).equals(Z.valueOf(n).subtract(1)) ? Z.NEG_ONE.pow(k) : get(Math.toIntExact(Z.valueOf(n).subtract(1).longValueExact()), Math.toIntExact(k)).subtract(get(Math.toIntExact(Z.valueOf(n).subtract(1).longValueExact()), Math.toIntExact(Z.valueOf(k).subtract(1).longValueExact()))))));
  }
}
