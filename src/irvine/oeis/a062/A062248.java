package irvine.oeis.a062;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a010.A010815;

/**
 * A062248 Expansion of a Schwarzian ({f_{27|3}, tau} / (4*Pi)^2) in powers of q^3.
 * @author Sean A. Irvine
 */
public class A062248 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final Series<Z> mGf;
  private int mN = -1;

  /** Construct the sequence. */
  public A062248() {
    final Series<Z> eta = Series.toZ(Series.create(new A010815()));
    final Series<Z> a = RING.cache(RING.pow(eta, 3));
    final Series<Z> b = RING.cache(RING.pow(RING.substitute(eta, 3), 4));
    final Series<Z> c = RING.shift(RING.substitute(a, 9), 1);
    final Series<Z> t = RING.multiply(RING.add(a, RING.multiply(c, Z.THREE)), RING.add(a, RING.multiply(c, Z.NINE)));
    final Series<Z> u = RING.add(RING.square(a), RING.multiply(RING.square(c), Z.valueOf(27)));
    final Series<Z> v = RING.shift(RING.multiply(RING.pow(b, 3), Z.valueOf(48)), 1);
    final Series<Z> w = RING.multiply(RING.square(RING.multiply(a, c)), Z.valueOf(216));
    mGf = RING.divide(RING.subtract(RING.subtract(RING.multiply(t, u), v), w), b);
  }

  @Override
  public Z next() {
    return mGf.coeff(++mN);
  }
}
