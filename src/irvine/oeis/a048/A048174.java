package irvine.oeis.a048;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A048174 Number of labeled chains with n edges.
 * @author Sean A. Irvine
 */
public class A048174 extends EgfSequence {

  private static Series<Q> egf() {
    final Series<Q> chains = SeriesParser.parse("reversion(log(1+x)-x^2/(1+x))");
    return SQ.divide(chains, SQ.add(SQ.one(), chains));
  }

  /** Construct the sequence. */
  public A048174() {
    super(1, egf());
  }
}
