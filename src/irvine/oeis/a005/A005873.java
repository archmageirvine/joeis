package irvine.oeis.a005;

import irvine.math.group.IntegerField;
import irvine.math.group.QPolynomialRingField;
import irvine.math.polynomial.QPolynomial;
import irvine.math.polynomial.ThetaFunctions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A005873 Theta series of hexagonal close-packing with respect to tetrahedral hole.
 * @author Sean A. Irvine
 */
public class A005873 extends Sequence0 {

  // Formula (67) in Sloane paper contains an error:
  // second curly brackets should be replaced by psi_{8/3}(q^(16/3))

  private static final QPolynomialRingField<Z> RING = new QPolynomialRingField<>(IntegerField.SINGLETON);
  private static final Q SIX = Q.SIX;
  private static final Q EIGHT = Q.EIGHT;
  private static final Q ONE_TWELFTH = new Q(1, 12);
  private static final Q SIXTEEN_THIRDS = new Q(16, 3);
  private static final Q EIGHT_THIRDS = new Q(8, 3);
  private Q mN = ONE_TWELFTH.negate();

  @Override
  public Z next() {
    mN = mN.add(ONE_TWELFTH);
    final QPolynomial<Z> psi3 = ThetaFunctions.psi(Q.THREE, mN);
    final QPolynomial<Z> theta3 = ThetaFunctions.theta3(mN);
    final QPolynomial<Z> a = RING.multiply(theta3.substitutePower(2), psi3.substitutePower(6), mN);
    final QPolynomial<Z> psi6 = ThetaFunctions.psi(SIX, mN);
    final QPolynomial<Z> theta2 = ThetaFunctions.theta2(mN);
    final QPolynomial<Z> b = RING.multiply(theta2.substitutePower(2), psi6.substitutePower(6), mN);
    final QPolynomial<Z> c = RING.add(a, b);
    final QPolynomial<Z> psi8 = ThetaFunctions.psi(EIGHT, mN);
    final QPolynomial<Z> psi83 = ThetaFunctions.psi(EIGHT_THIRDS, mN);
    final QPolynomial<Z> d = RING.multiply(psi8.substitutePower(SIXTEEN_THIRDS), c, mN);
    final QPolynomial<Z> g = psi83.substitutePower(SIXTEEN_THIRDS);
    final QPolynomial<Z> h = RING.multiply(theta2.substitutePower(2), theta2.substitutePower(6), mN);
    final QPolynomial<Z> i = RING.multiply(theta3.substitutePower(2), theta3.substitutePower(6), mN);
    final QPolynomial<Z> l = RING.add(h, i);
    final QPolynomial<Z> j = RING.multiply(g, l, mN);
    final QPolynomial<Z> m = RING.add(d, j);
    return m.coeff(mN);
  }
}
