package irvine.oeis.a028;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.a010.A010815;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A028977 Theta series of 8-d 6-modular lattice G_2 tensor F_4 (or A_2 tensor D_4) with det 1296 and minimal norm 4 in powers of q^2.
 * @author Sean A. Irvine
 */
public class A028977 extends IntegerGfSequence {

  // After Michael Somos
  private static Series<Q> gf() {
    final Series<Q> eta = Series.create(new A010815());
    final Series<Q> a = SQ.multiply(eta, SQ.substitute(eta, 6));
    final Series<Q> b = SQ.multiply(SQ.substitute(eta, 2), SQ.substitute(eta, 3));
    final Series<Q> c = SQ.subtract(SQ.divide(SQ.pow(b, 7), SQ.pow(a, 5)), SQ.shift(SQ.divide(SQ.pow(a, 7), SQ.pow(b, 5)), 1));
    return SQ.subtract(SQ.square(c), SQ.multiply(SQ.shift(SQ.square(SQ.multiply(a, b)), 1), Q.EIGHT));
  }

  /** Construct the sequence. */
  public A028977() {
    super(0, gf());
  }
}
