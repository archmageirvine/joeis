package irvine.oeis.a100;

import irvine.math.polynomial.LegendreP;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A100259 Coefficient of x^2 in 2n-th normalized Legendre polynomial.
 * @author Gregory Morse
 */
public class A100259 extends Sequence1 {
  private final LegendreP mPolynomials = new LegendreP();

  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    return mPolynomials.c(2L * mN, 2).multiply(Z.ONE.shiftLeft(2L * mN - Integer.bitCount(mN))).toZ();
  }
}
