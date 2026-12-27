package irvine.oeis.a397;

import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a007.A007238;

/**
 * A397525 a(n) = 2^(A007238(n)) * [x^n] B(x) where B(x) satisfies (B(x)^2-B(x^2))/2 = 1/(1-x)^2 with a(0) = 2.
 * @author Sean A. Irvine
 */
public class A397525 extends Sequence0 {

  private final Polynomial<Q> mB = Polynomial.create(Q.TWO);
  private final Sequence mS = new A007238();
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.TWO;
    }
    // Equate coefficients in B(x)^2 = B(x^2) + 2/(1-x)^2, with B(0) = 2.
    Q t = new Q(2L * (mN + 1));
    if ((mN & 1) == 0) {
      t = t.add(mB.coeff(mN / 2));
    }
    for (int k = 1; k < mN; ++k) {
      t = t.subtract(mB.coeff(k).multiply(mB.coeff(mN - k)));
    }
    mB.add(t.divide(4));
    return mB.coeff(mN).multiply(Z.ONE.shiftLeft(mS.next().longValueExact())).toZ();
  }
}
