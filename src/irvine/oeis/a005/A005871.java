package irvine.oeis.a005;

import irvine.math.group.QPolynomialRing;
import irvine.math.polynomial.QPolynomial;
import irvine.math.polynomial.ThetaFunctions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A005871 Theta series of hexagonal close-packing with respect to edge within layer.
 * @author Sean A. Irvine
 */
public class A005871 extends Sequence0 {

  private static final QPolynomialRing<Z> RING = new QPolynomialRing<>(Integers.SINGLETON);
  private static final Q SIX = Q.SIX;
  private static final Q THREE_HALVES = new Q(3, 2);
  private static final Q ONE_SIXTH = new Q(1, 6);
  private static final Q SIXTEEN_THIRDS = new Q(16, 3);

  private Q mN = ONE_SIXTH.negate();

  private Q mLimit = Q.NEG_ONE;
  private QPolynomial<Z> mD;
  private QPolynomial<Z> mF;

  private void compute(final Q n) {
    final QPolynomial<Z> psi3 = ThetaFunctions.psi(Q.THREE, n);
    final QPolynomial<Z> theta2 = ThetaFunctions.theta2(n.multiply(Q.TWO));
    final QPolynomial<Z> a = RING.multiply(theta2.substitutePower(2), psi3.substitutePower(6), n);

    final QPolynomial<Z> psi6 = ThetaFunctions.psi(SIX, n);
    final QPolynomial<Z> theta3 = ThetaFunctions.theta3(n);
    final QPolynomial<Z> b = RING.multiply(theta3.substitutePower(2), psi6.substitutePower(6), n);

    final QPolynomial<Z> c = RING.add(a, b);
    mD = RING.multiply(theta2.substitutePower(SIXTEEN_THIRDS), c, n);

    final QPolynomial<Z> e = RING.multiply(theta2.substitutePower(Q.HALF), theta2.substitutePower(THREE_HALVES), n);
    mF = RING.multiply(e, theta3.substitutePower(SIXTEEN_THIRDS), n);
  }

  @Override
  public Z next() {
    mN = mN.add(ONE_SIXTH);
    if (mN.compareTo(mLimit) > 0) {
      mLimit = mN.multiply(2);
      compute(mLimit);
    }
    return mD.coeff(mN).add(mF.coeff(mN).divide2());
  }
}
