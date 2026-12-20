package irvine.oeis.a007;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.a010.A010815;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A007245 McKay-Thompson series of class 3C for the Monster group.
 * @author Sean A. Irvine
 */
public class A007245 extends IntegerGfSequence {

  private static Series<Q> gf(final int power, final int correction) {
    final Series<Q> eta = Series.create(new A010815());
    final Series<Q> t = SQ.pow(SQ.divide(eta, SQ.substitute(eta, 2)), 8);
    final Series<Q> s = SQ.add(t, SQ.divide(SQ.monomial(new Q(256), 1), SQ.square(t)));
    final Series<Q> p = SQ.pow(s, power);
    return correction == 0 ? p : SQ.subtract(p, SQ.multiply(SQ.shift(SQ.pow(s, power - 3), 1), new Q(correction)));
  }

  /**
   * Construct a power of the class 3C series with an optional correction.
   * @param power exponent
   * @param correction multiplier of x times the power three lower
   */
  protected A007245(final int power, final int correction) {
    super(0, gf(power, correction));
  }

  /** Construct the sequence. */
  public A007245() {
    this(1, 0);
  }
}
