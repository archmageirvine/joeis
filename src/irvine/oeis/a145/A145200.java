package irvine.oeis.a145;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.series.SeriesRing;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000521;
import irvine.oeis.a013.A013973;
import irvine.oeis.a282.A282019;

/**
 * A145200 Coefficients of expansion of Phi(tau) = E_2*E_4/(E_6*j).
 * @author Sean A. Irvine
 */
public class A145200 extends Sequence0 implements DirectSequence {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);

  private final Polynomial<Z> mA = RING.empty(); // effectively x * A282019
  private final Polynomial<Z> mE6 = RING.empty();
  private final Polynomial<Z> mA521 = RING.empty();
  private final Sequence mE6Seq = new A013973();
  private final Sequence mA521Seq = new A000521();
  private final Sequence mNumerator = new A282019();
  private final Polynomial<Z> mValues = RING.empty();
  private int mN = -1;

  @Override
  public Z a(final Z n) {
    return a(n.intValueExact());
  }

  @Override
  public Z a(final long n) {
    if (n == 0) {
      return Z.ZERO;
    }
    while (mValues.size() < n) {
      final int k = mValues.size();
      mA.add(mNumerator.next());
      mE6.add(mE6Seq.next());
      mA521.add(mA521Seq.next());
      mValues.add(SeriesRing.SZ.divide(mA, RING.multiply(mE6, mA521, k)).coeff(k));
    }
    return mValues.get(Math.toIntExact(n - 1));
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
