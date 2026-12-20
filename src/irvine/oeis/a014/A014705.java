package irvine.oeis.a014;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000593;
import irvine.oeis.a010.A010815;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A014705 Expansion of ((theta_2)^4 + (theta_3)^4) / eta(z/2)^4.
 * @author Sean A. Irvine
 */
public class A014705 extends IntegerGfSequence {

  private static Series<Q> gf() {
    // By Jacobi's four-square identity the numerator has coefficients 24 times the odd divisor sum.
    final Series<Q> theta = SQ.add(SQ.one(), SQ.multiply(SQ.shift(Series.create((Sequence) new A000593()), 1), new Q(24)));
    return SQ.divide(theta, SQ.pow(Series.create(new A010815()), 4));
  }

  /** Construct the sequence. */
  public A014705() {
    super(0, gf());
  }
}
