package irvine.oeis.a030;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000521;
import irvine.oeis.a145.A145200;

/**
 * A030185 Coefficients in expansion of E_2*E_4/(E_6*j) in powers of 1/j.
 * @author Sean A. Irvine
 */
public class A030185 extends Sequence1 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final Sequence mTSeq = new A145200().skip(1);
  private final Sequence mUSeq = new A000521();
  private final Polynomial<Z> mDerivative = RING.empty();
  private final Polynomial<Z> mU = RING.empty();
  private int mN = 0;

  @Override
  public Z next() {
    // Lagrange inversion with y = x/U(x): [y^n] T(x(y)) = [x^(n-1)] T'(x) U(x)^n / n.
    mDerivative.add(mTSeq.next().multiply(++mN));
    mU.add(mUSeq.next());
    return RING.multiply(mDerivative, RING.pow(mU, mN, mN - 1), mN - 1).coeff(mN - 1).divide(mN);
  }
}
