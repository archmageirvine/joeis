package irvine.oeis.a000;

import irvine.math.q.Q;
import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A000314 Number of mixed Husimi trees with n nodes; or labeled polygonal cacti with bridges.
 * @author Sean A. Irvine
 */
public class A000314 extends EgfSequence {

  /** Construct the sequence. */
  public A000314() {
    super(0, SQ.reversion(SeriesParser.parse("x*exp((x^2-2*x)/(2-2*x))")));
  }

  @Override
  protected Q q(final long n) {
    return n == 0 ? Q.ONE : super.q(n).divide(n);
  }
}
