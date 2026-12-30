package irvine.oeis.a007;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000012;
import irvine.oeis.a001.A001813;

/**
 * A007109 Number of labeled 2-regular oriented graphs with n nodes.
 * @author Gregory Morse
 */
public class A007109 extends Sequence0 {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private int mN = -1;
  private final Series<Q> mEgf = egf();

  // Extract x_i^2 y_i^2 at every vertex from the product of 1+x_i y_j+x_j y_i over i<j.
  // Expanding its log in power sums and pairing complementary factors leaves
  // exp(L u + R u^2), where u^k has moment k!. Summing the linear part first
  // gives A001813(R/(1-L)^2)/(1-L), with L = x^2 - x/(1+x).
  private Series<Q> egf() {
    final Series<Q> d = RING.divide(RING.create(Q.ONE, Q.TWO, Q.NEG_ONE, Q.NEG_ONE), RING.create(Q.ONE, Q.ONE));
    final Series<Q> r = RING.divide(RING.create(Q.ZERO, Q.ONE, Q.NEG_ONE, Q.NEG_ONE), RING.create(Q.FOUR, Q.SIX, Q.TWO));
    final Series<Q> sum = RING.substitute(Series.create(new A001813()), RING.divide(r, RING.pow(d, 2)));
    final Series<Q> exponent = RING.divide(RING.create(Q.ZERO, Q.SIX, Q.ONE, new Q(-3)), RING.create(Q.FOUR, Q.FOUR));
    final Series<Q> exp = RING.substitute(Series.createEgf(new A000012()), exponent);
    final Series<Q> den = RING.multiply(RING.create(Q.TWO, Q.ONE), RING.sqrt(RING.create(Q.ONE, Q.ONE)));
    return RING.divide(RING.multiply(RING.multiply(exp, sum), Q.TWO), RING.multiply(den, d));
  }

  @Override
  public Z next() {
    return mEgf.coeff(++mN).multiply(Functions.FACTORIAL.z(mN)).toZ();
  }
}
