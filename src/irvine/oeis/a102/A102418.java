package irvine.oeis.a102;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A102418 Table of coefficients of Product_{k=1..n} (1+x^A000120(k)).
 * @author Gregory Morse
 */
public class A102418 extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private Polynomial<Z> mPoly = Polynomial.create(1);
  private int mN = 0;
  private int mK = -1;

  @Override
  public Z next() {
    if (++mK > mPoly.degree()) {
      mPoly = RING.add(mPoly, mPoly.shift(Integer.bitCount(++mN)));
      mK = 0;
    }
    return mPoly.coeff(mK);
  }
}
