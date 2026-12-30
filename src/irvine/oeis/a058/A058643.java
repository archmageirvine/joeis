package irvine.oeis.a058;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.a010.A010815;

/**
 * A058643 McKay-Thompson series of class 35a for Monster.
 * @author Gregory Morse
 */
public class A058643 extends AbstractSequence {

  private static final SeriesRing<Q> R = SeriesRing.SQ;
  private final Series<Q> mSeries;
  private int mN = -1;

  /** Construct the sequence. */
  public A058643() {
    super(-1);
    // Somos's eta quotient for q times the series, with the fractional powers collected.
    final Series<Q> e = Series.create(new A010815());
    final Series<Q> e5 = R.substitute(e, 5);
    final Series<Q> e7 = R.substitute(e, 7);
    final Series<Q> e25 = R.substitute(e, 25);
    final Series<Q> e35 = R.substitute(e, 35);
    final Series<Q> e175 = R.substitute(e, 175);
    final Series<Q> a = R.shift(R.multiply(e, e35), 1);
    final Series<Q> b = R.multiply(e5, e7);
    final Series<Q> c = R.shift(R.multiply(e25, e35), 2);
    final Series<Q> d = R.shift(R.multiply(e5, e175), 7);
    final Series<Q> u = R.subtract(R.square(b), R.multiply(a, R.add(a, b)));
    final Series<Q> v = R.subtract(R.multiply(d, R.add(d, R.add(c, b))), R.multiply(c, R.add(c, a)));
    final Series<Q> w = R.subtract(R.multiply(e, e7), R.multiply(R.shift(R.multiply(e25, e175), 8), new Q(5)));
    mSeries = R.divide(R.add(u, R.multiply(v, new Q(5))), R.multiply(R.multiply(e5, e35), w));
  }

  @Override
  public Z next() {
    return mSeries.coeff(++mN).toZ();
  }
}
