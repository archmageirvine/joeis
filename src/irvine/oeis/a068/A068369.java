package irvine.oeis.a068;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A068369 Numerators of coefficients of a formal power series solution of f''(x) = f(f(x)).
 * @author Sean A. Irvine
 */
public class A068369 extends Sequence0 {

  private static final PolynomialRing<Q> RING = new PolynomialRing<>(Rationals.SINGLETON);
  private final Polynomial<Q> mF = RING.empty();
  private Z mFactorial = Z.ONE;
  private int mN = -1;
  {
    mF.add(Q.ZERO);
    mF.add(Q.ONE);
  }

  @Override
  public Z next() {
    mN += 2;
    if (mN > 1) {
      mFactorial = mFactorial.multiply(mN).multiply(mN - 1);
      // The x^(n-2) coefficient of f(f(x)) uses only known coefficients.
      final Q c = RING.substitute(mF, mF, mN - 2).coeff(mN - 2);
      mF.add(Q.ZERO);
      mF.add(c.divide((long) mN * (mN - 1)));
    }
    return mF.coeff(mN).multiply(mFactorial).toZ();
  }
}
