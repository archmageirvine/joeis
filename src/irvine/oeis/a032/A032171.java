package irvine.oeis.a032;

import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A032171 Number of rooted compound windmills (mobiles) of n nodes with no symmetries.
 * @author Sean A. Irvine
 */
public class A032171 extends Sequence1 {

  private static final PolynomialRing<Q> RING = new PolynomialRing<>(Rationals.SINGLETON);
  private Polynomial<Q> mA = RING.one();
  private int mN = -1;

  /**
   * CHK transform on a polynomial over rational.
   * @param p polynomial
   * @param n degree
   * @return transformed sequence
   */
  public static Polynomial<Q> chk(final Polynomial<Q> p, final int n) {
    // Compute -log(1-p) once before substituting each power of x.
    final SeriesRing<Q> ring = SeriesRing.SQ;
    final Polynomial<Q> log = ring.toPolynomial(ring.integrate(ring.divide(RING.diff(p), RING.subtract(RING.one(), p))), n);
    Polynomial<Q> sum = RING.zero();
    for (int d = 1; d <= n; ++d) {
      final int m = Functions.MOBIUS.i(d);
      if (m != 0) {
        sum = RING.add(sum, RING.multiply(log.substitutePower(d, n), new Q(m, d)));
      }
    }
    return sum;
  }

  @Override
  public Z next() {
    mA = RING.add(RING.one(), chk(mA.shift(1), ++mN));
    return mA.coeff(mN).toZ();
  }
}
