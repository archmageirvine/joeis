package irvine.oeis.a403;

import irvine.math.group.IntegerField;
import irvine.math.group.PolynomialRingField;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403137 allocated for Nanjie Ma.
 * @author Sean A. Irvine
 */
public class A403137 extends Sequence1 {

  private static final PolynomialRingField<Z> RING = new PolynomialRingField<>(IntegerField.SINGLETON);
  private static final Polynomial<Z> X1 = Polynomial.create(1, -1);
  private static final Polynomial<Z> X2 = Polynomial.create(0, 0, 1);
  private Polynomial<Z> mB = RING.x();
  private int mN = 0;

  @Override
  public Z next() {
    if (++mN > 1) {
      final Polynomial<Z> t = RING.divide(RING.add(RING.pow(mB, 2, mN), mB.substitutePower(2, mN)), Z.TWO);
      final Polynomial<Z> v = RING.series(X2, RING.subtract(X1, t), mN);
      mB = RING.add(RING.x(), v);
    }
    return mB.coeff(mN);
  }
}
